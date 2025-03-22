package project.data.leaderboard;
import project.data.profile.User;

import java.util.ArrayList;

public class LeaderboardManager {
    public LeaderboardManager() {
        // Option 1: get arraylist of users
        // Option 2: use getfromDB(User user)
    }

    /**
     * These will be chosen upon dropdown menu choosing the specific "Game"
     */

    public void setupLeaderboardChess(ArrayList<User> users) {
        ArrayList<Integer> eloList = new ArrayList<>();
        // for each user:
            // we call user.getelo(Chess) -> put each into the arraylist "eloList"
        // now, each user's position in the list of users is linked up to their elo in the eloList

    }

    public void setupLeaderboardTTT(ArrayList<User> users) {
        ArrayList<Integer> eloList = new ArrayList<>();
        // for each user:
            // we call user.getelo(TTT) -> put each into the arraylist "eloList"
        // now, each user's position in the list of users is linked up to their elo in the eloList

    }

    public void setupLeaderboardC4(ArrayList<User> users) {
        ArrayList<Integer> eloList = new ArrayList<>();
        // for each user:
            // we call user.getelo(C4) -> put each into the arraylist "eloList"
        // now, each user's position in the list of users is linked up to their elo in the eloList

    }

    /**
     * whichever sort is chosen, we use the sort of that game to show it on the GUI (chosen by "Sort By")
     */

    public String sortAscendingOrderChess () {
        for (int i = 0; i < eloList.size(); i++) {
            for (int j = 0; j < eloList.size(); j++){
                // if the elo in i + 1 is greater than the elo at i
                // swap the elos in the eloList, and swap the users in the ArrayList "users"
            }
        }
        return null;
    }

    public String sortDescendingOrderChess (ArrayList<User> userArrayList) {
        for (int i = 0; i < eloList.size(); i++) {
            for (int j = 0; j < eloList.size(); j++){
                // if the elo in i + 1 is less than the elo at i
                // swap the elos in the eloList, and swap the users in the ArrayList "users"
            }
        }
        return null;
    }

    public String sortAscendingOrderC4 (ArrayList<User> userArrayList) {
        for (int i = 0; i < eloList.size(); i++) {
            for (int j = 0; j < eloList.size(); j++){
                // if the elo in i + 1 is greater than the elo at i
                // swap the elos in the eloList, and swap the users in the ArrayList "users"
            }
        }
        return null;
    }

    public String sortDescendingOrderC4 (ArrayList<User> userArrayList) {
        for (int i = 0; i < eloList.size(); i++) {
            for (int j = 0; j < eloList.size(); j++){
                // if the elo in i + 1 is less than the elo at i
                // swap the elos in the eloList, and swap the users in the ArrayList "users"
            }
        }
        return null;
    }

    public String sortAscendingOrderTTT (ArrayList<User> userArrayList) {
        for (int i = 0; i < eloList.size(); i++) {
            for (int j = 0; j < eloList.size(); j++){
                // if the elo in i + 1 is greater than the elo at i
                // swap the elos in the eloList and then swap the users in the ArrayList "users"
            }
        }
        return null;
    }

    public String sortDescendingOrderTTT (ArrayList<User> userArrayList) {
        for (int i = 0; i < eloList.size(); i++) {
            for (int j = 0; j < eloList.size(); j++){
                // if the elo in i + 1 is less than the elo at i
                // swap the elos in the eloList, and swap the users in the ArrayList "users"
            }
        }
        return null;
    }

    public ArrayList<User> displayLeaderboard(ArrayList<User> users) {
        for (int i = 0; i < users.size(); i++) {
            System.out.println(users.get(i) + " " + eloList[i]);
            // may still need to figure out how to print in a line.
        }
    }
}
