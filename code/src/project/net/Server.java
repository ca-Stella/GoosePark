package project.net;

import project.data.authentication.User;
import project.data.matchmaking.Match;
import project.data.matchmaking.MatchManager;
import project.data.matchmaking.QueueManager;

import java.util.ArrayList;
import java.net.*;
import java.io.*;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

public final class Server {
    private static ArrayList<ClientHandler> clients;
    private static MatchManager matchManager;
    private static final String IP_ADDRESS = "127.0.0.1";
    private static final int PORT = 5000;
    private static ServerSocket serverSocket;

    private static HashMap<MatchManager.GameType, QueueManager> queueManagers = new HashMap<>();

    static {
        for (MatchManager.GameType gameType : MatchManager.GameType.values()) {
            queueManagers.put(gameType, new QueueManager());
        }
    }

    public static void main(String[] args) {
        try {
            serverSocket = new ServerSocket(PORT);
            System.out.println("Server started");
            System.out.println("Waiting for clients...");
            while (true) {
                Socket client = serverSocket.accept();
                ClientHandler clientHandler = new ClientHandler(client);
                clients.add(clientHandler);
                new Thread(clientHandler).start();
            }

        } catch (IOException e) {
            System.out.println(e);
        }

    }


    public static boolean handleRequest(Message request, String originUserID) {
        switch (request.type) {
            case JOIN_QUEUE: {
                // MAKE SURE THE CLIENT IS PASSING AN OBJET STRUCTURED LIKE THIS
                List<Object> requestData = (List) request.data;
                User user = (User) requestData.get(0);
                MatchManager.GameType gameType = (MatchManager.GameType) requestData.get(1);
                return joinQueue(user, gameType);
            }
            case LEAVE_QUEUE: {
                // THIS PROBABLY WILL NEED TO CHANGE BECAUSE I DON'T THINK THE
                // LEAVE_QUEUE REQUEST WILL BE STRUCTURED THIS WAY
                List<Object> requestData = (List) request.data;
                User user = (User) requestData.get(0);
                MatchManager.GameType gameType = (MatchManager.GameType) requestData.get(1);
                return leaveQueue(user, gameType);
            }
            case SEND_MOVE:
                return sendMove(request.data, originUserID);
            case SEND_CHAT_MESSAGE:
                return sendChatMessage(request.data, originUserID);
            case SEND_FRIEND_REQUEST:
                return sendFriendRequest(request.data, originUserID);
            case END_GAME:
                // MAKE SURE CLIENT SIDE ENDGAME METHOD PASSES GAMEID, NOT GAMEDATA
                // AND MAKE SURE THIS IS STRUCTURED CORRECTLY
                ArrayList<Object> requestData = (ArrayList) request.data;
                String gameID = (String) requestData.get(0);
                String winner = (String) requestData.get(1);
                return endGame(gameID, winner);
            case GET_ONLINE_PLAYERS:
                return getOnlineUsers();
            default:
                return false;
        }
    }

    /**
     * Get the client handler by userID
     * if the userID is not found, returns null
     *
     * @param userID
     * @return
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
     * returns a list of current online users
     *
     * @return
     */
    public static ArrayList<User> getOnlineUsers() {
        ArrayList<User> onlineUsers = new ArrayList<>();
        for (int i = 0; i < clients.size(); i++) {
            ClientHandler clientHandler = clients.get(i);
            User user = clientHandler.getUser();
            if (user != null && user.getUsername() != null) {
                onlineUsers.add(user.getUsername());
            }
        }
        return onlineUsers;
    }


    /**
     * Sends the given move update to the opponent of the user whose ID is given.
     *
     * @param moveUpdate   the move update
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

    private static boolean joinQueue(User user, MatchManager.GameType gameType) {
        return true;
    }

    private static boolean leaveQueue(User user, MatchManager.GameType gameType) {
        return true;
    }

    /**
     * Sends the given chat message to the opponent of the user whose ID is given.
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

    private static boolean sendFriendRequest(Object friendRequestData, String originUserID) {
        return true;
    }

    /**
     * Ends a match.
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
     * @param friendrequestData - This contains the ID of the user the client wants to send a friend request to.
     * @param OriginUserID      - This contains the ID of the Client.
     * @return Method returns true if the user accepts the Clients friend request and false otherwise.
     **/
    private static boolean sendFriendRequest(Serializable friendrequestData, String OriginUserID) {
        try {
            String recepientUserID = (String) friendrequestData;        // cast the ID of the user to a string
            ClientHandler recipientHandler = getClientHandlerByID(recepientUserID); // get the client handler for the user

            if (recipientHandler == null) {
                return false // client not in server or not online
            }
            recipientHandler.sendresponse(new Message(MessageType.RECEIVE_FRIEND_REQUEST, OriginUserID));
        } catch (ClassCastException e) {
            return false;
        }
        return true;
    }

}
