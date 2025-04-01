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
    String sortMethod = "elo";
    String gameType = "all";

    ArrayList<User> leaderboard;

    // We have two options: either reload this single list by calling setup every display
    // Or we can call it once when the user accesses the leaderboard menu and have three different elo list loaded

    public LeaderboardManager(ArrayList<User> users) {
        leaderboard = new ArrayList<>(users);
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

    public String getGameType() {
        return gameType;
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

    public String getSortMethod() {
        return sortMethod;
    }

    public void setSortMethodElo() {
        this.sortMethod = "elo";
    }

    public void setSortMethodWins() {
        this.sortMethod = "wins";
    }

    public void setSortMethodWR() {
        this.sortMethod = "WR";
    }

    public void setFriendsFalse(boolean friends) {
        friends = false;
    }

    public void setFriendsTrue(boolean friends) {
        friends = true;
    }

    public void setupLeaderboard(ArrayList<User> users, User self, boolean friends) {
        //eloList = new ArrayList<User>(users);

        if (friends) {
            // GET THE FRIENDS OF THE CURRENT USER
            // Something like self.getFriendsList(); which returns a list of Users
            // We would then go through this and use the for loop for this list instead
            ArrayList<User> friendsList = self.getFriendsList();
            for (User user : friendsList) {
                leaderboard.add(user);
            }
        }
        else {
            leaderboard = new ArrayList<>(users);
        }


    }

    /**
     * Sorts the leaderboard in ascending order.
     * @param GameType - The type of game that we are developing the leaderboard for.
     * @author - Linus Yang, Mekyah Stephenson
     */

    public void sortAscendingOrder (String GameType) {
        ArrayList<User> users = new ArrayList<>(leaderboard);
        users.sort((o1, o2) -> {
                    return Integer.valueOf(o1.getElo()).compareTo(Integer.valueOf(o2.getElo()));
                    // WIP
                }
        );

        // Please note, add .get(GameType) after the .getElo() in actual implementation.
    }

    /**
     * Sorts the leaderboard in descending order.
     * @param GameType - The type of game that we are developing the leaderboard for.
     * @author Linus Yang, Mekyah Stephenson
     */

    public void sortDescendingOrder (String GameType) {
        ArrayList<User> users = new ArrayList<>(leaderboard);
        users.sort((o1, o2) -> {
            return -1 * Integer.valueOf(o1.getElo()).compareTo(Integer.valueOf(o2.getElo()));
            }
        );
    }
    // note that we will combine the sort into

    /**
     * Returns the modified leaderboard.
     * @return leaderboardUsers
     * @author Linus Yang
     */
    public String returnLeaderboard() {
        StringBuilder leaderboardString = new StringBuilder();
        // to do
        return leaderboardString.toString();
    }
}
