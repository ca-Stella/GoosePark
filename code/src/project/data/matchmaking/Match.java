package project.data.matchmaking;

import project.data.authentication.GameData;
import project.data.authentication.User;
import project.data.authentication.UserInformationManager;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Random;

/**
 * Match
 *
 * This class represents a match between players in the game
 *
 * @author Yahya Asmara
 */
public class Match implements Serializable {
    // Instance variables
    private ArrayList<User> players;
    private final String gameID;
    private State state;
    private int startingPlayerIndex; // Index of the starting player (0 or 1)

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
     * - Starting player is randomly selected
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

        // Randomly select starting player (0 or 1)
        Random random = new Random();
        this.startingPlayerIndex = random.nextInt(2);
    }

    /**
     * Constructor for creating a new match with specified starting player
     *
     * @pre
     * - gameID must not be null
     * - players must not be null
     * - exactly 2 players must be provided
     * - gameID must be unique in the system
     * - startingPlayerIndex must be either 0 or 1
     *
     * @post
     * - Match is created with initial state NOT_STARTED
     * - Players are stored in the match
     * - GameID is assigned to the match
     * - Starting player is set to the specified index
     *
     * @param gameID the unique identifier for this match
     * @param players the list of users participating in this match
     * @param startingPlayerIndex the index of the starting player (0 or 1)
     * @throws GameIDExistsException if the game ID already exists in the system
     * @throws NullPointerException if gameID or players is null
     * @throws IllegalArgumentException if the number of players is not exactly 2 or if startingPlayerIndex is invalid
     */
    public Match(String gameID, ArrayList<User> players, int startingPlayerIndex) throws GameIDExistsException, NullPointerException, IllegalArgumentException {
        if (gameID == null) {
            throw new NullPointerException("Game ID cannot be null");
        }

        if (players == null) {
            throw new NullPointerException("Players list cannot be null");
        }

        if (players.size() != 2) {
            throw new IllegalArgumentException("Match must have exactly 2 players");
        }

        if (startingPlayerIndex != 0 && startingPlayerIndex != 1) {
            throw new IllegalArgumentException("Starting player index must be either 0 or 1");
        }

        // Here you would check if gameID already exists in some repository
        // For example: if (GameRepository.exists(gameID)) throw new GameIDExistsException("Game ID " + gameID + " already exists");

        this.gameID = gameID;
        this.players = new ArrayList<>(players);
        this.state = State.NOT_STARTED; // Initial state is NOT_STARTED
        this.startingPlayerIndex = startingPlayerIndex;
    }

    /**
     * Gets the starting player of the match
     *
     * @pre None
     * @post
     * - Returns the user who starts the match
     * - Returned user is one of the two players in the match
     *
     * @return the user who starts the match
     */
    public User getStartingPlayer() {
        return players.get(startingPlayerIndex);
    }

    /**
     * Gets the index of the starting player
     *
     * @pre None
     * @post
     * - Returns the index of the starting player (0 or 1)
     *
     * @return the index of the starting player
     */
    public int getStartingPlayerIndex() {
        return startingPlayerIndex;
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
     * @pre - state must not be null
     * - current state must not be COMPLETE
     * - state transition must be valid
     * @post - Match state is updated
     * - State can only progress forward (NOT_STARTED -> IN_PROGRESS -> COMPLETE)
     *
     * @param state the new state
     * @throws InvalidStateException if the state transition is not allowed
     * @throws NullPointerException  if state is null
     */
    public Match.State setState(State state) throws InvalidStateException, NullPointerException {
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
     * Complete the match and handle post-game functionality
     *
     * @pre
     * - Match must be in IN_PROGRESS state
     *
     * @post
     * - Match state changes to COMPLETE
     * - GameData is created for both players
     * - Each player's game history is updated
     * - Each player's Elo rating is updated
     * - Returns true if match was successfully completed
     *
     * @param winnerID The userID of the winning player
     * @return true if the match was successfully completed
     * @throws InvalidStateException if the match is not in progress
     */
    public boolean completeMatch(String winnerID) throws InvalidStateException {
        if (this.state != State.IN_PROGRESS) {
            throw new InvalidStateException("Match must be in progress to complete it");
        }

        setState(State.COMPLETE);

        // Calculate Elo changes and create GameData for both players
        try {
            User player1 = players.get(0);
            User player2 = players.get(1);

            // get the index of the winner
            int winner = -1; // default to a tie
            if (player1.getUserID().equals(winnerID)) {
                winner = 0;
            } else if (player2.getUserID().equals(winnerID)) {
                winner = 1;
            }

            // Get current Elo ratings
            MatchManager.GameType gameType = convertGameTypeString(getGameType());
            int player1Elo = player1.getElo(gameType);
            int player2Elo = player2.getElo(gameType);

            // Calculate Elo changes based on game result
            int[] eloChanges = calculateEloChanges(player1Elo, player2Elo, winner);
            int player1EloChange = eloChanges[0];
            int player2EloChange = eloChanges[1];

            // Update Elo ratings
            UserInformationManager.changeElo(player1, player1Elo + player1EloChange, gameType);
            UserInformationManager.changeElo(player2, player2Elo + player2EloChange, gameType);

            // Create GameData objects for both players
            GameData.GameResult player1Result, player2Result;

            if (winner == 0) {
                // Player 1 wins, Player 2 loses
                player1Result = GameData.GameResult.WIN;
                player2Result = GameData.GameResult.DEFEAT;
            } else if (winner == 1) {
                // Player 1 loses, Player 2 wins
                player1Result = GameData.GameResult.DEFEAT;
                player2Result = GameData.GameResult.WIN;
            } else {
                // Both players draw
                player1Result = GameData.GameResult.DRAW;
                player2Result = GameData.GameResult.DRAW;
            }

            GameData player1GameData = new GameData(player1Result, gameID, player1EloChange, player2.getUserID());
            GameData player2GameData = new GameData(player2Result, gameID, player2EloChange, player1.getUserID());

            // Update game history for both players
            UserInformationManager.changeGameHistory(player1, player1GameData);
            UserInformationManager.changeGameHistory(player2, player2GameData);

            return true;
        } catch (Exception e) {
            // Log the exception
            System.err.println("Error completing match: " + e.getMessage());
            return false;
        }
    }

    /**
     * Helper method to convert string game type to MatchManager.GameType enum
     *
     * @param gameTypeString the string representation of game type
     * @return the corresponding MatchManager.GameType enum value
     */
    private MatchManager.GameType convertGameTypeString(String gameTypeString) {
        switch (gameTypeString.toLowerCase()) {
            case "chess":
                return MatchManager.GameType.CHESS;
            case "tictactoe":
                return MatchManager.GameType.TIC_TAC_TOE;
            case "connect4":
                return MatchManager.GameType.CONNECT4;
            default:
                throw new IllegalArgumentException("Unknown game type: " + gameTypeString);
        }
    }

    /**
     * Calculate Elo changes for both players based on game result
     *
     * @param player1Elo current Elo of player 1
     * @param player2Elo current Elo of player 2
     * @param winner index of winner (0 for player 1, 1 for player 2, -1 for draw)
     * @return array containing Elo changes [player1EloChange, player2EloChange]
     */
    private int[] calculateEloChanges(int player1Elo, int player2Elo, int winner) {
        // K-factor determines the maximum possible adjustment
        final int K = 32;

        // Calculate expected outcome based on Elo difference
        double expectedScore1 = 1.0 / (1.0 + Math.pow(10, (player2Elo - player1Elo) / 400.0));
        double expectedScore2 = 1.0 / (1.0 + Math.pow(10, (player1Elo - player2Elo) / 400.0));

        // Actual scores based on game result
        double actualScore1, actualScore2;

        if (winner == 0) {
            // Player 1 wins
            actualScore1 = 1.0;
            actualScore2 = 0.0;
        } else if (winner == 1) {
            // Player 2 wins
            actualScore1 = 0.0;
            actualScore2 = 1.0;
        } else {
            // Draw
            actualScore1 = 0.5;
            actualScore2 = 0.5;
        }

        // Calculate Elo adjustments
        int player1Adjustment = (int) Math.round(K * (actualScore1 - expectedScore1));
        int player2Adjustment = (int) Math.round(K * (actualScore2 - expectedScore2));

        return new int[] {player1Adjustment, player2Adjustment};
    }

    /**
     * Provides a string representation of this match
     *
     * @pre None
     * @post
     * - Returns a string with match details
     * - String includes gameID, game type, state, player information, and starting player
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
            sb.append("  ").append(i + 1).append(". ").append(players.get(i));
            if (i == startingPlayerIndex) {
                sb.append(" (Starting Player)");
            }
            sb.append("\n");
        }

        return sb.toString();
    }
}