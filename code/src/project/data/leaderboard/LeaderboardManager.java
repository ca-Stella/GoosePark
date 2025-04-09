package project.data.leaderboard;
import project.data.authentication.Database;
import project.data.authentication.GameData;
import project.data.authentication.User;
import project.data.matchmaking.MatchManager;
import project.net.Client;

import java.util.ArrayList;

/**
 * This class is used to manage the setup, sort, and display of users in the form of a leaderboard
 *
 * @author Linus Yang, Mekyah Stephenson
 */

public class LeaderboardManager {

    private enum SortType {
        ELO, WINRATE, WINS
    }

    MatchManager.GameType gameType = null; // can be either all games, or individual games: chess, ttt, cn4

    boolean descending = true; // if true, users with the highest (sortMethod) will be at the top of the leaderboard.

    ArrayList<User> leaderboard = new ArrayList<>();

    SortType sortType = SortType.ELO;

    /**
     * @author Mekyah Stephenson, Linus Yang
     * @return The list of sorted users, with the format: All Players, All Games, Elo, Descending Order.
     */
    public String returnDefaultLeaderboard() {

        createNormalLeaderboard(); // Display Players = All Players (Default)

        sortLeaderboardByElo(null); // GameType = All Games (Default) and Sorting Method = Elo (Default)

        setDescendingTrue(); // Ascending or Descending = Descending (Default)

        return toString(); // returns the complete string.
    }

    public void setGameTypeChess() {
        gameType = MatchManager.GameType.CHESS;
    }

    public void setGameTypeConnect4() {
        gameType = MatchManager.GameType.CONNECT4;
    }

    public void setGameTypeTicTacToe() {
        gameType = MatchManager.GameType.TIC_TAC_TOE;
    }

    public void setGameTypeDefault() {
        gameType = null;
    }

    public void setAscendingTrue() {
        descending = false;
    }

    public void setDescendingTrue() {
        descending = true;
    }

    public ArrayList<User> getLeaderboardUsers() {
        if (descending) {
            return leaderboard;
        }
        else {
            return (ArrayList<User>) leaderboard.reversed();
        }
    }

    /**
     * Creates the leaderboard for users that have played at least one match
     * @author Mekyah Stephenson, Linus Yang
     */
    public void createNormalLeaderboard() {
        ArrayList<User> users = Database.readAllUsersFromDB();
        leaderboard.clear();

        //TODO delete and UNCOMMENT AFTER
        leaderboard.addAll(users);
//        for (User u : users) {
//            if (!u.getGameHistory().isEmpty()) {
//                leaderboard.add(u);
//            }
//        }
    }
    /**
     * Creates the leaderboard for the user and their friends.
     * @author Mekyah Stephenson, Linus Yang
     */
    public void createFriendsLeaderboard() {
        leaderboard.clear(); // empties the current leaderboard

        User self = Client.getUser(); // self refers to the user
        ArrayList<User> users = Database.readAllUsersFromDB(); // all users in the database are in this array list

        ArrayList<String> friendsList = self.getFriendsList();
        for (String friend : friendsList) {
            assert users != null;
            for (User user : users) {
                if (user.getUsername().equals(friend)) {
                    //TODO INCLUDE AS CONDITION:  && !user.getGameHistory().isEmpty()
                    leaderboard.add(user);
                }
            }
        }
        leaderboard.add(self);
    }

    /**
     * Sorts the leaderboard by Elo
     * @param GameType The type of game that we are developing the leaderboard for.
     * @author Linus Yang, Mekyah Stephenson
     */

    public void sortLeaderboardByElo (MatchManager.GameType GameType) {
        sortType = SortType.ELO;
        if (GameType == null) {
            leaderboard.sort((o1, o2) -> {
                int o1TotalElo = getTotalElo(o1);

                int o2TotalElo = getTotalElo(o2);

                return Integer.compare(o2TotalElo, o1TotalElo);
                }
            );
        }
        else {
            leaderboard.sort((o1, o2) -> {
                        int o1Elo = o1.getElo(GameType);
                        int o2Elo = o2.getElo(GameType);
                        return Integer.compare(o2Elo, o1Elo);
                    }
            );
        }
    }

    /**
     * Sorts the leaderboard by Number of Wins in a given game.
     * @param GameType The type of game that will be looked at.
     * @author Linus Yang, Mekyah Stephenson
     */
    public void sortLeaderboardByWins (MatchManager.GameType GameType) {
        sortType = SortType.WINS;
        if (GameType == null) {
            leaderboard.sort((o1, o2) -> {
                        int o1Wins = o1.getWinCount();

                        int o2Wins = o2.getWinCount();

                        return Integer.compare(o2Wins, o1Wins);
                    }
            );
        }
        else {
            leaderboard.sort((o1, o2) -> {
                        int o1Wins = (int) calculateGameHistory(o1, GameType, false);
                        int o2Wins = (int) calculateGameHistory(o2, GameType, false);

                        return Integer.compare(o2Wins, o1Wins);
                    }
            );
        }

    }

    /**
     * Sorts the leaderboard by Win Rate in a given game.
     * @param GameType The type of game that will be looked at.
     * @author Linus Yang, Mekyah Stephenson
     */
    public void sortLeaderboardByWinRate (MatchManager.GameType GameType) {
        sortType = SortType.WINRATE;
        if (GameType == null) {
            leaderboard.sort((o1, o2) -> {
                        float o1OverallWinRate = calculateWinRate(o1);

                        float o2OverallWinRate = calculateWinRate(o2);

                        return Float.compare(o2OverallWinRate, o1OverallWinRate);
                    }
            );
        }
        else {
            leaderboard.sort((o1, o2) -> {
                        float o1WinRate = calculateGameHistory(o1, GameType, true);
                        float o2WinRate = calculateGameHistory(o2, GameType, true);

                        return Float.compare(o2WinRate, o1WinRate);
                    }
            );
        }

    }

    /**
     * @author Linus Yang, Mekyah Stephenson
     * @return The modified leaderboard
     */
    public String toString() {
        StringBuilder leaderboardString = new StringBuilder();
        if (descending) {
            // means that we need to assemble the string in the order from [n - 1] to [0] inclusive
            for (int i = leaderboard.size() - 1; i >= 0; i--) {
                leaderboardString.append(i + " ");
                User user = leaderboard.get(i);
                leaderboardString.append(user.getUsername() + " "); // NOT FINISHED
                if (gameType == null) {
                    switch (sortType) {
                        case ELO:
                            leaderboardString.append(getTotalElo(user) + "\n");
                            break;
                        case WINS:
                            leaderboardString.append(user.getWinCount() + "\n");
                            break;
                        case WINRATE:
                            int wins = user.getWinCount();
                            int losses = user.getLossCount();
                            leaderboardString.append(Float.parseFloat(
                                    String.format("%.2f",(float) ( wins / (wins + losses) ) * 100) + "\n")
                            );
                    }
                }
            }
            return leaderboardString.toString();

        } else {
            // means that we simply assemble the string in the order from [0] to [n - 1] inclusive
            for (int i = 0; i <= leaderboard.size() - 1; i++) {
                leaderboardString.append(i + " ");
                User user = leaderboard.get(i);
                leaderboardString.append(user.getUsername() + " "); // NOT FINISHED
                if (gameType == null) {
                    switch (sortType) {
                        case ELO:
                            leaderboardString.append(user.getElo(gameType) + "\n");
                            break;
                        case WINS:
                            leaderboardString.append((int) calculateGameHistory(user, gameType, false) + "\n");
                            break;
                        case WINRATE:
                            float winRate = calculateGameHistory(user, gameType, true);
                            leaderboardString.append(Float.parseFloat(winRate + "\n")
                            );
                    }
                }
            }
            return leaderboardString.toString();

        }
    }

    /**
     * Returns a float of either the win rate or number of wins for a specific game. Cast as int when returning number of wins.
     * @param user the user to get the win rate of
     * @param GameType the win rate of the specific game
     * @param getWinRate true to get the win rate, false to get number of wins
     * @return float of win rate at two decimal places or number of wins
     * @author Linus Yang, Mekyah Stephenson
     */
    public float calculateGameHistory(User user, MatchManager.GameType GameType, boolean getWinRate) {
        ArrayList<GameData> userGames = user.getGameHistory();

        int wins = 0;
        int losses = 0;


        for (GameData game : userGames) {
            if (GameType.getPrefix().equals(game.getGameID().substring(0, 3))) {
                if (game.getGameResult() == GameData.GameResult.WIN) {
                    wins++;
                }
                else if (game.getGameResult() == GameData.GameResult.DEFEAT && getWinRate) {
                    losses++;
                }
            }
        }

        if (getWinRate) {
            if (wins == 0 && losses == 0) {
                return 0.00f;
            }
            return Float.parseFloat(String.format("%.2f",(float) ( wins / (wins + losses) ) * 100));
        }

        return wins;
    }

    /**
     * Sums the total elo for all games.
     * @param user the user to get the total elo for
     * @return summed int of the three different game types.
     * @author Linus Yang, Mekyah Stephenson
     */
    public int getTotalElo(User user) {
        return user.getElo(MatchManager.GameType.CHESS) +
                user.getElo(MatchManager.GameType.CONNECT4) +
                user.getElo(MatchManager.GameType.TIC_TAC_TOE);
    }

    /**
     * Calculates total win rate of all games for the user
     * @param user the user to calculate win rate on
     * @return float rounded to two decimal places.
     * @author Linus Yang, Mekyah Stephenson
     */
    public float calculateWinRate(User user) {
        int wins = user.getWinCount();
        int losses = user.getLossCount();
        if (wins == 0 && losses == 0) {
            return 0.00f;
        }
        float winRate = (float) wins / (wins + losses);
        winRate = Float.parseFloat(String.format("%.2f", winRate));
        return winRate;
    }

}
