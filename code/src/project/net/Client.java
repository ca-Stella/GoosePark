package project.net;

import project.data.authentication.User;

import java.net.Socket;
import java.util.ArrayList;

public class Client {
    private static  User user;
    public static  final String IP_ADDRESS = "127.0.0.1";
    public static final int PORT = 5000;
    private static  Socket socket;
    private static  ArrayList<Observer> observerList;



    static{
        socket = new Socket(IP_ADDRESS,PORT);   // Initialize the socket
    }


    public static int connectToServer(String ip, int port){
        return 1;
    }

    public static  int sendRequestToServer(Object request, MessageType type){
        return 1;
    }

    public static  void handleResponse(Object response, MessageType type) {}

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
     * @param username The username of the user to read from the DB
     * @return The user object with new information from the DB
     * */
    public static User readUserFromDB(String username) {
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
     *This methods removes an observer from the observerList
     *@param observer
     *@return void
     *
     **/

    public static void removeObserver(Observer observer) {
        observerList.remove(observer);                          //Remove observer from the observer list
    }
}
