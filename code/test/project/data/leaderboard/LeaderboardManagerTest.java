package project.data.leaderboard;

import org.apache.commons.logging.Log;
import org.junit.jupiter.api.*;
import project.data.authentication.*;
import org.junit.jupiter.api.Assertions.*;
import project.data.matchmaking.MatchManager;
import project.net.Client;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test class for LeaderboardManagerTest.java
 *
 * @author Linus Yang, Mekyah Stephenson
 */
public class LeaderboardManagerTest {
    private static LeaderboardManager testLeaderboardManager;
    private static User p1 = null;
    private static User p2 = null;
    private static User p3 = null;
    private static User p4 = null;

    static ArrayList<User> players = new ArrayList<>();

    /**
     * Copied from MatchTest.java
     */
    @BeforeAll
    static void setUp() {
        // Create test users
        p1 = Database.readUserFromDBWithEmail("player1@example.com");
        p2 = Database.readUserFromDBWithEmail("player2@example.com");
        p3 = Database.readUserFromDBWithEmail("player3@example.com");
        p4 = Database.readUserFromDBWithEmail("player4@example.com");

        if (p1 == null || p2 == null || p3 == null || p4 == null) {
            p1 = RegisterUser.registerAccount("player1", "player1@example.com", "pass");
            p2 = RegisterUser.registerAccount("player2", "player2@example.com", "pass");
            p3 = RegisterUser.registerAccount("player3", "player3@example.com", "pass");
            p4 = RegisterUser.registerAccount("player4", "player4@example.com", "pass");
        }
        // Log in players
        LogInUser.login("player1@example.com", "pass");
        LogInUser.login("player2@example.com", "pass");
        LogInUser.login("player3@example.com", "pass");
        LogInUser.login("player4@example.com", "pass");

        // Set initial Elo ratings for test users
        UserInformationManager.changeElo(p1, 800, MatchManager.GameType.CHESS);
        UserInformationManager.changeElo(p2, 1600, MatchManager.GameType.CHESS);
        UserInformationManager.changeElo(p3, 0, MatchManager.GameType.CHESS);
        UserInformationManager.changeElo(p4, 1000, MatchManager.GameType.CHESS);

        UserInformationManager.changeElo(p1, 1000, MatchManager.GameType.TIC_TAC_TOE);
        UserInformationManager.changeElo(p2, 1100, MatchManager.GameType.TIC_TAC_TOE);
        UserInformationManager.changeElo(p3, 800, MatchManager.GameType.TIC_TAC_TOE);
        UserInformationManager.changeElo(p4, 1000, MatchManager.GameType.TIC_TAC_TOE);

        UserInformationManager.changeElo(p1, 1300, MatchManager.GameType.CONNECT4);
        UserInformationManager.changeElo(p2, 1250, MatchManager.GameType.CONNECT4);
        UserInformationManager.changeElo(p3, 800, MatchManager.GameType.CONNECT4);
        UserInformationManager.changeElo(p4, 1000, MatchManager.GameType.CONNECT4);

        // Create valid player list
        players = new ArrayList<>(Arrays.asList(p1, p2, p3, p4));

        // Chess
        GameData gameData = new GameData(GameData.GameResult.WIN, MatchManager.GameType.CHESS.getPrefix() + 1, 400, p3.getUserID());
        UserInformationManager.changeGameHistory(p1, gameData);

        gameData = new GameData(GameData.GameResult.DEFEAT, MatchManager.GameType.CHESS.getPrefix() + 1, 400, p1.getUserID());
        UserInformationManager.changeGameHistory(p3, gameData);

        gameData = new GameData(GameData.GameResult.WIN, MatchManager.GameType.CHESS.getPrefix() + 2, 400, p3.getUserID());
        UserInformationManager.changeGameHistory(p2, gameData);

        gameData = new GameData(GameData.GameResult.DEFEAT, MatchManager.GameType.CHESS.getPrefix() + 2, 400, p2.getUserID());
        UserInformationManager.changeGameHistory(p3, gameData);

        gameData = new GameData(GameData.GameResult.DEFEAT, MatchManager.GameType.CHESS.getPrefix() + 3, 400, p2.getUserID());
        UserInformationManager.changeGameHistory(p1, gameData);

        gameData = new GameData(GameData.GameResult.WIN, MatchManager.GameType.CHESS.getPrefix() + 3, 400, p1.getUserID());
        UserInformationManager.changeGameHistory(p2, gameData);

        // Connect4
        gameData = new GameData(GameData.GameResult.WIN, MatchManager.GameType.CONNECT4.getPrefix() + 1, 300, p3.getUserID());
        UserInformationManager.changeGameHistory(p1, gameData);

        gameData = new GameData(GameData.GameResult.DEFEAT, MatchManager.GameType.CONNECT4.getPrefix() + 1, 300, p3.getUserID());
        UserInformationManager.changeGameHistory(p3, gameData);

        gameData = new GameData(GameData.GameResult.DEFEAT, MatchManager.GameType.CONNECT4.getPrefix() + 2, 200, p2.getUserID());
        UserInformationManager.changeGameHistory(p1, gameData);

        gameData = new GameData(GameData.GameResult.WIN, MatchManager.GameType.CONNECT4.getPrefix() + 2, 200, p1.getUserID());
        UserInformationManager.changeGameHistory(p2, gameData);

        gameData = new GameData(GameData.GameResult.DEFEAT, MatchManager.GameType.CONNECT4.getPrefix() + 3, 200, p1.getUserID());
        UserInformationManager.changeGameHistory(p3, gameData);

        gameData = new GameData(GameData.GameResult.WIN, MatchManager.GameType.CONNECT4.getPrefix() + 3, 200, p3.getUserID());
        UserInformationManager.changeGameHistory(p1, gameData);

        // TicTacToe
        gameData = new GameData(GameData.GameResult.WIN, MatchManager.GameType.TIC_TAC_TOE.getPrefix() + 1, 400, p1.getUserID());
        UserInformationManager.changeGameHistory(p3, gameData);

        gameData = new GameData(GameData.GameResult.DEFEAT, MatchManager.GameType.TIC_TAC_TOE.getPrefix() + 1, 400, p3.getUserID());
        UserInformationManager.changeGameHistory(p1, gameData);

        gameData = new GameData(GameData.GameResult.DEFEAT, MatchManager.GameType.TIC_TAC_TOE.getPrefix() + 2, 200, p2.getUserID());
        UserInformationManager.changeGameHistory(p1, gameData);

        gameData = new GameData(GameData.GameResult.WIN, MatchManager.GameType.TIC_TAC_TOE.getPrefix() + 2, 200, p1.getUserID());
        UserInformationManager.changeGameHistory(p2, gameData);

        gameData = new GameData(GameData.GameResult.DEFEAT, MatchManager.GameType.TIC_TAC_TOE.getPrefix() + 3, 200, p1.getUserID());
        UserInformationManager.changeGameHistory(p3, gameData);

        gameData = new GameData(GameData.GameResult.WIN, MatchManager.GameType.TIC_TAC_TOE.getPrefix() + 3, 200, p3.getUserID());
        UserInformationManager.changeGameHistory(p1, gameData);

        // Add Friend
        FriendsListManager.sendFriendRequest(p1, p2);
        FriendsListManager.acceptFriendRequest(p1, p2);

        // Overriding database
        testLeaderboardManager = new LeaderboardManager() {
            @Override
            public void getUsersFromDB() {
                initialUsers = new ArrayList<>(players); // Overriden to include limited set of users
            }

            public void createFriendsLeaderboard() {
                leaderboard.clear(); // empties the current leaderboard

                User self = p1; // self refers to the user overriden to be p1

                ArrayList<String> friendsList = self.getFriendsList();
                for (String friend : friendsList) {
                    assert initialUsers != null;
                    for (User user : initialUsers) {
                        if (user.getUsername().equals(friend) && !user.getGameHistory().isEmpty()) {
                            leaderboard.add(user);
                        }
                    }
                }
                leaderboard.add(self);
            }
        };
    }

    @AfterAll
    static void logOutUsers() {
        p1.logOut();
        p2.logOut();
        p3.logOut();
        p4.logOut();
    }

    /**
     * @author Mekyah Stephenson
     * Attempts to verify the win rate of a particular player.
     */
    @Test
    public void calculateWinRateTest() {
        float actual = testLeaderboardManager.calculateWinRate(p1);
        assertEquals(50.00, actual);
    }

    /**
     * @author Mekyah Stephenson
     * Attempts to verify the total elo that a user has across all games.
     */
    @Test
    public void getTotalEloTest(){
        int actual = testLeaderboardManager.getTotalElo(p1);
        assertEquals(3100, actual);
    }

    /**
     * @author Mekyah Stephenson
     * Attempts to verify the total amount of wins a player has.
     */
    @Test
    public void calculateGameHistoryTest(){
        float actual = testLeaderboardManager.calculateGameHistory(p2, MatchManager.GameType.CHESS, false);
        assertEquals(4, actual);
    }

    // "Wins" Tests Below

    /**
     * @author Mekyah Stephenson, Linus Yang
     * Attempts to sort the leaderboard in descending order of wins for Chess.
     */
    @Test
    public void sortLeaderboardByWinsChessDescendingTest() {
        ArrayList<User> users = new ArrayList<>();
        users.add(p2);
        users.add(p1);
        users.add(p3);
        testLeaderboardManager.sortLeaderboardByWins(MatchManager.GameType.CHESS);
        testLeaderboardManager.setDescendingTrue();
        ArrayList<User> leaderboardReturned = testLeaderboardManager.getLeaderboardUsers();
        assertEquals(users.size(), leaderboardReturned.size());
        for (int i = 0; i < users.size(); i++) {
            assertEquals(users.get(i), leaderboardReturned.get(i));
        }
    }

    /**
     * @author Mekyah Stephenson, Linus Yang
     * Attempts to sort the leaderboard in ascending order of wins for Chess.
     */
    @Test
    public void sortLeaderboardByWinsChessAscendingTest() {
        ArrayList<User> users = new ArrayList<>();
        users.add(p3);
        users.add(p1);
        users.add(p2);
        testLeaderboardManager.sortLeaderboardByWins(MatchManager.GameType.CHESS);
        testLeaderboardManager.setAscendingTrue();
        ArrayList<User> leaderboardReturned = testLeaderboardManager.getLeaderboardUsers();
        assertEquals(users.size(), leaderboardReturned.size());
        for (int i = 0; i < users.size(); i++) {
            assertEquals(users.get(i), leaderboardReturned.get(i));
        }
    }

    /**
     * @author Mekyah Stephenson
     * Attempts to sort the leaderboard in descending order of wins for Connect 4.
     */
    @Test
    public void sortLeaderboardByWinsDescendingConnect4Test(){
        ArrayList<User> users = new ArrayList<>();
        users.add(p1);
        users.add(p2);
        users.add(p3);
        testLeaderboardManager.sortLeaderboardByWins(MatchManager.GameType.CONNECT4);
        testLeaderboardManager.setDescendingTrue();
        ArrayList<User> leaderboardReturned = testLeaderboardManager.getLeaderboardUsers();
        assertEquals(users.size(), leaderboardReturned.size());
        for (int i = 0; i < users.size(); i++) {
            assertEquals(users.get(i), leaderboardReturned.get(i));
        }
    }

    /**
     * @author Mekyah Stephenson
     * Attempts to sort the leaderboard in ascending order of wins for Connect 4.
     */
    @Test
    public void sortLeaderboardByWinsAscendingConnect4Test(){
        ArrayList<User> users = new ArrayList<>();
        users.add(p3);
        users.add(p2);
        users.add(p1);
        testLeaderboardManager.sortLeaderboardByWins(MatchManager.GameType.CONNECT4);
        testLeaderboardManager.setAscendingTrue();
        ArrayList<User> leaderboardReturned = testLeaderboardManager.getLeaderboardUsers();
        assertEquals(users.size(), leaderboardReturned.size());
        for (int i = 0; i < users.size(); i++) {
            assertEquals(users.get(i), leaderboardReturned.get(i));
        }
    }

    /**
     * @author Mekyah Stephenson
     * Attempts to sort the leaderboard in descending order of wins for Tic Tac Toe.
     */
    @Test
    public void sortLeaderboardByWinsDescendingTicTacToeTest(){
        ArrayList<User> users = new ArrayList<>();
        users.add(p1);
        users.add(p2);
        users.add(p3);
        testLeaderboardManager.sortLeaderboardByWins(MatchManager.GameType.TIC_TAC_TOE);
        testLeaderboardManager.setDescendingTrue();
        ArrayList<User> leaderboardReturned = testLeaderboardManager.getLeaderboardUsers();
        assertEquals(users.size(), leaderboardReturned.size());
        for (int i = 0; i < users.size(); i++) {
            assertEquals(users.get(i), leaderboardReturned.get(i));
        }
    }

    /**
     * @author Mekyah Stephenson
     * Attempts to sort the leaderboard in ascending order of wins for Tic Tac Toe.
     */
    @Test
    public void sortLeaderboardByWinsAscendingTicTacToeTest(){
        ArrayList<User> users = new ArrayList<>();
        users.add(p3);
        users.add(p2);
        users.add(p1);
        testLeaderboardManager.sortLeaderboardByWins(MatchManager.GameType.TIC_TAC_TOE);
        testLeaderboardManager.setAscendingTrue();
        ArrayList<User> leaderboardReturned = testLeaderboardManager.getLeaderboardUsers();
        assertEquals(users.size(), leaderboardReturned.size());
        for (int i = 0; i < users.size(); i++) {
            assertEquals(users.get(i), leaderboardReturned.get(i));
        }
    }

    /**
     * @author Mekyah Stephenson
     * Attempts to sort the leaderboard in descending order of wins across All Games.
     */
    @Test
    public void sortLeaderboardByWinsDescendingAllTest(){
        ArrayList<User> users = new ArrayList<>();
        users.add(p1);
        users.add(p2);
        users.add(p3);
        testLeaderboardManager.sortLeaderboardByWins(null);
        testLeaderboardManager.setDescendingTrue();
        ArrayList<User> leaderboardReturned = testLeaderboardManager.getLeaderboardUsers();
        assertEquals(users.size(), leaderboardReturned.size());
        for (int i = 0; i < users.size(); i++) {
            assertEquals(users.get(i), leaderboardReturned.get(i));
        }
    }

    /**
     * @author Mekyah Stephenson
     * Attempts to sort the leaderboard in ascending order of wins across All Games.
     */
    @Test
    public void sortLeaderboardByWinsAscendingAllTest(){
        ArrayList<User> users = new ArrayList<>();
        users.add(p3);
        users.add(p2);
        users.add(p1);
        testLeaderboardManager.sortLeaderboardByWins(null);
        testLeaderboardManager.setAscendingTrue();
        ArrayList<User> leaderboardReturned = testLeaderboardManager.getLeaderboardUsers();
        assertEquals(users.size(), leaderboardReturned.size());
        for (int i = 0; i < users.size(); i++) {
            assertEquals(users.get(i), leaderboardReturned.get(i));
        }
    }

    // "Elo" Tests Below.

    /**
     * @author Mekyah Stephenson
     * Attempts to sort the leaderboard in descending order of elo for Chess.
     */
    @Test
    public void sortLeaderboardByEloDescendingChessTest(){
        ArrayList<User> users = new ArrayList<>();
        users.add(p2);
        users.add(p1);
        users.add(p3);
        testLeaderboardManager.sortLeaderboardByElo(MatchManager.GameType.CHESS);
        testLeaderboardManager.setDescendingTrue();
        ArrayList<User> leaderboardReturned = testLeaderboardManager.getLeaderboardUsers();
        assertEquals(users.size(), leaderboardReturned.size());
        for (int i = 0; i < users.size(); i++) {
            assertEquals(users.get(i), leaderboardReturned.get(i));
        }
    }

    /**
     * @author Mekyah Stephenson
     * Attempts to sort the leaderboard in ascending order of elo for Chess.
     */
    @Test
    public void sortLeaderboardByEloAscendingChessTest(){
        ArrayList<User> users = new ArrayList<>();
        users.add(p3);
        users.add(p1);
        users.add(p2);
        testLeaderboardManager.sortLeaderboardByElo(MatchManager.GameType.CHESS);
        testLeaderboardManager.setAscendingTrue();
        ArrayList<User> leaderboardReturned = testLeaderboardManager.getLeaderboardUsers();
        assertEquals(users.size(), leaderboardReturned.size());
        for (int i = 0; i < users.size(); i++) {
            assertEquals(users.get(i), leaderboardReturned.get(i));
        }
    }

    /**
     * @author Mekyah Stephenson
     * Attempts to sort the leaderboard in descending order of elo for Connect 4.
     */
    @Test
    public void sortLeaderboardByEloDescendingConnect4Test(){
        ArrayList<User> users = new ArrayList<>();
        users.add(p1);
        users.add(p2);
        users.add(p3);
        testLeaderboardManager.sortLeaderboardByElo(MatchManager.GameType.CONNECT4);
        testLeaderboardManager.setDescendingTrue();
        ArrayList<User> leaderboardReturned = testLeaderboardManager.getLeaderboardUsers();
        assertEquals(users.size(), leaderboardReturned.size());
        for (int i = 0; i < users.size(); i++) {
            assertEquals(users.get(i), leaderboardReturned.get(i));
        }
    }

    /**
     * @author Mekyah Stephenson
     * Attempts to sort the leaderboard in ascending order of elo for Connect 4.
     */
    @Test
    public void sortLeaderboardByEloAscendingConnect4Test(){
        ArrayList<User> users = new ArrayList<>();
        users.add(p3);
        users.add(p2);
        users.add(p1);
        testLeaderboardManager.sortLeaderboardByElo(MatchManager.GameType.CONNECT4);
        testLeaderboardManager.setAscendingTrue();
        ArrayList<User> leaderboardReturned = testLeaderboardManager.getLeaderboardUsers();
        assertEquals(users.size(), leaderboardReturned.size());
        for (int i = 0; i < users.size(); i++) {
            assertEquals(users.get(i), leaderboardReturned.get(i));
        }
    }

    /**
     * @author Mekyah Stephenson
     * Attempts to sort the leaderboard in descending order of elo for Tic Tac Toe.
     */
    @Test
    public void sortLeaderboardByEloDescendingTicTacToeTest(){
        ArrayList<User> users = new ArrayList<>();
        users.add(p2);
        users.add(p1);
        users.add(p3);
        testLeaderboardManager.sortLeaderboardByElo(MatchManager.GameType.TIC_TAC_TOE);
        testLeaderboardManager.setDescendingTrue();
        ArrayList<User> leaderboardReturned = testLeaderboardManager.getLeaderboardUsers();
        assertEquals(users.size(), leaderboardReturned.size());
        for (int i = 0; i < users.size(); i++) {
            assertEquals(users.get(i), leaderboardReturned.get(i));
        }
    }

    /**
     * @author Mekyah Stephenson
     * Attempts to sort the leaderboard in ascending order of elo for Tic Tac Toe.
     */
    @Test
    public void sortLeaderboardByEloAscendingTicTacToeTest(){
        ArrayList<User> users = new ArrayList<>();
        users.add(p3);
        users.add(p1);
        users.add(p2);
        testLeaderboardManager.sortLeaderboardByElo(MatchManager.GameType.TIC_TAC_TOE);
        testLeaderboardManager.setAscendingTrue();
        ArrayList<User> leaderboardReturned = testLeaderboardManager.getLeaderboardUsers();
        assertEquals(users.size(), leaderboardReturned.size());
        for (int i = 0; i < users.size(); i++) {
            assertEquals(users.get(i), leaderboardReturned.get(i));
        }
    }

    /**
     * @author Mekyah Stephenson
     * Attempts to sort the leaderboard in descending order of elo across All Games.
     */
    @Test
    public void sortLeaderboardByEloDescendingAllTest(){
        ArrayList<User> users = new ArrayList<>();
        users.add(p2);
        users.add(p1);
        users.add(p3);
        testLeaderboardManager.sortLeaderboardByElo(null);
        testLeaderboardManager.setDescendingTrue();
        ArrayList<User> leaderboardReturned = testLeaderboardManager.getLeaderboardUsers();
        assertEquals(users.size(), leaderboardReturned.size());
        for (int i = 0; i < users.size(); i++) {
            assertEquals(users.get(i), leaderboardReturned.get(i));
        }
    }

    /**
     * @author Mekyah Stephenson
     * Attempts to sort the leaderboard in ascending order of elo across All Games.
     */
    @Test
    public void sortLeaderboardByEloAscendingAllTest(){
        ArrayList<User> users = new ArrayList<>();
        users.add(p3);
        users.add(p1);
        users.add(p2);
        testLeaderboardManager.sortLeaderboardByElo(null);
        testLeaderboardManager.setAscendingTrue();
        ArrayList<User> leaderboardReturned = testLeaderboardManager.getLeaderboardUsers();
        assertEquals(users.size(), leaderboardReturned.size());
        for (int i = 0; i < users.size(); i++) {
            assertEquals(users.get(i), leaderboardReturned.get(i));
        }
    }

}
