/**
 * Match
 *
 * This class represents a match between players in the game
 *
 * @author Yahya Asmara
 */
public class Match {
    // Instance variables
    private ArrayList<User> players;
    private String gameID;
    private State state;

    /**
     * Enum representing the possible states of a match
     */
    public enum State {
        WIN, DEFEAT, DRAW
    }

    /**
     * Constructor for creating a new match
     *
     * @param gameID the unique identifier for this match
     * @param players the list of users participating in this match
     */
    public Match(String gameID, ArrayList<User> players) {
    }

    /**
     * Gets the unique identifier for this match
     *
     * @return the game ID of this match
     */
    public String getGameID() {
    }

    /**
     * Sets the state of the match
     *
     * @param state the new state
     * @return the updated state of the match
     */
    public Match.State setState(Match.State state) {
    }

    /**
     * Gets the current state of the match
     *
     * @return the current state of the match
     */
    public Match.State getState() {
    }
}