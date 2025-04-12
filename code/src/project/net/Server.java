package project.net;

import project.data.authentication.GameData;
import project.data.authentication.User;
import project.data.matchmaking.Match;
import project.data.matchmaking.MatchManager;
import project.data.matchmaking.QueueManager;

import javax.swing.*;
import java.util.*;
import java.net.*;
import java.io.*;

public final class Server {
    private static final ArrayList<ClientHandler> clients = new ArrayList<>();
    static final MatchManager matchManager = new MatchManager();
    private static final String IP_ADDRESS = "127.0.0.1";
    private static int PORT = 3333;
    private static final String PORT_FILE = "target/port";
    private static ServerSocket serverSocket;
    private static final HashMap<MatchManager.GameType, QueueManager> queueManagers = new HashMap<>();


    static {
        for (MatchManager.GameType gameType : MatchManager.GameType.values()) {
            queueManagers.put(gameType, new QueueManager(gameType));
        }
    }

    public static void stopServer() {
        try {
            if (serverSocket != null && !serverSocket.isClosed()) {
                serverSocket.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void setServerPort() throws IOException {

        serverSocket = new ServerSocket(0);

        PORT = serverSocket.getLocalPort(); // Get assigned port

        // Write port number to a file
        try (FileWriter writer = new FileWriter(PORT_FILE)) {
            writer.write(Integer.toString(PORT));
            writer.flush();
            System.out.println("Server running on port " + PORT);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            File file = new File(PORT_FILE);
            if (file.exists() && file.delete()) {
                System.out.println(PORT_FILE + " deleted on shutdown.");
            }
        }));
    }

    public static int getServerPort() {
        File file = new File(PORT_FILE);

        if (!file.exists()) {
            System.out.println("Port file not found!");
            return PORT;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String portString = reader.readLine();
            while (portString==null){
                portString = reader.readLine();
            }
            return Integer.parseInt(portString.trim());
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }
        return PORT;
    }

    public static void main(String[] args) {
        try {
            setServerPort();

            System.out.println("Server started");
            System.out.println("Waiting for clients...");

            new Thread(Server::makeMatch).start(); //start thread to make matches
            while (true){
                Socket client = serverSocket.accept();
                System.out.println("Client connected");
                ClientHandler clientHandler = new ClientHandler(client);
                clients.add(clientHandler);
                new Thread(clientHandler).start();
            }

        } catch (IOException e) {
            System.out.println(e);
        }
        System.out.println("Server closed.");
    }

    /**
     * Disconnect a client handler from the server.
     * @param clientHandler The client handler to disconnect.
     * @return true if the clientHandler was successfully removed from the server.
     */
    public static boolean disconnect(ClientHandler clientHandler) {
        System.out.println("Client disconnected");
        return clients.remove(clientHandler);
    }


    /**
     * Constantly makes matches for all three game types.
     */
    private static void makeMatch(){
        while (true) {
            for (Map.Entry<MatchManager.GameType, QueueManager> entry : queueManagers.entrySet()){
                MatchManager.GameType gameType = entry.getKey();
                QueueManager queueManager = entry.getValue();
                try {
                    synchronized (queueManager) {
                        synchronized (matchManager) {
                            if (queueManager.size() < 2) {
                                continue;
                            }
                            ArrayList<User> users = queueManager.popMatch();
                            if (users.isEmpty()) {
                                continue;
                            }
                            String matchID = matchManager.createMatch(gameType, users.get(0), users.get(1));
                            Match match = matchManager.getMatch(matchID);
                            match.startMatch();
                            ClientHandler user1 = getClientHandlerByID(users.get(0).getUserID());
                            ClientHandler user2 = getClientHandlerByID(users.get(1).getUserID());
                            //send response
                            user1.sendResponse(new Message(MessageType.MATCH_CREATED, match));
                            user2.sendResponse(new Message(MessageType.MATCH_CREATED, match));
                        }
                    }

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
        switch (request.type) {
            case JOIN_QUEUE: {
                // MAKE SURE THE CLIENT IS PASSING AN OBJET STRUCTURED LIKE THIS
                ArrayList<Object> requestData = (ArrayList<Object>) request.data;
                User user = (User) requestData.get(0);
                MatchManager.GameType gameType = (MatchManager.GameType) requestData.get(1);
                return joinQueue(user, gameType);
            }
            case LEAVE_QUEUE: {
                // THIS PROBABLY WILL NEED TO CHANGE BECAUSE I DON'T THINK THE
                // LEAVE_QUEUE REQUEST WILL BE STRUCTURED THIS WAY
                ArrayList<Object> requestData = (ArrayList<Object>) request.data;
                User user = (User) requestData.get(0);
                MatchManager.GameType gameType = (MatchManager.GameType) requestData.get(1);
                return leaveQueue(user, gameType);
            }
            case SEND_MOVE:
                return sendMove(request.data, originUserID);
            case SEND_CHAT_MESSAGE:
                return sendChatMessage(request.data, originUserID);
            case SEND_FRIEND_REQUEST:
                Client.FriendRequest friendRequest = (Client.FriendRequest) request.data;
                return sendFriendRequest(friendRequest);
            case END_GAME:
                // MAKE SURE CLIENT SIDE ENDGAME METHOD PASSES GAMEID, NOT GAMEDATA: it does
                // AND MAKE SURE THIS IS STRUCTURED CORRECTLY
                ArrayList<Object> requestData = (ArrayList<Object>) request.data;
                String gameID = (String) requestData.get(0);
                String winner = (String) requestData.get(1);
                return endGame(gameID, winner);
            case CHALLENGE_PLAYER:
                Client.ChallengeRequest challengeRequest = (Client.ChallengeRequest) request.data;
                return challengePlayer(challengeRequest);
            case MATCH_REQUEST:
                Client.ChallengeRequest matchRequest = (Client.ChallengeRequest) request.data;
                return requestMatch(matchRequest);
            case SEND_REVOKE_FRIEND_REQUEST:
                Client.FriendRequest revokeRequest = (Client.FriendRequest) request.data;
                return revokeFriendRequest(revokeRequest);
            case CANCEL_CHALLENGE_REQUEST:
                Client.ChallengeRequest cancelRequest = (Client.ChallengeRequest) request.data;
                return cancelChallengeRequest(cancelRequest);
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
     static ClientHandler getClientHandlerByID(String userID) {
         synchronized (clients) {
             for (int i = 0; i < clients.size(); i++) {
                 ClientHandler handler = clients.get(i);
                 User user = handler.getUser();
                 if (user != null && user.getUserID().equals(userID)) {
                     return handler;
                 }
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
        synchronized (clients) {
            for (int i = 0; i < clients.size(); i++) {
                ClientHandler clientHandler = clients.get(i);
                User user = clientHandler.getUser();
                if (user != null && user.getUsername() != null) {
                    onlineUsers.add(user);
                }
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
        synchronized (matchManager) {
            String opponentUserID = matchManager.getOpponentUserID(originUserID);
            if (opponentUserID == null) {
                return false;
            }
            ClientHandler opponentClientHandler = getClientHandlerByID(opponentUserID);
            if (opponentClientHandler == null) {
                return false;
            }
            opponentClientHandler.sendResponse(new Message(MessageType.RECEIVE_MOVE, moveUpdate));
        }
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
            synchronized (queue) {
                queue.joinQueue(user);
            }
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
            synchronized (queue) {
                queue.leaveQueue(user);
            }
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
        boolean rv = true;
        Client.ChatMessage chat = (Client.ChatMessage) chatMessageData;

        for (String id : chat.recipientIDs()) {
            ClientHandler opponentClientHandler = getClientHandlerByID(id);
            if (opponentClientHandler == null) {
                rv = false;
                continue;
            }
            opponentClientHandler.sendResponse(new Message(MessageType.RECEIVE_CHAT_MESSAGE, chatMessageData));
        }
        return rv;
    }


    /**
     * Handles a request to end a match.
     *
     * @param gameID   the gameID of the match to end
     * @param winnerID the userID of the winner of the match, null if there is a tie
     * @return true if the match was ended successfully, false otherwise
     */
    private static boolean endGame(String gameID, String winnerID) {
        synchronized (matchManager) {
            Match match = matchManager.getMatch(gameID);
            try {
                GameData[] datas = match.completeMatch(winnerID);
                ArrayList<User> players = match.getPlayers();
                for (int i = 0; i < players.size(); i++) {
                    ClientHandler playerClientHandler = getClientHandlerByID(players.get(i).getUserID());
                    if (playerClientHandler != null) {
                        playerClientHandler.sendResponse(new Message(MessageType.END_GAME, datas[i]));
                        playerClientHandler.sendResponse(new Message(MessageType.USER_INFORMATION_UPDATED, winnerID));
                    }
                }
                matchManager.removeMatch(gameID);
            } catch (Exception e) {
                System.out.println(e);
                return false;
            }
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

    private static boolean revokeFriendRequest(Client.FriendRequest friendRequest) {
        ClientHandler recipientHandler = getClientHandlerByID(friendRequest.targetID()); // get the client handler for the recipient
        if (recipientHandler == null) {
            return false; // client not in server or not online
        }
        recipientHandler.sendResponse(new Message(MessageType.RECEIVE_REVOKE_FRIEND_REQUEST, friendRequest));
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

    /**
     * creates a match from a challenge request
     * @param challengeRequest
     * @return
     */
    private static boolean requestMatch(Client.ChallengeRequest challengeRequest){
        ClientHandler senderHandler = getClientHandlerByID(challengeRequest.senderID());
        ClientHandler targetHandler = getClientHandlerByID(challengeRequest.targetID());
        try {
            synchronized (matchManager) {
                String matchID = matchManager.createMatch(challengeRequest.gameType(), senderHandler.getUser(), targetHandler.getUser());
                Match match = matchManager.getMatch(matchID);
                match.startMatch();
                senderHandler.sendResponse(new Message(MessageType.MATCH_CREATED, match));
                targetHandler.sendResponse(new Message(MessageType.MATCH_CREATED, match));
            }
            return true;
        }catch (Exception e){
            return false;
        }
    }
    private static boolean cancelChallengeRequest(Client.ChallengeRequest cancelRequest) {
        ClientHandler senderHandler = getClientHandlerByID(cancelRequest.senderID());
        ClientHandler targetHandler = getClientHandlerByID(cancelRequest.targetID());

        if(senderHandler == null || targetHandler == null){
            return false;
        }
        senderHandler.sendResponse(new Message(MessageType.CANCEL_CHALLENGE_REQUEST, cancelRequest));
        targetHandler.sendResponse(new Message(MessageType.CANCEL_CHALLENGE_REQUEST, cancelRequest));

        return true;
    }

}