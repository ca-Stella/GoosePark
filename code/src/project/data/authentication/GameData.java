package project.data.authentication;

import java.io.Serializable;

/**
 * GameData
 *
 * Class that holds data from a game for a specific player, including opponent, GameID, GameResult, elo
 *
 * @author Nick Holt, Jason Duong
 */

public class GameData implements Serializable {
    /**
     * Enum for possible game results
     */
    public enum GameResult{
        WIN, DEFEAT, DRAW
    }

    //------CLASS ATTRIBUTES-------
    private GameResult gameResult;
    private String gameID;
    private int changeInElo;
    private String opponentID;
    //---END OF CLASS ATTRIBUTES---

    //------CLASS GETTERS-------
    public GameResult getGameResult(){
        return this.gameResult;
    }

    public String getGameID(){
        return this.gameID;
    }

    public int getChangeInElo(){
        return this.changeInElo;
    }

    public String getOpponentID(){
        return this.opponentID;
    }
    //---END OF CLASS GETTERS---

    /**
     * Creates an instance of GameData, which holds data for a game session
     *
     * @param  gameResult Result of the game
     * @param  gameID The ID of the game
     * @param  opponentID The user ID of the opponent
     * @param  changeInElo The change in a player's elo as a result of the game session (Pass negative if elo is reduced)
     * @author Jason Duong
     */
    public GameData(GameResult gameResult, String gameID, int changeInElo, String opponentID) {
        this.gameResult = gameResult;
        this.gameID = gameID;
        this.changeInElo = changeInElo;
        this.opponentID = opponentID;
    }
}
