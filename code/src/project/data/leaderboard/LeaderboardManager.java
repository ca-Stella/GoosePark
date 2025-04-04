package project.data.leaderboard;
import project.data.authentication.GameData;
import project.data.authentication.User;
import project.data.matchmaking.MatchManager;

import java.util.ArrayList;

/**
 * LeaderboardManager
 *
 * This class is used to manage the setup, sort, and display of users in the form of a leaderboard
 *
 * @author Linus Yang, Mekyah Stephenson
 */

public class LeaderboardManager {

    private enum SortType {
        ELO, WINRATE, WINS
    }

    boolean friends = false; // if true, only friends will be sorted. if false, all users will be sorted.

    MatchManager.GameType gameType = null; // can be either all games, or individual games: chess, ttt, cn4

    boolean descending = true; // if true, users with the highest (sortMethod) will be at the top of the leaderboard.

    ArrayList<User> leaderboard;

    SortType sortType = SortType.ELO;

    public LeaderboardManager(ArrayList<User> users) {
        leaderboard = new ArrayList<>(users);
    }

    public String returnDefaultLeaderboard() { // all players, all games, elo, descending order.
        sortType = SortType.ELO;

        setFriendsFalse(); // for all players

        setupLeaderboard(); // !! need the total list of users passed to us for the argument, and the user~

        sortLeaderboardByElo(null); // Calculate the player's combined elo across all games.

        setDescendingTrue(); // sort the arraylist by descending order (most elo = top), and

        returnLeaderboard(); // return the resulting string that is printed.

        return null;
    }

    // Put this towards the bottom as it is a helper method
    private float calculateWinRate(User user) {
        int wins = user.getWinCount();
        int losses = user.getLossCount();
        float winRate = (float) wins / (wins + losses);
        winRate = Float.parseFloat(String.format("%.2f", winRate));
        return winRate;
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

    public void setFriendsFalse() {
        friends = false;
    }

    public void setFriendsTrue() {
        friends = true;
    }

    public void setDescendingTrue() {
        descending = true;
    }

    public void setDescendingFalse() {
        descending = false;
    }

    /**
     *
     * @param users The group of users that will be displayed, either the user's friends or all users.
     * @param self The user setting up the leaderboard.
     */
    public void setupLeaderboard(ArrayList<User> users, User self) {
        if (friends) {
            // GET THE FRIENDS OF THE CURRENT USER
            // Something like self.getFriendsList(); which returns a list of Users
            // We would then go through this and use the for loop for this list instead
            leaderboard.clear();
            ArrayList<String> friendsList = self.getFriendsList();
            for (String friend : friendsList) {
                for (User user : users) {
                    if (user.getUsername().equals(friend)) {
                        leaderboard.add(user);
                    }
                }
            }
            leaderboard.add(self);
        }
        else {
            leaderboard = new ArrayList<>(users); // !! fix, need to get all users into the array list.
        }


    }

    /**
     * Sorts the leaderboard by Elo
     * @param GameType The type of game that we are developing the leaderboard for.
     * @author Linus Yang, Mekyah Stephenson
     */
    // Rename this leaderboard into setting up a leaderboard in ascending order
    public void sortLeaderboardByElo (MatchManager.GameType GameType) {
        sortType = SortType.ELO;
        ArrayList<User> users = new ArrayList<>(leaderboard);
        if (GameType == null) {
            users.sort((o1, o2) -> {
                int o1TotalElo = getTotalElo(o1);

                int o2TotalElo = getTotalElo(o2);

                return Integer.compare(o1TotalElo, o2TotalElo);
                }
            );
        }
        else {
            users.sort((o1, o2) -> {
                        int o1Elo = o1.getElo(GameType);
                        int o2Elo = o2.getElo(GameType);
                        return Integer.compare(o1Elo, o2Elo);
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
        ArrayList<User> users = new ArrayList<>(leaderboard);
        if (GameType == null) {
            users.sort((o1, o2) -> {
                        int o1Wins = o1.getWinCount();

                        int o2Wins = o2.getWinCount();

                        return Integer.compare(o1Wins, o2Wins);
                    }
            );
        }
        else { // need to figure out how to get the amount of wins for a specific game type.
            users.sort((o1, o2) -> {
                        int o1Wins = (int) calculateData(o1, GameType, false);
                        int o2Wins = (int) calculateData(o2, GameType, false);

                        return Integer.compare(o1Wins, o2Wins);
                    }
            );
        }
    }

    /**
     * Sorts the leaderboard by Win Rate in a given game.
     * @param GameType The type of game that will be looked at.
     * @author - Linus Yang, Mekyah Stephenson
     */
    public void sortLeaderboardByWinRate (MatchManager.GameType GameType) {
        sortType = SortType.WINRATE;
        ArrayList<User> users = new ArrayList<>(leaderboard);
        if (GameType == null) {
            users.sort((o1, o2) -> {
                        float o1OverallWinRate = calculateWinRate(o1);

                        float o2OverallWinRate = calculateWinRate(o2);

                        return Float.compare(o1OverallWinRate, o2OverallWinRate);
                    }
            );
        }
        else {
            users.sort((o1, o2) -> {
                        float o1WinRate = calculateData(o1, GameType, true);
                        float o2WinRate = calculateData(o2, GameType, true);

                        return Float.compare(o1WinRate, o2WinRate);
                    }
            );
        }
    }

    /**
     * Returns the modified leaderboard.
     * @return leaderboardUsers
     * @author Linus Yang, Mekyah Stephenson
     */
    public String returnLeaderboard() {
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
            for (int i = 0; i <= leaderboard.size(); i++) {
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
            // means that we simply assemble the string in the order from [0] to [n - 1] inclusive

        }
    }

    private float calculateData(User user, MatchManager.GameType GameType, boolean getWinRate) {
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
            return Float.parseFloat(String.format("%.2f",(float) ( wins / (wins + losses) ) * 100));
        }

        return wins;
    }

    private static int getTotalElo(User user) {
        int totalElo = user.getElo(MatchManager.GameType.CHESS) +
                user.getElo(MatchManager.GameType.CONNECT4) +
                user.getElo(MatchManager.GameType.TIC_TAC_TOE);
        return totalElo;
    }
    // TO DO: Override toString() and format the printing according to how the GUI will output it.
}
