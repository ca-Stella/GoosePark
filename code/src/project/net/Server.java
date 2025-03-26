package project.net;

import project.data.matchmaking.MatchManager;

import java.util.ArrayList;
import java.net.*;
import java.io.*;

public final class Server {
    private static ArrayList<ClientHandler> clients;
    private static MatchManager matchManager;
    private static final String IP_ADDRESS = "127.0.0.1";
    private static final int PORT = 5000;
    private static ServerSocket serverSocket;
    private static Socket client;



    public static void main(String[] args) {
        try {
            serverSocket = new ServerSocket(PORT);
            System.out.println("Server started");
            System.out.println("Waiting for clients...");
            while (true){
                client = serverSocket.accept();
                ClientHandler clientHandler = new ClientHandler(client);
            }


        } catch (IOException e) {
            System.out.println(e);
        }

    }


    public static int handleRequest(Object request, MessageType type) {
        return 1;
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
