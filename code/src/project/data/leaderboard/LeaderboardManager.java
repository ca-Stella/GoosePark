package project.data.leaderboard;
import project.data.authentication.User;

import java.util.ArrayList;

/**
 * LeaderboardManager
 *
 * This class is used to manage the setup, sort, and display of users in the form of a leaderboard
 *
 * @author Linus Yang,
 */
public class LeaderboardManager {
    ArrayList<User> leaderboard;
    // We have two options: either reload this single list by calling setup every display
    // Or we can call it once when the user accesses the leaderboard menu and have three different elo list loaded

    public LeaderboardManager(ArrayList<User> users) {
        leaderboard = new ArrayList<>(users);
        // Option 1: get arraylist of users - This is the option we are going with!
        // Option 2: use getfromDB(User user)
    }

    /**
     * The certain leaderboard will be chosen upon using the dropdown menu choosing the specific "Game"
     */

    public void setupLeaderboard(ArrayList<User> users, User self, String attributes) {
        //eloList = new ArrayList<User>(users);


        if (attributes.equals("FRIENDS")) {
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

        // We may not even need this 'for' loop if we are getting a list of users anyway
        // As long as they call set up leaderboard once, it will retain the entire time I think

    }
        // eloList is now an arrayList of HashMaps (Dictionaries)
        // depending on the game we want, we collect all elo of that game
        // to figure out: how exactly are we sorting.

            // if we are using comparator, there is no need for bubble sort, and we can start changing that.

            // otherwise, bubble sort would require putting all elo of (GAME) into a separate array list
            // then, we use bubble sort and use double pointers to swap elos and players.

    /**
     * Sorts the leaderboard in ascending order.
     * @param GameType - The type of game that we are developing the leaderboard for.
     */

    public void sortAscendingOrder (String GameType) {
        ArrayList<User> users = new ArrayList<>(leaderboard);
        users.sort((o1, o2) -> {
                    return Integer.valueOf(o1.getElo()).compareTo(Integer.valueOf(o2.getElo()));
                    // WIP
                }
        );

        // The comparator does the following: it will take the two users, and gets the Integer object (should allow
        // for greater integers)
        // It will compare to the other one. (From below, multiplying it by -1 should allow for reversal.)
        // Please note, add .get(GameType) after the .getElo() in actual implementation.
    }

    /**
     * Sorts the leaderboard in descending order.
     * @param GameType - The type of game that we are developing the leaderboard for.
     */

    public void sortDescendingOrder (String GameType) {
        ArrayList<User> users = new ArrayList<>(leaderboard);
        users.sort((o1, o2) -> {
            return -1 * Integer.valueOf(o1.getElo()).compareTo(Integer.valueOf(o2.getElo()));
            // WIP
            }
        );
    }

    /**
     * Displays the leaderboard to the GUI.
     * NOTE: May have to overhaul this current setup depending on how/where we are storing our sorted eloList.
     * @param users - ArrayList of users that contain...
     */
    public void displayLeaderboard(ArrayList<User> users) {
        ArrayList<Integer> eloList = new ArrayList<>();
        for (int i = 0; i < users.size(); i++) {
            System.out.println(users.get(i) + " " + eloList.get(i) + '\n');
            // may need to figure out how to print if this is not the format we want.
        }
    }

    /**
     * Returns the modified leaderboard
     * @return leaderboardUsers
     */
    public ArrayList<User> returnLeaderboard() {
        return leaderboard;
    }
}
