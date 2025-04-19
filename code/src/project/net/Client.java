package project.net;

import javafx.application.Platform;
import project.data.authentication.GameData;
import project.data.authentication.User;
import project.data.authentication.exceptions.InvalidEmailException;

import java.io.IOException;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.Socket;
import java.util.*;

import java.util.concurrent.SynchronousQueue;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import project.data.matchmaking.MatchManager;

public class Client {
    private static User user;
    private static Socket socket;
    static final ArrayList<Observer> observerList = new ArrayList<>();
    static ObjectOutputStream oos;
    private static ObjectInputStream ois;
    static final SynchronousQueue<Object> responseQueue = new SynchronousQueue<>();
    private static boolean connectedToServer = false;
    private static ServerAddress serverAddress;


    /**
     * Attempts to connect the client to the server.
     *
     * @param ip the IP address of the server
     * @param port the port the server is listening for connections on
     * @return true if the client connects successfully, false otherwise
     */
    public static boolean connectToServer(String ip, int port){
        ServerAddress address = new ServerAddress(ip, port);
        if (socket == null || socket.isClosed()) {
            try {
                socket = new Socket(ip, port);   // Initialize the socket
                oos = new ObjectOutputStream(socket.getOutputStream());
                oos.flush();
                ois = new ObjectInputStream(socket.getInputStream());
                listenForResponses();
                System.out.println("Connected to server");
                connectedToServer = true;
                serverAddress = address;
                return true;
            } catch (IOException e) {
                System.out.println("Unable to connect to server. Ensure the server has been started and try again.");
            }
        }
        return false;
    }

    /**
     * Disconnects the client from the server.
     */
    public static void disconnect(){
        while (!socket.isClosed()) {
            try {
                socket.close();
                System.out.println("Disconnected from server");
                connectedToServer = false;
                break;
            } catch (IOException ignored) {}
        }
    }


    /**
     * Sends a request to the server to be handled.
     *
     * @param request the data of the request
     * @param type the type of message being sent to the server
     */
    public static Object sendRequestToServer(Serializable request, MessageType type){

        System.out.println("Request: " + request + " type: " + type.toString());
        try {
            if (socket == null || socket.isClosed()) {
                System.out.println("Unable to connect to server. Ensure the server has been started and try again.");
                return null;
            }

            // Send the request to server
            oos.writeObject(new Message(type, request));
            oos.flush();

            // Wait for response from server
            Object response = responseQueue.take();

            return response; // Successfully processed request

        } catch (IOException | InterruptedException e) {
            System.out.println("Error sending request to server: " + e.getMessage());
            return null;
        }
    }


    /**
     * Handles responses that are sent from the server after a request has been sent.
     *
     * @param response message sent from the server
     */
    public static void handleResponse(Message response) {
        if (response.data != null) {
            System.out.println("Response: " + response.data + " type: " + response.type.toString());
        } else {
            System.out.println("Response: null type: " + response.type.toString());
        }
        if (response.type == MessageType.SYNCHRONOUS_RESPONSE || response.type == MessageType.ACKNOWLEDGEMENT) {
            try {
                responseQueue.put(response.data);
            } catch (InterruptedException e) {
                System.out.println("Unable to receive synchronous response from server.");
                System.out.println(e);
            }
        } else {
            for (Observer observer : observerList) {
                Platform.runLater(() -> observer.update(response));
            }
        }
    }


    /**
     * Getter method for user
     */
    public static User getUser() {
        return user;
    }


    /**
     * Validates the recipients email address, sends an email to the recipient with the given subject and body.
     *
     * @param recipient The recipient's email address
     * @param subject The subject of the email
     * @param body The body of the email
     * @throws InvalidEmailException The exception thrown in case of an invalid email
     */
    public static void sendEmail(String recipient, String subject, String body) throws InvalidEmailException {
        // Login credentials for verification email account
        final String gmailUsername = "omgverify300@gmail.com";
        final String gmailPassword = "ozqe mbld etqc luil";

        // Set up the email properties ensuring security (TLS) and authentication
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        // Creates a new session with the login credentials
        Session gmailSession = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(gmailUsername, gmailPassword);
            }
        });

        // Attempt to send the email
        try {
            MimeMessage message = new MimeMessage(gmailSession);
            message.setFrom(gmailUsername);
            message.setRecipients(MimeMessage.RecipientType.TO, InternetAddress.parse(recipient));
            message.setSubject(subject);
            message.setText(body);
            Transport.send(message);

        // Catch any exceptions and throw an InvalidEmailException
        } catch (MessagingException e) {
            throw new InvalidEmailException("Invalid email address" + e);
        }
    }


    /**
     * Adds an observer to the observerList
     *
     * @param observer the observer to add
     **/
    public static void addObserver(Observer observer) {
        if(observer != null && !observerList.contains(observer)){ // Check if the user account exist
            observerList.add(observer);                           // add observer to observer list
        }

    }


    /**
     * Continuously listens for responses from the server in a background thread.
     */
    public static void listenForResponses() {
        Thread listenerThread = new Thread(() -> {

            while (true) {
                Object obj = null;
                try {
                    obj = ois.readObject();
                } catch (IOException | ClassNotFoundException e) {
                    disconnect();
                }
                if (obj instanceof Message) {
                    // cast to Message
                    Message response = (Message) obj;

                    System.out.println("Received response: " + response);

                    handleResponse(response);

                }
            }
        });
        listenerThread.start();
    }


    /**
     * Removes an observer from the observerList
     *
     * @param observer the observer to remove
     **/

    public static void removeObserver(Observer observer) {
        observerList.remove(observer);                          //Remove observer from the observer list
    }


    /**
     * Sends a login request to the server
     *
     * @param user to login
     * @return true if login was successful, false otherwise
     */
    public static boolean loginUser(User user) {
        if (Boolean.TRUE.equals(sendRequestToServer(user, MessageType.LOGIN))) {
            Client.user = user;
            return true;
        } else {
            return false;
        }
    }


    /**
     * Sends a logout request to the server
     *
     * @return true if logout of client was successful, false otherwise
     */
    public static boolean logoutUser() {
        return Boolean.TRUE.equals(sendRequestToServer(user, MessageType.LOGOUT));  // true if request was processed
    }


    public record FriendRequest(String senderID, String targetID) implements Serializable {}


    /**
     * Sends a request to the server for the client to send another player a friend request
     *
     * @param friendRequest the friend request to send
     * @return true if friend request is successful and false if not
     */
    public static boolean sendFriendRequest(FriendRequest friendRequest){
        return Boolean.TRUE.equals(sendRequestToServer(friendRequest, MessageType.SEND_FRIEND_REQUEST));
    }

    public static boolean removeFriendRequest(FriendRequest friendRequest){
        return Boolean.TRUE.equals(sendRequestToServer(friendRequest, MessageType.SEND_REVOKE_FRIEND_REQUEST));
    }


    /**
     * Sends a request to the server to end a match
     *
     * @param gameID the gameID of the match to end
     * @param winnerID the userID of the winner, null if there is a tie
     * @return true if end game is successful and false if not
     */
    public static boolean endGame(String gameID, String winnerID){
        ArrayList<Object> data = new ArrayList<>();
        data.add(gameID);
        data.add(winnerID);
        return Boolean.TRUE.equals(sendRequestToServer(data, MessageType.END_GAME));
    }


    /**
     * Sends a request to join a queue of a game
     *
     * @param gameType type of game to join queue of
     * @return true if the player joined the queue, false otherwise
     */
    public static boolean joinQueue(User user, MatchManager.GameType gameType){
        ArrayList<Object> objects = new ArrayList<>();
        objects.add(user);
        objects.add(gameType);
        return Boolean.TRUE.equals(sendRequestToServer(objects, MessageType.JOIN_QUEUE));
    }


    /**
     * Sends a request to leave a queue of a game
     *
     * @param gameType type of game to leave  queue of
     * @return true if the player left the queue, false otherwise
     */
    public static boolean leaveQueue(User user, MatchManager.GameType gameType){
        ArrayList<Object> objects = new ArrayList<>();
        objects.add(user);
        objects.add(gameType);
        return Boolean.TRUE.equals(sendRequestToServer(objects, MessageType.LEAVE_QUEUE));
    }


    /**
     * Getter method for all users currently online
     *
     * @return array list of all online users
     */
    public static ArrayList<User> getOnlineUsers(){
        ArrayList<User> response = (ArrayList<User>) sendRequestToServer(false, MessageType.GET_ONLINE_USERS);
        System.out.println(response);
        if(response != null){
            return response;
        }
        return new ArrayList<>();
    }

    public record ChallengeRequest(String senderID, String targetID, MatchManager.GameType gameType) implements Serializable {}


    /**
     * Sends a request to server to challenge another player
     *
     * @param challengeRequest challenge request type
     * @return true if the challenge was successful, false otherwise
     */
    public static boolean challengePlayer(ChallengeRequest challengeRequest) {
        return Boolean.TRUE.equals(sendRequestToServer(challengeRequest, MessageType.CHALLENGE_PLAYER));
    }

    /**
     * Sends a request to server to challenge another player
     *
     * @param challengeRequest challenge request type
     * @return true if the challenge was successful, false otherwise
     */
    public static boolean requestMatch(ChallengeRequest challengeRequest) {
        return Boolean.TRUE.equals(sendRequestToServer(challengeRequest, MessageType.MATCH_REQUEST));
    }

    /**
     * Sends a request to the server to update move information
     *
     * @param moveUpdate the move data to send
     * @return true if data is sent successfully and false if not
     */
    public static boolean sendMove(Serializable moveUpdate){
        return Boolean.TRUE.equals(sendRequestToServer(moveUpdate, MessageType.SEND_MOVE));
    }

    public record ChatMessage(String senderID, String senderUsername, String message, HashSet<String> recipientIDs) implements Serializable{
        @Override
        public String toString() {
            return String.format("%-16s > %s\n", senderUsername, message);
        }
    }

    /**
     * Sends a request to the server to send a chat message
     *
     * @param chatMessage the chat message to send
     * @return true if the chat message is sent successfully and false if not
     */
    public static boolean sendChatMessage(ChatMessage chatMessage){
        return Boolean.TRUE.equals(sendRequestToServer(chatMessage, MessageType.SEND_CHAT_MESSAGE));
    }

    public static boolean createMatchRequest(ChallengeRequest challengeRequest){
        return Boolean.TRUE.equals(sendRequestToServer(challengeRequest, MessageType.MATCH_REQUEST));
    }
    public static boolean cancelMatchRequest(ChallengeRequest challengeRequest){
        return Boolean.TRUE.equals(sendRequestToServer(challengeRequest, MessageType.CANCEL_CHALLENGE_REQUEST));
    }

    public static boolean isConnectedToServer() {
        return connectedToServer;
    }

    public static ServerAddress getServerAddress() {
        return serverAddress;
    }
}
