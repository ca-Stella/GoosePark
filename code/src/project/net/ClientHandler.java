package project.net;

import project.data.authentication.User;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.List;

public class ClientHandler implements Runnable {
    private Socket clientSocket;
    private ObjectOutputStream oos;
    private ObjectInputStream ois;
    private User user = null;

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

    public void sendResponse(Object response, MessageType type) {
        try {
            oos.writeObject(response);
        } catch (IOException e) {
            System.out.println("Error sending response to client.");
        }
    }

    public User getUser() {
        return user;
    }

    @Override
    public void run() {
        while (clientSocket.isConnected()) {
            try {
                Object object = ois.readObject();
                if (object instanceof Message request) {
                    handleRequest(request);
                }
            } catch (IOException | ClassNotFoundException e) {
                System.out.println(e);
            }
        }
    }

    private void handleRequest(Message request) {
        switch (request.type) {
            case MessageType.LOGIN:
                if (request.data instanceof User userToLogin) {
                    user = userToLogin;
                }
                break;
            case MessageType.LOGOUT:
                user = null;
            default:
                Server.handleRequest(request.data, request.type);
                break;
        }
    }
}
