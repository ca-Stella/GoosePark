package project.data.leaderboard;
import project.data.authentication.User;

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

    String gameType = "all"; // can be either all games, or individual games: chess, ttt, cn4

    boolean descending = true; // if true, users with the highest (sortMethod) will be at the top of the leaderboard.

    ArrayList<String> leaderboard;

    public LeaderboardManager(ArrayList<User> users) {
        leaderboard = new ArrayList<String>(users);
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
        this.gameType = "Chess";
    }

    public void setGameTypeConnect4() {
        this.gameType = "Connect4";
    }

    public void setGameTypeTicTacToe() {
        this.gameType = "TicTacToe";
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
            ArrayList<String> friendsList = self.getFriendsList();
            for (String user : friendsList) {
                leaderboard.add(user);
            }
        }
        else {
            leaderboard = new ArrayList<String>(users); // !! fix, need to get all users into the array list.
        }


    }

    public void setupLeaderboard() {
        switch (gameType) {
            case "Chess":
                // get
            case "TicTacToe":
                //
            case "Connect4":
                //
        }
    }
    /**
     * Sorts the leaderboard in ascending order.
     * @param GameType - The type of game that we are developing the leaderboard for.
     * @author - Linus Yang, Mekyah Stephenson
     */

    public void sortLeaderboard (String GameType) {
        ArrayList<User> users = new ArrayList<>(leaderboard);
        users.sort((o1, o2) -> {
                    return Integer.valueOf(o1.getElo()).compareTo(Integer.valueOf(o2.getElo()));

                }
        );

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

            return leaderboardString.toString();

        } else {
            // means that we simply assemble the string in the order from [0] to [n - 1] inclusive

            return leaderboardString.toString();

        }
    }
}
