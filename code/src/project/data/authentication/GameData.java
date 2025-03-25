package project.data.authentication;

/**
 * GameData
 *
 * Class that holds data from a game for a specific player, including opponent, GameID, GameResult, elo
 *
 * @author
 */

public class GameData {
    /**
     * Enum for possible game results
     */
    public enum GameResult{
        WIN, DEFEAT, DRAW
    }

    //------CLASS ATTRIBUTES-------
    private GameResult gameResult;
    private String gameID;
    private int elo;
    private User opponent;
    //---END OF CLASS ATTRIBUTES--

    //---CLASS GETTERS---
    public GameResult getGameResult(){
        return this.gameResult;
    }

    public String getGameID(){
        return this.gameID;
    }

    public int getElo(){
        return this.elo;
    }
    public User getOpponent(){
        return this.opponent;
    }




    /**
     * Creates an instance of GameData, which holds data for a game session
     *
     * @param  gameResult Result of the game
     * @param  gameID The ID of the game
     * @param  opponent The username of the opponent
     * @author Person1
     */
    public GameData(GameResult gameResult, String gameID, int elo, String opponent) {
        //using opponent (it's a username), find the User object for that opponent via database
    }
}
