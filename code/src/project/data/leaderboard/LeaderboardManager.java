package project.data.leaderboard;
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

    boolean friends = false; // if true, only friends will be sorted. if false, all users will be sorted.

    String sortMethod = "elo"; // can be either elo, win rate, or # of wins.

    MatchManager.GameType gameType = null; // can be either all games, or individual games: chess, ttt, cn4

    boolean descending = true; // if true, users with the highest (sortMethod) will be at the top of the leaderboard.

    ArrayList<User> leaderboard;

    public LeaderboardManager(ArrayList<User> users) {
        leaderboard = new ArrayList<User>(users);
    }

    public String returnDefaultLeaderboard() {
        // for each player, do the following: Calculate the player's combined elo
        // 1: Get elo of Chess, add it to some variable with the value 0 (var = var + chess elo)
        // 2: Get elo of Tic-Tac-Toe, add it to that variable (var = var + ttt elo = chess elo + ttt elo)
        // 3: Get elo of Connect4, add it to that variable (var = var + cn4 elo = chess elo + ttt elo + cn4 elo)
        // 4: Store var into an array list.

        // then, sort the arraylist (either double pointer or comparator) by descending order (most elo = top)

        // return the resulting string that is printed.

        return null;
    }

    public float calculateWinRate(User user) {
        int wins = user.getWinCount();
        int losses = user.getLossCount();
        float winRate = (float) wins / (wins + losses);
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

    public void setSortMethodElo() {
        this.sortMethod = "elo";
    }

    public void setSortMethodWins() {
        this.sortMethod = "wins";
    }

    public void setSortMethodWinRate() {
        this.sortMethod = "WR";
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
     * @param users
     * @param self
     */
    public void initializeLeaderboard(ArrayList<User> users, User self) {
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
        }
        else {
            leaderboard = new ArrayList<User>(users); // !! fix, need to get all users into the array list.
        }


    }

    // This is useless now because sortLeaderboard can get a GameType
    public void setupLeaderboard() {
        switch (gameType) {
            case CHESS:
                // get
            case TIC_TAC_TOE:
                //
            case CONNECT4:
                //
            default:
        }
    }
    /**
     * Sorts the leaderboard in ascending order.
     * @param GameType - The type of game that we are developing the leaderboard for.
     * @author - Linus Yang, Mekyah Stephenson
     */
    // Rename this leaderboard into setting up a leaderboard in ascending order
    public void sortLeaderboard (MatchManager.GameType GameType) {
        ArrayList<User> users = new ArrayList<>(leaderboard);
        if (GameType == null) {
            users.sort((o1, o2) -> {
                    int o1TotalElo = o1.getElo(MatchManager.GameType.CHESS) +
                                o1.getElo(MatchManager.GameType.CONNECT4) +
                                o1.getElo(MatchManager.GameType.TIC_TAC_TOE);

                    int o2TotalElo = o2.getElo(MatchManager.GameType.CHESS) +
                            o2.getElo(MatchManager.GameType.CONNECT4) +
                            o2.getElo(MatchManager.GameType.TIC_TAC_TOE);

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

        // Please note, add .get(GameType) after the .getElo() in actual implementation.
        // !! fix, logic above needs to work.
    }

    /**
     * Returns the modified leaderboard.
     * @return leaderboardUsers
     * @author Linus Yang
     */
    public String returnLeaderboard() {
        StringBuilder leaderboardString = new StringBuilder();
        if (descending) {
            // means that we need to assemble the string in the order from [n - 1] to [0] inclusive
            for (int i = leaderboard.size() - 1; i >= 0; i--) {
                User user = leaderboard.get(i);
                leaderboardString.append(user.getUsername()); // NOT FINISHED
            }
            return leaderboardString.toString();

        } else {
            // means that we simply assemble the string in the order from [0] to [n - 1] inclusive

            return leaderboardString.toString();

        }
    }
}
