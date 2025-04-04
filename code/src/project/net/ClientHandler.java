package project.net;

import project.data.authentication.User;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

/// A class to handle individual client connections to the server.
/// The server should create a new ClientHandler for each client
/// that connects to the server, and start its run() process on a
/// new thread.
public class ClientHandler implements Runnable {
    private Socket clientSocket;
    private ObjectOutputStream oos;
    private ObjectInputStream ois;
    private User user = null;


    /**
     * Creates a ClientHandler for the client connected by the specified socket.
     *
     * @param clientSocket the socket to communicate with the client
     */
    public ClientHandler(Socket clientSocket) {
        this.clientSocket = clientSocket;
        try {
            oos = new ObjectOutputStream(this.clientSocket.getOutputStream());
            oos.flush();
            ois = new ObjectInputStream(this.clientSocket.getInputStream());
        } catch (IOException e) {
            System.out.println("Error connecting client.");
        }
    }


    /**
     * Sends a response back to the client being handled.
     *
     * @param response the response message
     */
    public void sendResponse(Message response) {
        try {
            oos.writeObject(response);
        } catch (IOException e) {
            System.out.println("Error sending response to client.");
        }
    }


    /**
     * Gets the user logged into the client being handled.
     *
     * @return the user
     */
    public User getUser() {
        return user;
    }


    /**
     * Runs the client handling process by starting the listenForRequests method.
     */
    @Override
    public void run() {
        listenForRequests();
    }


    /**
     * Listens for incoming requests. While the client is connected,
     * requests from the client are constantly listened for and dealt
     * with according to their purposes.
     */
    private void listenForRequests() {
        while (clientSocket.isConnected()) {
            try {
                Object object = ois.readObject();
                if (object instanceof Message request) {
                    handleRequest(request);
                }
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("Disconnecting client handler from server: " + e.getMessage());
                Server.disconnect(this);
                while (!clientSocket.isClosed()) {
                    try {
                        clientSocket.close();
                        break;
                    } catch (IOException ignored) {}
                }
                return;
            }
        }
    }


    /**
     * Handles a client request.
     *
     * @param request the request to handle
     */
    private void handleRequest(Message request) {
        // TODO:
        //  implement synchronous responses that confirm success/failure of requests
        //  using return value from Server.handleRequest()
        switch (request.type) {
            case LOGIN:
                if (request.data instanceof User userToLogin) {
                    user = userToLogin;
                    sendResponse(new Message(MessageType.ACKNOWLEDGEMENT, true));
                } else {
                    sendResponse(new Message(MessageType.ACKNOWLEDGEMENT, false));
                }
                break;
            case LOGOUT:
                user = null;
                sendResponse(new Message(MessageType.ACKNOWLEDGEMENT, true));
                break;
            case GET_ONLINE_USERS:
                ArrayList<User> onlineUsers = Server.getOnlineUsers();
                sendResponse(new Message(MessageType.SYNCHRONOUS_RESPONSE, onlineUsers));
                break;
            default:
                boolean req = Server.handleRequest(request, user.getUserID());
                sendResponse(new Message(MessageType.ACKNOWLEDGEMENT, req));
                break;
        }
    }
}
