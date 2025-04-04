package project.data.authentication;

import project.data.matchmaking.MatchManager;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * User
 *
 * Contains all attributes of a user
 *
 * @author Nick Holt, Jason Duong
 */

public class User implements Serializable {
    //--ATTRIBUTES FOR USER--
    private int numberOfLoginAttempts = 0;
    private boolean accountLocked = false;
    private String user;
    private String email;
    private String password;
    private HashMap<MatchManager.GameType, Integer> elo = new HashMap<>();//Stores elo rankings for each of the three games
    private ArrayList<GameData> gameHistory;
    private boolean isLoggedin;
    private ArrayList<String> friendsList;
    private ArrayList<String> pendingFriendRequests;
    private final String USER_ID;
    private ProfileAvatar currentAvatar = ProfileAvatar.GOOSE_TOKEN_BLUE;//The default avatar
    //---END OF ATTRIBUTES---

    /**
     * Creates an instance of User. Should not be used to instantiate a user directly. See RegisterUser.registerAccount() to create an instance of User
     *
     * @param  user Username
     * @param  email Email
     * @param  pass Password
     * @param  userID UserID of the player
     * @author Nick Holt
     */
    protected User(String user, String email, String pass, String userID){
        this.user = user;
        this.email = email;
        this.password = pass;
        this.elo.put(MatchManager.GameType.CHESS, 1000);//Sets the default elo rank at 1000 for chess
        this.elo.put(MatchManager.GameType.TIC_TAC_TOE, 1000);//Sets the default elo rank at 1000 for tic tac toe
        this.elo.put(MatchManager.GameType.CONNECT4, 1000);//Sets the default elo rank at 1000 for connect 4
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
     * Changes the user's account locked status. Should not be used to update account status directly
     *
     * @param  isLocked True if account is locked, false otherwise
     * @author Nick Holt
     */
    protected void setAccountLockedStatus(boolean isLocked){
        this.accountLocked = isLocked;
    }


    /**
     * Changes the user's number of login attempts. Should not be used to update the number of log in attempts directly
     *
     * @param  newNumber New number for login attempts
     * @author Nick Holt
     */
    protected void setNumberOfLoginAttempts(int newNumber){
        this.numberOfLoginAttempts = newNumber;
    }

    /**
     * Changes the user's username. Should not be used to update username directly. See UserInformationManager.changeUsername()
     *
     * @param  newUser New username of user
     * @author Nick Holt
     */
    protected void setUsername(String newUser){
        this.user = newUser;
    }

    /**
     * Changes the user's email. Should not be used to update email directly. See UserInformationManager.changeEmail()
     *
     * @param  newEmail New email of user
     * @author Nick Holt
     */
    protected void setEmail(String newEmail){
        this.email = newEmail;
    }

    /**
     * Changes the user's password. Should not be used to update password directly. See UserInformationManager.changePassword()
     *
     * @param  newPass New password of user
     * @author Nick Holt
     */
    protected void setPassword(String newPass){
        this.password = newPass;
    }

    /**
     * Changes the user's elo. Should not be used to update elo directly. See UserInformationManager.changeElo()
     *
     * @param  newElo New elo of user
     * @param  gameType The game in which the elo ranking will change in
     * @author Nick Holt, Jason Duong
     */
    protected void setElo(MatchManager.GameType gameType, int newElo){
        this.elo.put(gameType, newElo);//Replaces the old elo with newElo for the game specified by gameType
    }

    /**
     * Add data to a user's game history. Should not be used to update it directly. See UserInformationManager.changeGameHistory()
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
     * Removes a friend from the user's friends list. Should not be used to update it directly. See FriendsListManager.deleteFriend()
     *
     * @param  friendID ID of friend to remove
     * @author Nick Holt
     */
    protected void removeFriend(String friendID){
        this.friendsList.remove(friendID);
    }

    /**
     * Adds a friend to the user's friends list. Should not be used to update it directly. See FriendsListManager.acceptFriendRequest()
     *
     * @param  playerID ID of player to add as a friend
     * @author Nick Holt, Jason Duong
     */
    protected void addFriend(String playerID){
        this.friendsList.add(playerID);
        this.pendingFriendRequests.remove(playerID);
    }

    /**
     * Removes a player from the user's friend requests. Should not be used to update it directly. See FriendsListManager.rejectFriendRequest()
     *
     * @param  playerID ID of player to remove from friend requests
     * @author Nick Holt
     */
    protected void removeFriendRequest(String playerID){
        this.pendingFriendRequests.remove(playerID);
    }

    /**
     * Adds a player to the user's friend requests. Should not be used to update it directly. See FriendsListManager.sendFriendRequest()
     *
     * @param  playerID ID of player to add to friend requests
     * @author Nick Holt
     */
    protected void addFriendRequest(String playerID){
        pendingFriendRequests.add(playerID);
    }

    /**
     * Changes the avatar of the user. Should not be used to update it directly. See UserInformationManager.changeAvatar()
     *
     * @param  newAvatar Enum of the new avatar to replace the current one
     * @author Jason Duong
     */
    protected void setProfileAvatar(ProfileAvatar newAvatar){
        this.currentAvatar = newAvatar;
    }
    //----END OF CLASS SETTERS----

    //--------CLASS GETTERS-------
    /**
     * Returns user's current avatar in the form of an enum
     *
     * @return An enum that represents the user's current avatar
     * @author Jason Duong
     */
    public ProfileAvatar getCurrentAvatar(){
        return this.currentAvatar;
    }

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
    public ArrayList<String> getFriendsList(){
        return this.friendsList;
    }

    /**
     * Returns the user's friend requests
     *
     * @return Array list of type Integer
     * @author Nick Holt
     */
    public ArrayList<String> getFriendRequests(){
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
     * @param gameType The game in which its associated elo score is returned
     * @return Elo as an int
     * @author Nick Holt, Jason Duong
     */
    public int getElo(MatchManager.GameType gameType){
        return this.elo.get(gameType);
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
     * @return userID as a String
     * @author Nick Holt
     */
    public String getUserID(){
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

    /**
     * Returns the user's draw count
     *
     * @return Draw count as an int
     * @author Nick Holt
     */
    public int getDrawCount(){
        int draws = 0;
        for(GameData game : gameHistory){
            if (game.getGameResult() == GameData.GameResult.DRAW){
                draws += 1;
            }
        }
        return draws;
    }
    //----END OF CLASS GETTERS----

    //--OVERRIDE METHODS--
    /**
     * Determines if the User object is equal to another User object
     *
     * @param  otherUser The other User object that will be compared with this one
     * @return True if both objects are equal (their userID are the same), false otherwise
     * @author Jason Duong
     */
    @Override
    public boolean equals(Object otherUser){
        //--Checks if otherUser is an instance of the User class--
        if (!(otherUser instanceof User)){
            return false;//otherUser isn't a User object
        }
        //--------------------------------------------------------

        //--Checks if otherUser matches in userID--
        if (this.getUserID().equals(((User) otherUser).getUserID())){
            return true;
        }
        //-----------------------------------------

        return false;//Shouldn't reach this point but if it somehow does, returns false to be safe
    }
    //--------------------
}
