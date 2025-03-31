package project.net;

import project.data.authentication.User;
import project.data.matchmaking.MatchManager;

import java.util.ArrayList;
import java.net.*;
import java.io.*;
import java.util.List;
import java.util.Objects;

public final class Server {
    private static ArrayList<ClientHandler> clients;
    private static MatchManager matchManager;
    private static final String IP_ADDRESS = "127.0.0.1";
    private static final int PORT = 5000;
    private static ServerSocket serverSocket;



    public static void main(String[] args) {
        try {
            serverSocket = new ServerSocket(PORT);
            System.out.println("Server started");
            System.out.println("Waiting for clients...");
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


    public static boolean handleRequest(Message request, String originUserID) {
        switch (request.type) {
            case JOIN_QUEUE: {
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
                return endGame(originUserID);
            default:
                return false;
        }
    }

    /**
     * Get the client handler by userID
     * if the userID is not found, returns null
     * @param userID
     * @return
     */
    private static ClientHandler getClientHandlerByID(String userID){
        for (int i = 0; i < clients.size(); i++){
            ClientHandler handler = clients.get(i);
            User user = handler.getUser();
            if(user != null && user.getUserID().equals(userID)){
                return handler;
            }
        }
        return null;
    }

    /**
     * returns a list of current online users
     * @return
     */
    public static List getOnlineUsers(){
        List onlineUsers = new ArrayList<>();
        for (int i = 0; i < clients.size(); i++){
            ClientHandler clientHandler = clients.get(i);
            User user = clientHandler.getUser();
            if (user != null && user.getUsername() != null){
                onlineUsers.add(user.getUsername());
            }
        }
        return onlineUsers;
    }


    /**
     * Sends the given move update to the opponent of the user whose ID is given.
     * @param moveUpdate the move update
     * @param originUserID the ID of the player sending the update
     * @return true if the opponent is found and sent the move, false if opponent cannot be found
     */
    private static boolean sendMove(Object moveUpdate, String originUserID){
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
    private static boolean joinQueue(User user, MatchManager.GameType gameType){
        return true;
    }
    private static boolean leaveQueue(User user, MatchManager.GameType gameType){
        return true;
    }
    /**
     * Sends the given chat message to the opponent of the user whose ID is given.
     * @param chatMessageData the object containing the chat message data
     * @param originUserID the ID of the player sending the update
     * @return true if the opponent is found and sent the message, false if opponent cannot be found
     */
    private static boolean sendChatMessage(Object chatMessageData, String originUserID){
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
    private static boolean endGame(String originUserID) {
        return true;
    }

}
