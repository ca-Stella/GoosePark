package project.data.leaderboard;
import project.data.authentication.User;

import java.util.ArrayList;
import java.util.Comparator;

public class LeaderboardManager {
    ArrayList<User> eloList;
    // We have two options: either reload this single list by calling setup every display
    // Or we can call it once when the user accesses the leaderboard menu and have three different elo list loaded

    public LeaderboardManager(ArrayList<User> users) {
        eloList = new ArrayList<>(users);
        // Option 1: get arraylist of users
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
            for (User user : friendsList) {
                eloList.add(user);
            }
        }
        else {
            eloList = new ArrayList<>(users);
        }


        // for each user:
            // we call LDB_UserT.getCHE_elo() -> put each into the arraylist "eloList"
        // now, each user's position in the list of users is linked up to their elo in the eloList

        // Debatably, we don't even need this for loop if we are getting a list of users anyways
        // As long as they call set up leaderboard once, it will retain the entire time I think

    }
        // eloList is now an arrayList of HashMaps (Dictionaries)
        // depending on the game we want, we collect all elo of that game
        // to figure out: how exactly are we sorting.

            // if we are using comparator, there is no need for bubble sort, and we can start changing that.

            // otherwise, bubble sort would require putting all elo of (GAME) into a separate array list
            // then, we use bubble sort and use double pointers to swap elos and players.

    public void sortAscendingOrder (String GameType) {
        ArrayList<User> users = new ArrayList<>(eloList);
        users.sort((o1, o2) -> {
            return Integer.valueOf(o1.getElo()).compareTo(Integer.valueOf(o2.getElo()));
            }
        );

        // The comparator doe sthe following: it will take the two users, and gets the Integer object (should allow
        // for greater integers)
        // It will compare to the other one. (From below, multiplying it by -1 should allow for reversal)
        // Plase note, add .get(GameType) after the .getElo() in actual implementation

        //ArrayList<Integer> returnList = new ArrayList<>();
        for (int i = 0; i < returnList.size(); i++) {
            for (int j = 0; j < returnList.size(); j++){
                // if the elo in i + 1 is greater than the elo at i
                // swap the elos in the eloList, and swap the users in the ArrayList "users"
            }
        }
    }

    public void sortDescenditngOrder (String GameType) {
        ArrayList<User> users = new ArrayList<>(eloList);
        users.sort((o1, o2) -> {
            return -1 * Integer.valueOf(o1.getElo()).compareTo(Integer.valueOf(o2.getElo()));
            }
        );
        //ArrayList<Integer> eloList = new ArrayList<>();
        for (int i = 0; i < eloList.size(); i++) {
            for (int j = 0; j < eloList.size(); j++) {
                // if the elo in i + 1 is less than the elo at i
                // swap the elos in the eloList, and swap the users in the ArrayList "users"
            }
        }
    }

    public void displayLeaderboard(ArrayList<User> users) {
        ArrayList<Integer> eloList = new ArrayList<>();
        for (int i = 0; i < users.size(); i++) {
            System.out.println(users.get(i) + " " + eloList.get(i) + '\n');
            // may need to figure out how to print if this is not the format we want.
        }
    }
}
