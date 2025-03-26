package project.net;

import project.data.authentication.User;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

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

    }
}
