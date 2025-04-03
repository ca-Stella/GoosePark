package project.data.authentication;

import java.util.ArrayList;

/**
 * User
 *
 * Contains all attributes of a user
 *
 * @author
 */

public class User {
    //--ATTRIBUTES FOR USER--
    private int numberOfLoginAttempts = 0;
    private boolean accountLocked = false;
    private String user;
    private String email;
    private String password;
    private int elo;
    private ArrayList<GameData> gameHistory;
    private boolean isLoggedin;
    private ArrayList<Integer> friendsList;
    private ArrayList<Integer> pendingFriendRequests;
    private final int USER_ID;
    //---END OF ATTRIBUTES---

    /**
     * Creates an instance of User. Should not be used to instantiate a user directly
     *
     * @param  user Username
     * @param  email Email
     * @param  pass Password
     * @param  userID Unique identifier for the user
     * @author Person1
     */
    protected User(String user, String email, String pass, int userID){
        //initialize default value for elo
        //initialize array list gameHistory
        this.USER_ID = userID;
    }

    /**
     * Logs out of the user's account
     *
     * @author Person1
     */
    public void logOut(){
        //code
    }

    //--------CLASS SETTERS-------
    /**
     * Changes the user's account locked status. Should not be used to update username directly
     *
     * @param  isLocked True if account is locked, false otherwise
     * @author Person1
     */
    protected void setAccountLockedStatus(boolean isLocked){
        //code
    }

    /**
     * Changes the user's number of login attempts. Should not be used to update username directly
     *
     * @param  newNumber New number for login attempts
     * @author Person1
     */
    protected void setNumberOfLoginAttempts(int newNumber){
        //code
    }

    /**
     * Changes the user's username. Should not be used to update username directly
     *
     * @param  newUser New username of user
     * @author Person1
     */
    protected void setUsername(String newUser){
        //code
    }

    /**
     * Changes the user's email. Should not be used to update email directly
     *
     * @param  newEmail New email of user
     * @author Person1
     */
    protected void setEmail(String newEmail){
        //code
    }

    /**
     * Changes the user's password. Should not be used to update password directly
     *
     * @param  newPass New password of user
     * @author Person1
     */
    protected void setPassword(String newPass){
        //code
    }

    /**
     * Changes the user's elo. Should not be used to update elo directly
     *
     * @param  newElo New elo of user
     * @author Person1
     */
    protected void setElo(int newElo){
        //code
    }

    /**
     * Add data to a user's game history. Should not be used to update it directly
     *
     * @param  data New game history data to add onto existing data
     * @author Person1
     */
    protected void setGameHistory(GameData data){
        //code
    }

    /**
     * Changes the user's login status. Should not be used to update it directly
     *
     * @param  newState New login state
     * @author Person1
     */
    protected void setLoginStatus(boolean newState){
        //code
    }

    /**
     * Removes a friend from the user's friends list. Should not be used to update it directly
     *
     * @param  friendID User ID of the friend to remove
     * @author Person1
     */
    protected void removeFriend(int friendID){
        //code
    }

    /**
     * Adds a friend to the user's friends list. Should not be used to update it directly
     *
     * @param  playerID Player ID to add as a friend
     * @author Person1
     */
    protected void addFriend(int playerID){
        //code
    }

    /**
     * Removes a player from the user's friend requests. Should not be used to update it directly
     *
     * @param  playerID Player ID to remove from friend requests
     * @author Person1
     */
    protected void removeFriendRequest(int playerID){
        //code
    }

    /**
     * Adds a player to the user's friend requests. Should not be used to update it directly
     *
     * @param  playerID Player ID to add to friend requests
     * @author Person1
     */
    protected void addFriendRequest(int playerID){
        //code
    }
    //----END OF CLASS SETTERS----

    //--------CLASS GETTERS-------
    /**
     * Returns user's ID
     *
     * @return User's ID
     * @author Jason Duong
     */
    public int getUserID(){
        return this.USER_ID;
    }

    /**
     * Returns user's number of login attempts
     *
     * @return Number of login attempts
     * @author Person1
     */
    public int getNumberOfLoginAttempts(){
        return -1;
    }

    /**
     * Returns the user's account locked status
     *
     * @return True if account is locked, false otherwise
     * @author Person1
     */
    public boolean getAccountLockedStatus(){
        return false;
    }

    /**
     * Returns the user's friends list
     *
     * @return Array list of type Integer
     * @author Person1
     */
    public ArrayList<Integer> getFriendsList(){
        return null;
    }

    /**
     * Returns the user's friend requests
     *
     * @return Array list of type Integer
     * @author Person1
     */
    public ArrayList<Integer> getFriendRequests(){
        return null;
    }

    /**
     * Returns the user's username
     *
     * @return Username as a String
     * @author Person1
     */
    public String getUsername(){
        return null;
    }

    /**
     * Returns the user's email
     *
     * @return Email as a String
     * @author Person1
     */
    public String getEmail(){
        return null;
    }

    /**
     * Returns the user's password
     *
     * @return Password as a String
     * @author Person1
     */
    public String getPassword(){
        return null;
    }

    /**
     * Returns the user's elo score
     *
     * @return Elo as an int
     * @author Person1
     */
    public int getElo(){
        return -1;
    }

    /**
     * Returns the user's game history
     *
     * @return Array list of type GameData
     * @author Person1
     */
    public ArrayList<GameData> getGameHistory(){
        return null;
    }

    /**
     * Returns the user's log in status
     *
     * @return Boolean - true if logged in, false otherwise
     * @author Person1
     */
    public boolean getLoginStatus(){
        return false;
    }

    /**
     * Returns the user's win count
     *
     * @return Win count as an int
     * @author Person1
     */
    public int getWinCount(){
        return -1;
    }

    /**
     * Returns the user's loss count
     *
     * @return Loss count as an int
     * @author Person1
     */
    public int getLossCount(){
        return -1;
    }
    //----END OF CLASS GETTERS----
}
