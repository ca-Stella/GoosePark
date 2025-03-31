package project.net;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.DocumentSnapshot;
import project.data.authentication.GameData;
import project.data.authentication.User;
import project.data.authentication.exceptions.InvalidEmailException;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.Firestore;

import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.Socket;
import java.util.*;

import java.util.concurrent.SynchronousQueue;

import jakarta.mail.*;
import jakarta.mail.internet.*;

public class Client {
    private static User user;
    private static Socket socket;
    private static ArrayList<Observer> observerList;
    private static ObjectOutputStream oos;
    private static ObjectInputStream ois;
    private static SynchronousQueue<Object> responseQueue;

    /**
     * Initializes connection with server and creates input/output
     * streams for sending and receiving objects.
     */
    static {
        connectToServer("127.0.0.1", 5000);

        try {
            oos = new ObjectOutputStream(socket.getOutputStream());
            oos.flush();
            ois = new ObjectInputStream(socket.getInputStream());
        } catch (IOException e) {
            System.out.println("Error connecting client.");
        }
    }

    /**
     * Attempts to connect the client to the server.
     *
     * @param ip the IP address of the server
     * @param port the port the server is listening for connections on
     * @return true if the client connects successfully, false otherwise
     */
    public static boolean connectToServer(String ip, int port){
        if (socket == null) {
            try {
                socket = new Socket(ip, port);   // Initialize the socket
                return true;
            } catch (IOException e) {
                System.out.println("Unable to connect to server. Ensure the server has been started and try again.");
            }
        }
        return false;
    }

    /**
     * Sends a request to the server to be handled.
     * @param request: the data of the request
     * @param type: the type of message being sent to the server
     */
    public static Object sendRequestToServer(Serializable request, MessageType type){
        try {
            if (socket == null || socket.isClosed()) {
                System.out.println("Unable to connect to server. Ensure the server has been started and try again.");
                return -1;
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

    public static  void handleResponse(Message response) {
        for(Observer observer : observerList){
            observer.update(response);
        }
    }

    public User getUser() {
        return null;
    }

    private static Firestore initDB() {
        // Use a service account
        try {
            InputStream serviceAccount = new FileInputStream("src/main/resources/seng300-w25-db-firebase-adminsdk-fbsvc-b24bed2551.json");
            GoogleCredentials credentials = GoogleCredentials.fromStream(serviceAccount);
            FirebaseOptions options = new FirebaseOptions.Builder()
                    .setCredentials(credentials)
                    .build();
            FirebaseApp.initializeApp(options);

            Firestore db = FirestoreClient.getFirestore();
            System.out.println("Firestore initialized successfully!");

            return db;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * This method adds a new user to the database. Autheniaction's methods first have to make a user then
     * call this method for it to be added to the database. It takes in the new user that was created as
     * a parameter. Returns a boolean value, false if adding the user was unsuccessful.
     *
     * @param user The new user created by the authenication team's code
     * @return Boolean value that signifies whether adding the user was successful
     * */
    public static boolean addUserToDB(User user) {
        return false;
    }

    /**
     * Looks up user in the database. Takes in a User object as param, it really only needs the username attribute
     * when the method is called. The method then makes a request to the DB using the username and then the DB returns
     * the rest of the attributes that the user should have. With the information from the DB the user object is editted
     * and returned.
     *
     * @param userID The username of the user to read from the DB
     * @return The user object with new information from the DB
     * */
    public static User readUserFromDB(String userID) {
        try {
            Firestore db = initDB();
            DocumentReference docRef = db.collection("users").document(userID);
            // asynchronously retrieve the document
            ApiFuture<DocumentSnapshot> future = docRef.get();

            // future.get() blocks on response
            DocumentSnapshot document = future.get();


            if (document.exists()) {
                Map<String, Object> resp = document.getData();
                System.out.println("Document data: " + resp);

                User user = new User((String)resp.get("user_name"), (String)resp.get("email"), (String)resp.get("password"),
                        (String)userID);


                List<Object> objects2 = Arrays.asList(resp.get("gameHistory"));
                System.out.println(objects2);

            } else {
                System.out.println("No such document!");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    /**
     * Returns an ArrayList of all users in the database.
     *
     * @return The ArrayList with User objects, contains all users in DB
     * */
    public static ArrayList<User> readAllUsersFromDB() {
        return null;
    }

    /**
     * Looks up user in the database. Takes in a User object as param, the user to be editted on the DB. The method then
     * updates the user information on the DB. The method then returns a boolean value indicating whether the update
     * was successful, false if unsuccessful.
     *
     * @param user The user object with new information that needs to be updated on the DB
     * @return Boolean value indicating whether the update was successful, false if unsuccessful.
     * */
    public static boolean updateUserInfoDB(User user) {
        return false;
    }

    /**
     * Validates the recipients email address, sends an email to the recipient with the given subject and body.
     * @param recipient The recipient's email address
     * @param subject The subject of the email
     * @param body The body of the email
     * @throws InvalidEmailException The exception thrown in case of an invalid email
     */
    public static void sendEmail(String recipient, String subject, String body) throws InvalidEmailException {
        // Login credentials for verification email account
        final String gmailUsername = "omgverify300@gmail.com";
        final String gmailPassword = "seng300-is-interesting";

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
            throw new InvalidEmailException("Invalid email address");
        }
    }

    /**
     *This methods removes an observer from the observerList
     *@param observer
     *@return void
     *
     **/
    public static  void addObserver(Observer observer) {
        if(observer != null && !observerList.contains(observer)){ // Check if the user account exist
            observerList.add(observer);                           // add observer to observer list
        }

    }

    /**
     * Continuously listens for responses from the server in a background thread.
     * @return void
     *
     */
    public static void listenForResponses() {
        Thread listenerThread = new Thread(() -> {

            while (true) {
                Object obj = null;
                try {
                    obj = ois.readObject();
                } catch (IOException | ClassNotFoundException e) {
                    throw new RuntimeException(e);
                }
                if (obj instanceof Message) {
                    // cast to Message
                    Message response = (Message) obj;

                    // for knathan: currently just printing, other stuff implement here!
                    System.out.println("Received response: " + response);

                }
            }
        });
        listenerThread.start();
    }

    /**
     *This methods removes an observer from the observerList
     *@param observer
     *@return void
     *
     **/

    public static void removeObserver(Observer observer) {
        observerList.remove(observer);                          //Remove observer from the observer list
    }

    /**
     * Sends a login request to the server
     * @param user to login
     * @return true if login was successful, false otherwise
     */
    public static boolean loginUser(User user) {
        Object req = sendRequestToServer(user, MessageType.LOGIN);
        return req != null; // true if request was processed
    }

    /**
     * Sends a logout request to the server
     * @return true if logout of client was successful, false otherwise
     */
    public static boolean logoutUser() {
        Object req = sendRequestToServer(user, MessageType.LOGOUT);
        return req != null; // true if request was processed
    }

    /**
     * @param friendRequestData
     * @return true if friend request is successful and false if not
     */
    public static boolean sendFriendRequest(Serializable friendRequestData){
        Object req = sendRequestToServer(friendRequestData, MessageType.SEND_FRIEND_REQUEST);
        return req != null;
    }

    /**
     * @param gameID the gameID of the match to end
     * @param winner the winner (player1 = 0, player2 = 1, draw = -1)
     * @return true if end game is successful and false if not
     */
    public static boolean endGame(String gameID, int winner){
        ArrayList<Object> data = new ArrayList<>();
        data.add(gameID);
        data.add(winner);
        Object req = sendRequestToServer(data, MessageType.END_GAME);
        return req != null;
    }



}
