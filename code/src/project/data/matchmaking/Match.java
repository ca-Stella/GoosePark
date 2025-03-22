package project.data.matchmaking;

import java.util.ArrayList;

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
        COMPLETE, INCOMPLETE
    }

    /**
     * Constructor for creating a new match
     *
     * @param gameID the unique identifier for this match
     * @param players the list of users participating in this match
     * @throws GameIDExistsException if the game ID already exists in the system
     * @throws NullPointerException if gameID or players is null
     */
    public Match(String gameID, ArrayList<User> players) throws GameIDExistsException, NullPointerException {
        if (gameID == null) {
            throw new NullPointerException("Game ID cannot be null");
        }

        if (players == null) {
            throw new NullPointerException("Players list cannot be null");
        }

        // Here you would check if gameID already exists in some repository
        // For example: if (GameRepository.exists(gameID)) throw new GameIDExistsException("Game ID " + gameID + " already exists");

        this.gameID = gameID;
        this.players = new ArrayList<>(players);
        this.state = null; // Initial state is null until explicitly set
    }

    /**
     * Gets the unique identifier for this match
     *
     * @return the game ID of this match
     */
    public String getGameID() {
        return gameID;
    }

    /**
     * Gets the list of players participating in this match
     *
     * @return an ArrayList of users participating in the match
     */
    public ArrayList<User> getPlayers() {
        return new ArrayList<>(players); // Return a copy to maintain encapsulation
    }

    /**
     * Sets the state of the match
     *
     * @param state the new state
     * @return the updated state of the match
     * @throws InvalidStateException if the state transition is not allowed
     * @throws NullPointerException if state is null
     */
    public Match.State setState(Match.State state) throws InvalidStateException, NullPointerException {
        if (state == null) {
            throw new NullPointerException("State cannot be null");
        }

        // Add validation logic if needed for state transitions
        // For example, if a match is already in WIN state, it cannot be changed
        if (this.state != null && this.state == State.WIN || this.state == State.DEFEAT || this.state == State.DRAW) {
            throw new InvalidStateException("Cannot change state once match is finished");
        }

        this.state = state;
        return this.state;
    }

    /**
     * Gets the current state of the match
     *
     * @return the current state of the match
     */
    public Match.State getState() {
        return state;
    }

    // scrapped functionaliy only making two players

    /**
     * Adds a new player to the match if possible
     *
     * @param user the user to add to the match
     * @throws MatchNotPossibleException if adding more players is not possible
     * @throws NullPointerException if user is null

    public void addPlayer(User user) throws MatchNotPossibleException, NullPointerException {
        if (user == null) {
            throw new NullPointerException("User cannot be null");
        }

        // Add game-specific logic here
        // For example, if there's a max player count
        if (this.state != null) {
            throw new MatchNotPossibleException("Cannot add players to a match that has already started");
        }

        players.add(user);
    }
     */

    /**
     * Checks if the match is valid to be started
     *
     * @return true if the match can be started, false otherwise
     */
    public boolean isValid() {
        // Add validation logic
        // For example, need at least 2 players to start a match
        return players.size() >= 2;
    }

    /**
     * Provides a string representation of this match
     *
     * @return a string with match details
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Match ID: ").append(gameID).append("\n");
        sb.append("State: ").append(state == null ? "NOT_STARTED" : state).append("\n");
        sb.append("Players: ").append(players.size()).append("\n");

        for (int i = 0; i < players.size(); i++) {
            sb.append("  ").append(i + 1).append(". ").append(players.get(i)).append("\n");
        }

        return sb.toString();
    }
}