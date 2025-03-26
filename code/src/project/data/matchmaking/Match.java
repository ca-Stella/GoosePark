package project.data.matchmaking;

import project.data.authentication.User;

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
    private final String gameID;
    private State state;

    /**
     * Enum representing the possible states of a match
     */
    public enum State {
        NOT_STARTED, IN_PROGRESS, COMPLETE
    }

    /**
     * Exception thrown when attempting to create a match with a gameID that already exists
     */
    public static class GameIDExistsException extends Exception {
        public GameIDExistsException(String message) {
            super(message);
        }
    }

    /**
     * Exception thrown when attempting an invalid state transition
     */
    public static class InvalidStateException extends Exception {
        public InvalidStateException(String message) {
            super(message);
        }
    }

    /**
     * Constructor for creating a new match
     *
     * @pre
     * - gameID must not be null
     * - players must not be null
     * - exactly 2 players must be provided
     * - gameID must be unique in the system
     *
     * @post
     * - Match is created with initial state NOT_STARTED
     * - Players are stored in the match
     * - GameID is assigned to the match
     *
     * @param gameID the unique identifier for this match
     * @param players the list of users participating in this match
     * @throws GameIDExistsException if the game ID already exists in the system
     * @throws NullPointerException if gameID or players is null
     * @throws IllegalArgumentException if the number of players is not exactly 2
     */
    public Match(String gameID, ArrayList<User> players) throws GameIDExistsException, NullPointerException, IllegalArgumentException {
        if (gameID == null) {
            throw new NullPointerException("Game ID cannot be null");
        }

        if (players == null) {
            throw new NullPointerException("Players list cannot be null");
        }

        if (players.size() != 2) {
            throw new IllegalArgumentException("Match must have exactly 2 players");
        }

        // Here you would check if gameID already exists in some repository
        // For example: if (GameRepository.exists(gameID)) throw new GameIDExistsException("Game ID " + gameID + " already exists");

        this.gameID = gameID;
        this.players = new ArrayList<>(players);
        this.state = State.NOT_STARTED; // Initial state is NOT_STARTED
    }

    /**
     * Gets the unique identifier for this match
     *
     * @pre None
     * @post
     * - Returns the game ID of this match
     * - Returned value is the same as the gameID used to create the match
     *
     * @return the game ID of this match
     */
    public String getGameID() {
        return gameID;
    }

    /**
     * Gets the type of game being played based on the gameID
     *
     * @pre
     * - gameID must not be null
     *
     * @post
     * - Returns a string representing the game type
     * - Returned value will be one of: "chess", "tictactoe", "connect4", or "unknown"
     *
     * @return the game type (chess, tictactoe, or connect4)
     */
    public String getGameType() {
        if (gameID.startsWith("CHS")) {
            return "chess";
        } else if (gameID.startsWith("TTT")) {
            return "tictactoe";
        } else if (gameID.startsWith("CT4")) {
            return "connect4";
        } else {
            return "unknown";
        }
    }

    /**
     * Gets the list of players participating in this match
     *
     * @pre None
     * @post
     * - Returns a copy of the players list
     * - Returned list contains exactly 2 players
     * - Original players list is not modified
     *
     * @return an ArrayList of users participating in the match
     */
    public ArrayList<User> getPlayers() {
        return new ArrayList<>(players); // Return a copy to maintain encapsulation
    }

    /**
     * Gets a specific player from the match
     *
     * @pre
     * - index must be either 0 or 1
     *
     * @post
     * - Returns the user at the specified index
     * - Returned user is one of the two players in the match
     *
     * @param index the index of the player (0 for player 1, 1 for player 2)
     * @return the user at the specified index
     * @throws IndexOutOfBoundsException if the index is invalid
     */
    public User getPlayer(int index) throws IndexOutOfBoundsException {
        return players.get(index);
    }

    /**
     * Sets the state of the match
     *
     * @pre
     * - state must not be null
     * - current state must not be COMPLETE
     * - state transition must be valid
     *
     * @post
     * - Match state is updated
     * - State can only progress forward (NOT_STARTED -> IN_PROGRESS -> COMPLETE)
     *
     * @param state the new state
     * @return the updated state of the match
     * @throws InvalidStateException if the state transition is not allowed
     * @throws NullPointerException if state is null
     */
    private Match.State setState(Match.State state) throws InvalidStateException, NullPointerException {
        if (state == null) {
            throw new NullPointerException("State cannot be null");
        }

        // Add validation logic for state transitions
        if (this.state != null) {
            if (this.state == State.COMPLETE) {
                throw new InvalidStateException("Cannot change state once match is complete");
            }

            // Additional validation for state transitions
            if (this.state == State.NOT_STARTED && state == State.COMPLETE) {
                throw new InvalidStateException("Match cannot go directly from NOT_STARTED to COMPLETE");
            }
        }

        this.state = state;
        return this.state;
    }

    /**
     * Gets the current state of the match
     *
     * @pre None
     * @post
     * - Returns the current state of the match
     * - Returned state will be one of: NOT_STARTED, IN_PROGRESS, or COMPLETE
     *
     * @return the current state of the match
     */
    public Match.State getState() {
        return state;
    }

    /**
     * Checks if the match is valid to be started
     *
     * @pre None
     * @post
     * - Returns true if match has exactly 2 players
     * - Does not modify the match state
     *
     * @return true if the match can be started, false otherwise
     */
    public boolean isValid() {
        // Match is valid if it has exactly 2 players
        return players.size() == 2;
    }

    /**
     * Start the match if it's valid
     *
     * @pre
     * - Match must be in NOT_STARTED state
     * - Match must have exactly 2 players
     *
     * @post
     * - If successful, match state changes to IN_PROGRESS
     * - Returns true if match was successfully started
     * - Returns false if match is not valid
     *
     * @return true if the match was successfully started
     * @throws InvalidStateException if the match is already started or completed
     */
    public boolean startMatch() throws InvalidStateException {
        if (this.state != State.NOT_STARTED) {
            throw new InvalidStateException("Match has already been started or completed");
        }

        if (!isValid()) {
            return false;
        }

        setState(State.IN_PROGRESS);
        return true;
    }

    /**
     * Complete the match
     *
     * @pre
     * - Match must be in IN_PROGRESS state
     *
     * @post
     * - Match state changes to COMPLETE
     * - Returns true if match was successfully completed
     *
     * @return true if the match was successfully completed
     * @throws InvalidStateException if the match is not in progress
     */
    public boolean completeMatch() throws InvalidStateException {
        if (this.state != State.IN_PROGRESS) {
            throw new InvalidStateException("Match must be in progress to complete it");
        }

        setState(State.COMPLETE);
        return true;
    }

    /**
     * Provides a string representation of this match
     *
     * @pre None
     * @post
     * - Returns a string with match details
     * - String includes gameID, game type, state, and player information
     *
     * @return a string with match details
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Match ID: ").append(gameID).append("\n");
        sb.append("Game Type: ").append(getGameType()).append("\n");
        sb.append("State: ").append(state).append("\n");
        sb.append("Players: ").append(players.size()).append("\n");

        for (int i = 0; i < players.size(); i++) {
            sb.append("  ").append(i + 1).append(". ").append(players.get(i)).append("\n");
        }

        return sb.toString();
    }
}