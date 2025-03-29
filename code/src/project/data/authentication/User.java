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
     * @author Nick Holt
     */
    protected User(String user, String email, String pass, int userID){
        this.user = user;
        this.email = email;
        this.password = pass;
        this.elo = 1000; // Default elo?
        this.gameHistory = new ArrayList<>();
        this.friendsList = new ArrayList<>();
        this.pendingFriendRequests = new ArrayList<>();
        this.isLoggedin = false;
        this.USER_ID = userID;
    }

    /**
     * Logs out of the user's account
     *
     * @author Nick Holt
     */
    public void logOut(){
        this.isLoggedin = false;
    }

    //--------CLASS SETTERS-------
    /**
     * Changes the user's account locked status. Should not be used to update username directly
     *
     * @param  isLocked True if account is locked, false otherwise
     * @author Nick Holt
     */
    protected void setAccountLockedStatus(boolean isLocked){
        this.accountLocked = true;
    }


    /**
     * Changes the user's number of login attempts. Should not be used to update username directly
     *
     * @param  newNumber New number for login attempts
     * @author Nick Holt
     */
    protected void setNumberOfLoginAttempts(int newNumber){
        this.numberOfLoginAttempts = newNumber;
    }

    /**
     * Changes the user's username. Should not be used to update username directly
     *
     * @param  newUser New username of user
     * @author Nick Holt
     */
    protected void setUsername(String newUser){
        this.user = newUser;
    }

    /**
     * Changes the user's email. Should not be used to update email directly
     *
     * @param  newEmail New email of user
     * @author Nick Holt
     */
    protected void setEmail(String newEmail){
        this.email = newEmail;
    }

    /**
     * Changes the user's password. Should not be used to update password directly
     *
     * @param  newPass New password of user
     * @author Nick Holt
     */
    protected void setPassword(String newPass){
        this.password = newPass;
    }

    /**
     * Changes the user's elo. Should not be used to update elo directly
     *
     * @param  newElo New elo of user
     * @author Nick Holt
     */
    protected void setElo(int newElo){
        this.elo = newElo;
    }

    /**
     * Add data to a user's game history. Should not be used to update it directly
     *
     * @param  data New game history data to add onto existing data
     * @author Nick Holt
     */
    protected void setGameHistory(GameData data){
        gameHistory.add(data);
    }

    /**
     * Changes the user's login status. Should not be used to update it directly
     *
     * @param  newState New login state
     * @author Nick Holt
     */
    protected void setLoginStatus(boolean newState){
        isLoggedin = newState;
    }

    /**
     * Removes a friend from the user's friends list. Should not be used to update it directly
     *
     * @param  friend Friend to remove
     * @author Nick Holt
     */
    protected void removeFriend(User friend){
        this.friendsList.remove(friend);
    }

    /**
     * Removes a friend to the user's friends list. Should not be used to update it directly
     *
     * @param  player Player to add as a friend
     * @author Nick Holt
     */
    protected void addFriend(User player){
        this.friendsList.add(player);
    }

    /**
     * Removes a player from the user's friend requests. Should not be used to update it directly
     *
     * @param  player Player to remove from friend requests
     * @author Nick Holt
     */
    protected void removeFriendRequest(User player){
        this.pendingFriendRequests.remove(player);
    }

    /**
     * Adds a player to the user's friend requests. Should not be used to update it directly
     *
     * @param  player Player to add to friend requests
     * @author Nick Holt
     */
    protected void addFriendRequest(User player){
        pendingFriendRequests.add(player);
    }

    /**
     * Sets user's unique ID, should not be accessed...
     *
     * @param  ID to give to the user
     * @author Nick Holt
     */
    protected void setUserID(int ID){
        this.USER_ID = ID;
    }
    //----END OF CLASS SETTERS----

    //--------CLASS GETTERS-------
    /**
     * Returns user's number of login attempts
     *
     * @return Number of login attempts
     * @author Nick Holt
     */
    public int getNumberOfLoginAttempts(){
        return this.numberOfLoginAttempts;
    }

    /**
     * Returns the user's account locked status
     *
     * @return True if account is locked, false otherwise
     * @author Nick Holt
     */
    public boolean getAccountLockedStatus(){
        return this.accountLocked;
    }

    /**
     * Returns the user's friends list
     *
     * @return Array list of type Integer
     * @author Nick Holt
     */
    public ArrayList<Integer> getFriendsList(){
        return this.friendsList;
    }

    /**
     * Returns the user's friend requests
     *
     * @return Array list of type Integer
     * @author Nick Holt
     */
    public ArrayList<Integer> getFriendRequests(){
        return this.pendingFriendRequests;
    }

    /**
     * Returns the user's username
     *
     * @return Username as a String
     * @author Nick Holt
     */
    public String getUsername(){
        return this.user;
    }

    /**
     * Returns the user's email
     *
     * @return Email as a String
     * @author Nick Holt
     */
    public String getEmail(){
        return this.email;
    }

    /**
     * Returns the user's password
     *
     * @return Password as a String
     * @author Nick Holt
     */
    public String getPassword(){
        return this.password;
    }

    /**
     * Returns the user's elo score
     *
     * @return Elo as an int
     * @author Nick Holt
     */
    public int getElo(){
        return this.elo;
    }

    /**
     * Returns the user's game history
     *
     * @return Array list of type GameData
     * @author Nick Holt
     */
    public ArrayList<GameData> getGameHistory(){
        return this.gameHistory;
    }

    /**
     * Returns the user's log in status
     *
     * @return Boolean - true if logged in, false otherwise
     * @author Nick Holt
     */
    public boolean getLoginStatus(){
        return isLoggedin;
    }

    /**
     * Returns the user's ID
     *
     * @return userID as an Integer
     * @author Nick Holt
     */
    public int getUserID(){
        return this.USER_ID;
    }

    /**
     * Returns the user's win count
     *
     * @return Win count as an int
     * @author Nick Holt
     */
    public int getWinCount(){
        int wins = 0;
        for(GameData game : gameHistory){
            if (game.getGameResult() == GameData.GameResult.WIN){
                wins += 1;
            }
        }
        return wins;
    }

    /**
     * Returns the user's loss count
     *
     * @return Loss count as an int
     * @author Nick Holt
     */
    public int getLossCount(){
        int losses = 0;
        for(GameData game : gameHistory){
            if (game.getGameResult() == GameData.GameResult.DEFEAT){
                losses += 1;
            }
        }
        return losses;
    }
    //----END OF CLASS GETTERS----
}
