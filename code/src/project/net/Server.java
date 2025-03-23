package project.net;

import project.data.matchmaking.MatchManager;

import java.util.ArrayList;
import java.net.ServerSocket;

public final class Server {
    private static ArrayList<ClientHandler> clients;
    private static MatchManager matchManager;
    private static String IP_ADDRESS;
    private static ServerSocket serverSocket;

    public static void main(String[] args) {

    }

    public int handleRequest(Packet request, RequestType type) {
        return 1;
    }

}
