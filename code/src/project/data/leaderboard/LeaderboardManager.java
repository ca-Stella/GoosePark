package project.data.leaderboard;
import project.data.authentication.User;

import java.util.ArrayList;

public class LeaderboardManager {
    ArrayList<Integer> eloList;
    // We have two options: either reload this single list by calling setup every display
    // Or we can call it once when the user accesses the leaderboard menu and have three different elo list loaded

    public LeaderboardManager() {

        // Option 1: get arraylist of users
        // Option 2: use getfromDB(User user)
    }

    /**
     * The certain leaderboard will be chosen upon using the dropdown menu choosing the specific "Game"
     */

    public void setupLeaderboard(ArrayList<User> users) {
        eloList = new ArrayList<>();

        for (User user : users) {
            eloList.add(user.getElo());
        }
        // for each user:
            // we call LDB_UserT.getCHE_elo() -> put each into the arraylist "eloList"
        // now, each user's position in the list of users is linked up to their elo in the eloList

    }
        // eloList is now an arrayList of HashMaps (Dictionaries)
        // depending on the game we want, we collect all elo of that game
        // to figure out: how exactly are we sorting.

            // if we are using comparator, there is no need for bubble sort, and we can start changing that.

            // otherwise, bubble sort would require putting all elo of (GAME) into a separate array list
            // then, we use bubble sort and use double pointers to swap elos and players.

    public void sortAscendingOrderChess (ArrayList<User> userArrayList) {
        ArrayList<User> users = new ArrayList<>(userArrayList);
        users.sort((o1, o2) -> o1.getElo() - o2.getElo());
        //ArrayList<Integer> returnList = new ArrayList<>();
        for (int i = 0; i < returnList.size(); i++) {
            for (int j = 0; j < returnList.size(); j++){
                // if the elo in i + 1 is greater than the elo at i
                // swap the elos in the eloList, and swap the users in the ArrayList "users"
            }
        }
    }

    public void sortDescenditngOrderChess (ArrayList<User> userArrayList) {
        ArrayList<User> users = new ArrayList<>(userArrayList);
        users.sort((o1, o2) -> o2.getElo() - o1.getElo());
        //ArrayList<Integer> eloList = new ArrayList<>();
        for (int i = 0; i < eloList.size(); i++) {
            for (int j = 0; j < eloList.size(); j++) {
                // if the elo in i + 1 is less than the elo at i
                // swap the elos in the eloList, and swap the users in the ArrayList "users"
            }
        }
    }

    public void sortAscendingOrderC4 (ArrayList<User> userArrayList) {
        ArrayList<Integer> eloList = new ArrayList<>();
        for (int i = 0; i < eloList.size(); i++) {
            for (int j = 0; j < eloList.size(); j++){
                // if the elo in i + 1 is greater than the elo at i
                // swap the elos in the eloList, and swap the users in the ArrayList "users"
            }
        }
    }

    public void sortDescendingOrderC4 (ArrayList<User> userArrayList) {
        ArrayList<Integer> eloList = new ArrayList<>();
        for (int i = 0; i < eloList.size(); i++) {
            for (int j = 0; j < eloList.size(); j++){
                // if the elo in i + 1 is less than the elo at i
                // swap the elos in the eloList, and swap the users in the ArrayList "users"
            }
        }
    }

    public void sortAscendingOrderTTT (ArrayList<User> userArrayList) {
        ArrayList<Integer> eloList = new ArrayList<>();
        for (int i = 0; i < eloList.size(); i++) {
            for (int j = 0; j < eloList.size(); j++){
                // if the elo in i + 1 is greater than the elo at i
                // swap the elos in the eloList and then swap the users in the ArrayList "users"
            }
        }
    }

    public void sortDescendingOrderTTT (ArrayList<User> userArrayList) {
        ArrayList<Integer> eloList = new ArrayList<>();
        for (int i = 0; i < eloList.size(); i++) {
            for (int j = 0; j < eloList.size(); j++){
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
