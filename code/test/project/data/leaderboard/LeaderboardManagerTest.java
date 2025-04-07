package project.data.leaderboard;

import org.junit.jupiter.api.BeforeEach;
import project.data.authentication.*;
import org.junit.jupiter.api.Test;
import project.data.matchmaking.MatchManager;

import java.sql.Array;
import java.util.ArrayList;
import java.util.Arrays;

public class LeaderboardManagerTest {
    private LeaderboardManager testLeaderboardManager;
    private User user1;
    private User user2;
    private User user3;

    ArrayList<User> players = new ArrayList<>();

    /**
     * Copied from MatchTest.java
     */
    @BeforeEach
    void setUp() {
        // Create test users
        user1 = RegisterUser.registerAccount("user1", "user1@gmail.com", "pass1");
        user2 = RegisterUser.registerAccount("user2", "user2@gmail.com", "pass2");
        user3 = RegisterUser.registerAccount("user3", "user3@gmail.com", "pass3");

        LogInUser.login("user1@gmail.com","pass1");
        LogInUser.login("user2@gmail.com","pass2");
        LogInUser.login("user3@gmail.com", "pass3");

        // Set initial Elo ratings for test users
        UserInformationManager.changeElo(user1, 800, MatchManager.GameType.CHESS);
        UserInformationManager.changeElo(user2, 1600, MatchManager.GameType.CHESS);
        UserInformationManager.changeElo(user3, 0, MatchManager.GameType.CHESS);
        UserInformationManager.changeElo(user1, 1000, MatchManager.GameType.TIC_TAC_TOE);
        UserInformationManager.changeElo(user2, 1100, MatchManager.GameType.TIC_TAC_TOE);
        UserInformationManager.changeElo(user3, 800, MatchManager.GameType.TIC_TAC_TOE);
        UserInformationManager.changeElo(user1, 1300, MatchManager.GameType.CONNECT4);
        UserInformationManager.changeElo(user2, 1250, MatchManager.GameType.CONNECT4);
        UserInformationManager.changeElo(user3, 800, MatchManager.GameType.CONNECT4);

        // Create valid player list
        players = new ArrayList<>(Arrays.asList(user1, user2, user3));

        // Chess Elo and game history
        GameData gameData = new GameData(GameData.GameResult.WIN, MatchManager.GameType.CHESS.getPrefix() + 1, 400, user3.getUserID());
        UserInformationManager.changeGameHistory(user1, gameData);

        gameData = new GameData(GameData.GameResult.WIN, MatchManager.GameType.CHESS.getPrefix() + 2, 400, user3.getUserID());
        UserInformationManager.changeGameHistory(user2, gameData);

        gameData = new GameData(GameData.GameResult.DEFEAT, MatchManager.GameType.CHESS.getPrefix() + 1, 400, user1.getUserID());
        UserInformationManager.changeGameHistory(user3, gameData);

        gameData = new GameData(GameData.GameResult.DEFEAT, MatchManager.GameType.CHESS.getPrefix() + 2, 400, user2.getUserID());
        UserInformationManager.changeGameHistory(user3, gameData);

        gameData = new GameData(GameData.GameResult.DEFEAT, MatchManager.GameType.CHESS.getPrefix() + 3, 400, user2.getUserID());
        UserInformationManager.changeGameHistory(user1, gameData);

        gameData = new GameData(GameData.GameResult.WIN, MatchManager.GameType.CHESS.getPrefix() + 3, 400, user1.getUserID());
        UserInformationManager.changeGameHistory(user2, gameData);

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
