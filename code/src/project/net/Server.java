package project.net;

import project.data.authentication.User;
import project.data.matchmaking.MatchManager;

import java.util.ArrayList;
import java.net.*;
import java.io.*;
import java.util.List;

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


    public static int handleRequest(Object request, MessageType type) {
        return 1;
    }

    /**
     * Get the client handler by username
     * if the username is not found, returns null
     * @param username
     * @return
     */
    private static ClientHandler getClientHandler(String username){
        for (int i = 0; i < clients.size(); i++){
            ClientHandler handler = clients.get(i);
            User user = handler.getUser();
            if(user != null && user.getUsername() == username){
                return handler;
            }
        }
        return null;
    }

    /**
     * returns a list of current online users
     * @return
     */
    private static List getOnlineUsers(){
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

    private static boolean Login(){
        return true;
    }

    private static boolean Logout(){
        return true;
    }
    private static boolean SendMove(){
        return true;
    }
    private static boolean ReceiveMove(){
        return true;
    }
    private static boolean JoinQueue(){
        return true;
    }
    private static boolean LeaveQueue(){
        return true;
    }
    private static boolean SendChatMessage(){
        return true;
    }
    private static boolean ReceiveChatMessage(){
        return true;
    }


}
