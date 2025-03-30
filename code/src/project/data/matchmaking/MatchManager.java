package project.data.matchmaking;
import project.data.authentication.User;

import java.util.ArrayList;

/**
 * MatchManager
 *
 * This class manages the creation of a match between 2 players
 * It exists on the Server and is responsible for creation and removal of all Match objects
 * regardless of game type.
 *
 * @author Mekyah Stephenson, Hayden Dusyk, Yahya Asmara
 */
public class MatchManager {
    /**
     * Enum representing the different types of games supported by the system
     * Used to coordinate between QueueManagers (one per game type) and the MatchManager
     */
    public enum GameType {
        CHESS("CHS"),
        TIC_TAC_TOE("TTT"),
        CONNECT4("CT4");

        private final String prefix;

        GameType(String prefix) {
            this.prefix = prefix;
        }

        public String getPrefix() {
            return prefix;
        }

        /**
         * Get the GameType from a game ID string
         *
         * @param gameID the game ID to parse
         * @return the corresponding GameType, or null if not recognized
         */
        public static GameType fromGameID(String gameID) {
            if (gameID == null || gameID.isEmpty()) {
                return null;
            }

            if (gameID.startsWith(CHESS.prefix)) {
                return CHESS;
            } else if (gameID.startsWith(TIC_TAC_TOE.prefix)) {
                return TIC_TAC_TOE;
            } else if (gameID.startsWith(CONNECT4.prefix)) {
                return CONNECT4;
            }

            return null;
        }

        /**
         * Get a string representation of the game type
         *
         * @return a lowercase string name of the game type
         */
        @Override
        public String toString() {
            switch (this) {
                case CHESS:
                    return "chess";
                case TIC_TAC_TOE:
                    return "tictactoe";
                case CONNECT4:
                    return "connect4";
                default:
                    return "unknown";
            }
        }
    }

    final int PLAYERS = 2;

    // Counters that represents the number suffix associated in GameID
    private int chessGameCounter = 0;
    private int ticTacToeGameCounter = 0;
    private int connect4GameCounter = 0;
    private ArrayList<Match> activeMatches = new ArrayList<Match>();

    public MatchManager() {
    }

    /**
     * Set the chess game counter to a specific value
     * Used to restore counter value from persistence
     *
     * @param counter The value to set the chess game counter to
     */
    public void setChessGameCounter(int counter) {
        if (counter >= 0) {
            this.chessGameCounter = counter;
        } else {
            throw new IllegalArgumentException("Counter value cannot be negative");
        }
    }

    /**
     * Set the tic-tac-toe game counter to a specific value
     * Used to restore counter value from persistence
     *
     * @param counter The value to set the tic-tac-toe game counter to
     */
    public void setTicTacToeGameCounter(int counter) {
        if (counter >= 0) {
            this.ticTacToeGameCounter = counter;
        } else {
            throw new IllegalArgumentException("Counter value cannot be negative");
        }
    }

    /**
     * Set the connect4 game counter to a specific value
     * Used to restore counter value from persistence
     *
     * @param counter The value to set the connect4 game counter to
     */
    public void setConnect4GameCounter(int counter) {
        if (counter >= 0) {
            this.connect4GameCounter = counter;
        } else {
            throw new IllegalArgumentException("Counter value cannot be negative");
        }
    }

    /**
     * Get the current chess game counter value
     * Used for saving counter to persistence
     *
     * @return The current chess game counter value
     */
    public int getChessGameCounter() {
        return this.chessGameCounter;
    }

    /**
     * Get the current tic-tac-toe game counter value
     * Used for saving counter to persistence
     *
     * @return The current tic-tac-toe game counter value
     */
    public int getTicTacToeGameCounter() {
        return this.ticTacToeGameCounter;
    }

    /**
     * Get the current connect4 game counter value
     * Used for saving counter to persistence
     *
     * @return The current connect4 game counter value
     */
    public int getConnect4GameCounter() {
        return this.connect4GameCounter;
    }

    /**
     * Get all currently active matches
     *
     * @return ArrayList of all active matches regardless of game type
     */
    public ArrayList<Match> getActiveMatches() {
        return new ArrayList<>(activeMatches); // Return copy for encapsulation
    }

    /**
     * Get active matches of a specific game type
     *
     * @param gameType the type of game to filter by
     * @return ArrayList of active matches of the specified game type
     */
    public ArrayList<Match> getActiveMatches(GameType gameType) {
        ArrayList<Match> filteredMatches = new ArrayList<>();
        for (Match match : activeMatches) {
            String prefix = gameType.getPrefix();
            if (match.getGameID().startsWith(prefix)) {
                filteredMatches.add(match);
            }
        }
        return filteredMatches;
    }

    /**
     * @author Hayden Dusyk
     * Add a new match to the matches array
     *
     * @param newMatch, the new Match that was started
     */
    public void addMatch(Match newMatch) {
        if (newMatch != null) {
            activeMatches.add(newMatch);

            // Update the appropriate counter if needed based on the match's game ID
            // This ensures counter values stay in sync when matches are added directly
            String gameID = newMatch.getGameID();
            GameType gameType = GameType.fromGameID(gameID);

            if (gameType != null) {
                try {
                    // Extract the numeric part of the game ID and update the counter if necessary
                    String numericPart = gameID.substring(gameType.getPrefix().length());
                    int gameNumber = Integer.parseInt(numericPart);

                    // If the extracted number is greater than or equal to our current counter,
                    // update the counter to be one higher to avoid duplicates in future
                    switch (gameType) {
                        case CHESS:
                            if (gameNumber >= chessGameCounter) {
                                chessGameCounter = gameNumber + 1;
                            }
                            break;
                        case TIC_TAC_TOE:
                            if (gameNumber >= ticTacToeGameCounter) {
                                ticTacToeGameCounter = gameNumber + 1;
                            }
                            break;
                        case CONNECT4:
                            if (gameNumber >= connect4GameCounter) {
                                connect4GameCounter = gameNumber + 1;
                            }
                            break;
                    }
                } catch (NumberFormatException | IndexOutOfBoundsException e) {
                    // Log but don't throw an exception as this is a secondary operation
                    System.err.println("Warning: Could not parse game number from ID: " + gameID);
                }
            }
        } else throw new NullPointerException("Match cannot be null");
    }

    /**
     * Creates a new Match of the given type, between the given players
     *
     * @param gameType the type of games that the new match will be
     * @param player1 one of the player in the new match
     * @param player2 one of the player in the new match
     * @return the gameID of the newly created match
     * @throws Match.GameIDExistsException if the game ID already exists
     */
    public String createMatch(GameType gameType, User player1, User player2) throws Match.GameIDExistsException {
        if ((gameType != null) && (player1 != null) && (player2 != null)) {
            // Generate a unique game ID based on the game type
            String gameID = generateGameID(gameType);

            ArrayList<User> players = new ArrayList<User>();
            players.add(player1);
            players.add(player2);

            Match newMatch = new Match(gameID, players);
            addMatch(newMatch);

            return gameID;
        } else throw new NullPointerException("parameters cannot be null");
    }

    /**
     * Generates a unique game ID for a specific game type
     * Each game type has its own counter to ensure uniqueness
     *
     * @param gameType the type of game to generate an ID for
     * @return a unique game ID
     */
    private String generateGameID(GameType gameType) {
        String prefix = gameType.getPrefix();
        int gameNumber;

        switch (gameType) {
            case CHESS:
                gameNumber = chessGameCounter++;
                break;
            case TIC_TAC_TOE:
                gameNumber = ticTacToeGameCounter++;
                break;
            case CONNECT4:
                gameNumber = connect4GameCounter++;
                break;
            default:
                throw new IllegalArgumentException("Unknown game type");
        }

        return prefix + gameNumber;
    }

    /**
     * Gets the highest game ID number currently in use for a specific game type
     * This can be used to verify or update counter values
     *
     * @param gameType the type of game to check
     * @return the highest game number found, or -1 if no matches of that type exist
     */
    public int getHighestGameNumber(GameType gameType) {
        String prefix = gameType.getPrefix();
        int highestNumber = -1;

        for (Match match : activeMatches) {
            String gameID = match.getGameID();
            if (gameID.startsWith(prefix)) {
                try {
                    int number = Integer.parseInt(gameID.substring(prefix.length()));
                    if (number > highestNumber) {
                        highestNumber = number;
                    }
                } catch (NumberFormatException | IndexOutOfBoundsException e) {
                    // Skip game IDs that don't follow the expected format
                    continue;
                }
            }
        }

        return highestNumber;
    }

    /**
     * Synchronizes all game counters with the highest values currently in use
     * This is useful when loading existing matches from persistence
     */
    public void synchronizeCounters() {
        int highestChessNumber = getHighestGameNumber(GameType.CHESS);
        int highestTTTNumber = getHighestGameNumber(GameType.TIC_TAC_TOE);
        int highestC4Number = getHighestGameNumber(GameType.CONNECT4);

        if (highestChessNumber >= 0 && highestChessNumber >= chessGameCounter) {
            chessGameCounter = highestChessNumber + 1;
        }

        if (highestTTTNumber >= 0 && highestTTTNumber >= ticTacToeGameCounter) {
            ticTacToeGameCounter = highestTTTNumber + 1;
        }

        if (highestC4Number >= 0 && highestC4Number >= connect4GameCounter) {
            connect4GameCounter = highestC4Number + 1;
        }
    }

    /**
     * @author Hayden Dusyk
     * Removes an ended match from the matches array
     *
     * @param endedMatch, the match that just ended.
     */
    public void removeMatch(Match endedMatch) {
        if (endedMatch != null) {
            if (endedMatch.getState() == Match.State.COMPLETE) {
                activeMatches.remove(endedMatch);
            } else {
                throw new IllegalStateException("Cannot remove a match that is not in COMPLETE state");
            }
        } else throw new NullPointerException("Match cannot be null");
    }

    /**
     * @author Hayden Dusyk
     * Removes a Match from the activeMatches array, via gameID
     *
     * @param gameID the gameID of the Match to be removed
     * @throws IllegalStateException if the match is not in COMPLETE state
     */
    public void removeMatch(String gameID) {
        for (int i = 0; i < activeMatches.size(); i++) {
            Match tempMatch = activeMatches.get(i);
            if (tempMatch.getGameID().equals(gameID)) {
                if (tempMatch.getState() == Match.State.COMPLETE) {
                    activeMatches.remove(i);
                    return;
                } else {
                    throw new IllegalStateException("Cannot remove a match that is not in COMPLETE state");
                }
            }
        }
        throw new RuntimeException("No match with given gameID is currently active");
    }

    /**
     * Gets a match by its ID
     *
     * @param gameID the ID of the match to retrieve
     * @return the Match object, or null if not found
     */
    public Match getMatch(String gameID) {
        for (Match match : activeMatches) {
            if (match.getGameID().equals(gameID)) {
                return match;
            }
        }
        return null;
    }
}