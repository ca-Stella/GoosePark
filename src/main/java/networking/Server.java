package networking;

public final class Server {

    private static Object queue;
    private static Object clients;
    private static Object ongoingGames;
    private static String IP_ADDRESS;


    public int handleRequest(Packet request, RequestType type) {
        return 1;
    }

}
