package project.data.leaderboard;

import org.junit.jupiter.api.BeforeEach;
import project.data.authentication.User;
import org.junit.jupiter.api.Test;
import project.data.matchmaking.MatchManager;

import java.sql.Array;
import java.util.ArrayList;

public class LeaderboardManagerTest {
    private LeaderboardManager testLeaderboardManager;
    private User player1;
    private User player2;

    ArrayList<User> players = new ArrayList<>();

    /**
     * Copied from MatchTest.java
     */
    @BeforeEach
    void setUp() {
        // Mock User creation (since User class is not fully implemented)
        player1 = new User("player1", "player1@example.com", "pass1", "id1") {
            @Override
            public int getElo(MatchManager.GameType gameType) { return 1727; }
            @Override
            public String getUsername() { return "player1"; }
        };

        player2 = new User("player2", "player2@example.com", "pass2", "id2") {
            @Override
            public int getElo(MatchManager.GameType gameType) { return 1505; }
            @Override
            public String getUsername() { return "player2"; }
        };

        players = new ArrayList<>();
        players.add(player1);
        players.add(player2);
    }

    /**
     * @author Mekyah Stephenson,
     * Attempts to set up the leaderboard.
     */
    @Test
    void setupLeaderboardTest() {
//        testLeaderboardManager.setupLeaderboard(players, player1);
    }

    /**
     * @author Mekyah Stephenson,
     * Attempts to set up the leaderboard assuming the user wants to compare rankings between their friends.
     */
    @Test
    void setupLeaderboardFriendsTest() {
//        testLeaderboardManager.setupLeaderboard(players, player1);
    }

    /**
     * @author Mekyah Stephenson,
     * Attempts to sort the leaderboard in ascending order.
     */
    @Test
    void sortAscendingOrderTest() {
        // to do
    }

    /**
     * @author Mekyah Stephenson,
     * Attempts to sort the leaderboard in descending order.
     */
    @Test
    void sortDescendingOrderTest() {
        // to do
    }

    /**
     * @author Mekyah Stephenson,
     * Attempts to return the sorted leaderboard.
     */
    @Test
    void returnLeaderboardTest() {
        // to do
    }

}
