package project.net;

import project.data.matchmaking.MatchManager;

import java.util.ArrayList;
import java.net.ServerSocket;

public final class Server {
    private static ArrayList<ClientHandler> clients;
    private static MatchManager matchManager;
    private static final String IP_ADDRESS = "127.0.0.1";
    private static final int PORT = 5000;
    private static ServerSocket serverSocket;

    public static void main(String[] args) {

    }

    public int handleRequest(Object request, MessageType type) {
        return 1;
    }

}
