package project.net;

import project.data.authentication.User;
import project.data.matchmaking.Match;
import project.data.matchmaking.MatchManager;
import project.data.matchmaking.QueueManager;

import java.util.*;
import java.net.*;
import java.io.*;

public final class Server {
    private static ArrayList<ClientHandler> clients;
    private static MatchManager matchManager = new MatchManager();
    private static final String IP_ADDRESS = "127.0.0.1";
    private static final int PORT = 5000;
    private static ServerSocket serverSocket;
    private static HashMap<MatchManager.GameType, QueueManager> queueManagers = new HashMap<>();


    static {
        for (MatchManager.GameType gameType : MatchManager.GameType.values()) {
            queueManagers.put(gameType, new QueueManager(gameType));
        }
    }


    public static void main(String[] args) {
        try {
            serverSocket = new ServerSocket(PORT);
            System.out.println("Server started");
            System.out.println("Waiting for clients...");

            new Thread(Server::makeMatch); //start thread to make matches
            while (true){
                Socket client = serverSocket.accept();
                ClientHandler clientHandler = new ClientHandler(client);
                clients.add(clientHandler);
                new Thread(clientHandler).start();
            }

        } catch (IOException e) {
            System.out.println(e);
        }

    }


    /**
     * Constantly makes matches for all three game types.
     *
     * @return ArrayList of users in the queue after a match has been made.
     */
    private static ArrayList<User> makeMatch(){
        while (true) {
            for (Map.Entry<MatchManager.GameType, QueueManager> entry : queueManagers.entrySet()){
                MatchManager.GameType gameType = entry.getKey();
                QueueManager queueManager = entry.getValue();
                try {
                    ArrayList<User> users = queueManager.popMatch(100);
                    String matchID = matchManager.createMatch(gameType, users.get(0), users.get(1));
                    Match match = matchManager.getMatch(matchID);
                    match.startMatch();
                    ClientHandler user1 = getClientHandlerByID(users.get(0).getUserID());
                    ClientHandler user2 = getClientHandlerByID(users.get(1).getUserID());
                    //send response
                    user1.sendResponse(new Message(MessageType.MATCH_CREATED, match));
                    user2.sendResponse(new Message(MessageType.MATCH_CREATED, match));

                } catch (Exception e){
                }

            }
        }
    }


    /**
     * Handles all client requests and sends responses back to the client.
     *
     * @param request request to the server
     * @param originUserID the ID of the player sending the request
     * @return true if the request was processed and handled, false otherwise
     */
    public static boolean handleRequest(Message request, String originUserID) {

        ClientHandler clientHandler = getClientHandlerByID(originUserID);
        if (clientHandler == null) {
            return false;
        }

        boolean req;
        switch (request.type) {
            case JOIN_QUEUE: {
                // MAKE SURE THE CLIENT IS PASSING AN OBJET STRUCTURED LIKE THIS
                List<Object> requestData = (List) request.data;
                User user = (User) requestData.get(0);
                MatchManager.GameType gameType = (MatchManager.GameType) requestData.get(1);

                req = joinQueue(user, gameType);
                clientHandler.sendResponse(new Message(MessageType.ACKNOWLEDGEMENT, req));
                return req;
            }
            case LEAVE_QUEUE: {
                // THIS PROBABLY WILL NEED TO CHANGE BECAUSE I DON'T THINK THE
                // LEAVE_QUEUE REQUEST WILL BE STRUCTURED THIS WAY
                List<Object> requestData = (List) request.data;
                User user = (User) requestData.get(0);
                MatchManager.GameType gameType = (MatchManager.GameType) requestData.get(1);

                req = leaveQueue(user, gameType);
                clientHandler.sendResponse(new Message(MessageType.ACKNOWLEDGEMENT, req));
                return req;
            }
            case SEND_MOVE:
                req = sendMove(request.data, originUserID);
                clientHandler.sendResponse(new Message(MessageType.ACKNOWLEDGEMENT, req));
                return req;
            case SEND_CHAT_MESSAGE:
                req = sendChatMessage(request.data, originUserID);
                clientHandler.sendResponse(new Message(MessageType.ACKNOWLEDGEMENT, req));
                return req;
            case SEND_FRIEND_REQUEST:
                Client.FriendRequest friendRequest = (Client.FriendRequest) request.data;
                req = sendFriendRequest(friendRequest);
                clientHandler.sendResponse(new Message(MessageType.ACKNOWLEDGEMENT, req));
                return req;
            case END_GAME:
                // MAKE SURE CLIENT SIDE ENDGAME METHOD PASSES GAMEID, NOT GAMEDATA: it does
                // AND MAKE SURE THIS IS STRUCTURED CORRECTLY
                ArrayList<Object> requestData = (ArrayList) request.data;
                String gameID = (String) requestData.get(0);
                String winner = (String) requestData.get(1);

                req = endGame(gameID, winner);
                clientHandler.sendResponse(new Message(MessageType.ACKNOWLEDGEMENT, req));
                return req;
            case GET_ONLINE_USERS:
                ArrayList<User> onlineUsers = Server.getOnlineUsers();
                clientHandler.sendResponse(new Message(MessageType.SYNCHRONOUS_RESPONSE, onlineUsers));
                return true;
            case CHALLENGE_PLAYER:
                Client.ChallengeRequest challengeRequest = (Client.ChallengeRequest) request.data;
                req = challengePlayer(challengeRequest);
                clientHandler.sendResponse(new Message(MessageType.ACKNOWLEDGEMENT, req));
                return req;
            default:
                return false;
        }

    }


    /**
     * Getter method for ClientHandler of a user.
     *
     * @param userID ID of user
     * @return ClientHandler of user, null if user not found
     */
    private static ClientHandler getClientHandlerByID(String userID) {
        for (int i = 0; i < clients.size(); i++) {
            ClientHandler handler = clients.get(i);
            User user = handler.getUser();
            if (user != null && user.getUserID().equals(userID)) {
                return handler;
            }
        }
        return null;
    }


    /**
     * Getter method for all online users.
     *
     * @return ArrayList of all online users
     */
    public static ArrayList<User> getOnlineUsers() {
        ArrayList<User> onlineUsers = new ArrayList<>();
        for (int i = 0; i < clients.size(); i++) {
            ClientHandler clientHandler = clients.get(i);
            User user = clientHandler.getUser();
            if (user != null && user.getUsername() != null) {
                onlineUsers.add(user);
            }
        }
        return onlineUsers;
    }


    /**
     * Handles a request to send the given move update to the opponent of the user whose ID is given.
     *
     * @param moveUpdate the move update
     * @param originUserID the ID of the player sending the update
     * @return true if the opponent is found and sent the move, false if opponent cannot be found
     */
    private static boolean sendMove(Object moveUpdate, String originUserID) {
        String opponentUserID = matchManager.getOpponentUserID(originUserID);
        if (opponentUserID == null) {
            return false;
        }
        ClientHandler opponentClientHandler = getClientHandlerByID(opponentUserID);
        if (opponentClientHandler == null) {
            return false;
        }
        opponentClientHandler.sendResponse(new Message(MessageType.RECEIVE_MOVE, moveUpdate));
        return true;
    }



    /**
     * Handles a request to add a player to the game queue.
     *
     * @param user the player
     * @param gameType the type of game the user is playing
     * @return true if the user joins game queue, false otherwise
     */
    private static boolean joinQueue(User user, MatchManager.GameType gameType){
        try{
            QueueManager queue = queueManagers.get(gameType);
            queue.joinQueue(user);
        }catch (Exception e) {
            return false;
        }
        return true;
    }


    /**
     * Handles a request to removes a player from the game queue.
     *
     * @param user the player
     * @param gameType the type of game the user is playing
     * @return true if the user is removed from the game queue, false otherwise
     */
    private static boolean leaveQueue(User user, MatchManager.GameType gameType){
        try{
            QueueManager queue = queueManagers.get(gameType);
            queue.leaveQueue(user);
        }catch (Exception e) {
            return false;
        }
        return true;
    }


    /**
     * Handles a request to send the given chat message to the opponent of the user whose ID is given.
     *
     * @param chatMessageData the object containing the chat message data
     * @param originUserID    the ID of the player sending the update
     * @return true if the opponent is found and sent the message, false if opponent cannot be found
     */
    private static boolean sendChatMessage(Object chatMessageData, String originUserID) {
        String opponentUserID = matchManager.getOpponentUserID(originUserID);
        if (opponentUserID == null) {
            return false;
        }
        ClientHandler opponentClientHandler = getClientHandlerByID(opponentUserID);
        if (opponentClientHandler == null) {
            return false;
        }
        opponentClientHandler.sendResponse(new Message(MessageType.RECEIVE_CHAT_MESSAGE, chatMessageData));
        return true;
    }


    /**
     * Handles a request to end a match.
     *
     * @param gameID   the gameID of the match to end
     * @param winnerID the userID of the winner of the match, null if there is a tie
     * @return true if the match was ended successfully, false otherwise
     */
    private static boolean endGame(String gameID, String winnerID) {
        Match match = matchManager.getMatch(gameID);
        try {
            match.completeMatch(winnerID);
            ArrayList<User> players = match.getPlayers();
            for (User player : players) {
                ClientHandler playerClientHandler = getClientHandlerByID(player.getUserID());
                if (playerClientHandler != null) {
                    playerClientHandler.sendResponse(new Message(MessageType.END_GAME, null));
                    playerClientHandler.sendResponse(new Message(MessageType.USER_INFORMATION_UPDATED, null));
                }
            }
            matchManager.removeMatch(gameID);
        } catch (Match.InvalidStateException e) {
            System.out.println(e);
            return false;
        }
        return true;
    }


    /**
     * Handles a request to send a friend request.
     *
     * @param friendRequest contains the ID of the user the client wants to send a friend request to
     * @return true if the user accepts the Clients friend request, false otherwise
     **/
    private static boolean sendFriendRequest(Client.FriendRequest friendRequest) {
        ClientHandler recipientHandler = getClientHandlerByID(friendRequest.targetID()); // get the client handler for the recipient
        if (recipientHandler == null) {
            return false; // client not in server or not online
        }
        recipientHandler.sendResponse(new Message(MessageType.RECEIVE_FRIEND_REQUEST, friendRequest));
        return true;
    }


    /**
     * Handles a request to challenge a player.
     *
     * @param challengeRequest the challenge request data
     * @return true if the challenge request is sent, false otherwise
     */
    private static boolean challengePlayer(Client.ChallengeRequest challengeRequest) {
        ClientHandler recipientHandler = getClientHandlerByID(challengeRequest.targetID());
        if (recipientHandler == null) {
            return false;
        }
        recipientHandler.sendResponse(new Message(MessageType.CHALLENGE_PLAYER, challengeRequest));
        return true;
    }

}
