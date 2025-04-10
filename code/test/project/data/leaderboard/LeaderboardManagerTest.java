package project.data.leaderboard;

import org.apache.commons.logging.Log;
import org.junit.jupiter.api.*;
import project.data.authentication.*;
import org.junit.jupiter.api.Assertions.*;
import project.data.matchmaking.MatchManager;
import project.net.Client;
import project.net.Server;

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

    private static ArrayList<User> players = new ArrayList<>();

    /**
     * Copied from MatchTest.java
     */
    @BeforeAll
    static void setUp() {
        // Create test users
        p1 = Database.readUserFromDBWithEmail("player1@gmail.com");
        p2 = Database.readUserFromDBWithEmail("player2@gmail.com");
        p3 = Database.readUserFromDBWithEmail("player3@gmail.com");
        p4 = Database.readUserFromDBWithEmail("player4@gmail.com");

        //P1
        if (p1 == null) {
            p1 = RegisterUser.registerAccount("player01", "player1@gmail.com", "password!123");
        }

        if (p1.getElo(MatchManager.GameType.CHESS) != 800) {
            UserInformationManager.changeElo(p1, 800, MatchManager.GameType.CHESS);
        }
        if (p1.getElo(MatchManager.GameType.TIC_TAC_TOE) != 1000) {
            UserInformationManager.changeElo(p1, 1000, MatchManager.GameType.TIC_TAC_TOE);
        }
        if (p1.getElo(MatchManager.GameType.CONNECT4) != 1300) {
            UserInformationManager.changeElo(p1, 1300, MatchManager.GameType.CONNECT4);
        }

        //P2
        if (p2 == null) {
            p2 = RegisterUser.registerAccount("player02", "player2@gmail.com", "password!123");
        }

        if (p2.getElo(MatchManager.GameType.CHESS) != 1600) {
            UserInformationManager.changeElo(p2, 1600, MatchManager.GameType.CHESS);
        }
        if (p2.getElo(MatchManager.GameType.TIC_TAC_TOE) != 1100) {
            UserInformationManager.changeElo(p2, 1100, MatchManager.GameType.TIC_TAC_TOE);
        }
        if (p2.getElo(MatchManager.GameType.CONNECT4) != 1250) {
            UserInformationManager.changeElo(p2, 1250, MatchManager.GameType.CONNECT4);
        }

        //P3
        if (p3 == null) {
            p3 = RegisterUser.registerAccount("player03", "player3@gmail.com", "password!123");
        }

        if (p3.getElo(MatchManager.GameType.CHESS) != 0) {
            UserInformationManager.changeElo(p3, 0, MatchManager.GameType.CHESS);
        }
        if (p3.getElo(MatchManager.GameType.TIC_TAC_TOE) != 800) {
            UserInformationManager.changeElo(p3, 800, MatchManager.GameType.TIC_TAC_TOE);
        }
        if (p3.getElo(MatchManager.GameType.CONNECT4) != 800) {
            UserInformationManager.changeElo(p3, 800, MatchManager.GameType.CONNECT4);
        }

        //P4
        if (p4 == null) {
            p4 = RegisterUser.registerAccount("player04", "player4@gmail.com", "password!123");
            UserInformationManager.changeElo(p4, 1000, MatchManager.GameType.CHESS);
            UserInformationManager.changeElo(p4, 1000, MatchManager.GameType.TIC_TAC_TOE);
            UserInformationManager.changeElo(p4, 1000, MatchManager.GameType.CONNECT4);
        }
        if (p4.getElo(MatchManager.GameType.CHESS) != 1000) {
            UserInformationManager.changeElo(p4, 1000, MatchManager.GameType.CHESS);
        }
        if (p4.getElo(MatchManager.GameType.TIC_TAC_TOE) != 1000) {
            UserInformationManager.changeElo(p4, 1000, MatchManager.GameType.TIC_TAC_TOE);
        }
        if (p4.getElo(MatchManager.GameType.CONNECT4) != 1000) {
            UserInformationManager.changeElo(p4, 1000, MatchManager.GameType.CONNECT4);
        }

        // Log in players
        p1 = LogInUser.login("player1@gmail.com", "password!123");
        p2 = LogInUser.login("player2@gmail.com", "password!123");
        p3 = LogInUser.login("player3@gmail.com", "password!123");
        p4 = LogInUser.login("player4@gmail.com", "password!123");

        /*
        Data Set:
        p1: CHS: 1 Win, 1 Loss, CT4: 2 wins, 1 loss, TTT: 1 Win, 2 Loss
        p2: CHS: 2 Wins, CT4: 1 Win, TTT: 1 Win
        p3: CHS: 2 Loss, CT4: 2 Loss, TTT: 1 Win, 1 Loss
         */

        if (p1.getGameHistory().size() == 0) {
            //Chess
            GameData gameData = new GameData(GameData.GameResult.WIN, MatchManager.GameType.CHESS.getPrefix() + 1, 400, p3.getUserID());
            UserInformationManager.changeGameHistory(p1, gameData);

            gameData = new GameData(GameData.GameResult.DEFEAT, MatchManager.GameType.CHESS.getPrefix() + 3, -400, p2.getUserID());
            UserInformationManager.changeGameHistory(p1, gameData);

            //Connect4
            gameData = new GameData(GameData.GameResult.WIN, MatchManager.GameType.CONNECT4.getPrefix() + 1, 300, p3.getUserID());
            UserInformationManager.changeGameHistory(p1, gameData);

            gameData = new GameData(GameData.GameResult.DEFEAT, MatchManager.GameType.CONNECT4.getPrefix() + 2, -200, p2.getUserID());
            UserInformationManager.changeGameHistory(p1, gameData);

            gameData = new GameData(GameData.GameResult.WIN, MatchManager.GameType.CONNECT4.getPrefix() + 3, 200, p3.getUserID());
            UserInformationManager.changeGameHistory(p1, gameData);

            //TTT
            gameData = new GameData(GameData.GameResult.DEFEAT, MatchManager.GameType.TIC_TAC_TOE.getPrefix() + 1, -400, p3.getUserID());
            UserInformationManager.changeGameHistory(p1, gameData);

            gameData = new GameData(GameData.GameResult.DEFEAT, MatchManager.GameType.TIC_TAC_TOE.getPrefix() + 2, -200, p2.getUserID());
            UserInformationManager.changeGameHistory(p1, gameData);

            gameData = new GameData(GameData.GameResult.WIN, MatchManager.GameType.TIC_TAC_TOE.getPrefix() + 3, 200, p3.getUserID());
            UserInformationManager.changeGameHistory(p1, gameData);
        }

        if (p2.getGameHistory().size() == 0) {
            //Chess
            GameData gameData = new GameData(GameData.GameResult.WIN, MatchManager.GameType.CHESS.getPrefix() + 2, 400, p3.getUserID());
            UserInformationManager.changeGameHistory(p2, gameData);

            gameData = new GameData(GameData.GameResult.WIN, MatchManager.GameType.CHESS.getPrefix() + 3, 400, p1.getUserID());
            UserInformationManager.changeGameHistory(p2, gameData);

            //Connect4
            gameData = new GameData(GameData.GameResult.WIN, MatchManager.GameType.CONNECT4.getPrefix() + 2, 200, p1.getUserID());
            UserInformationManager.changeGameHistory(p2, gameData);

            //TTT
            gameData = new GameData(GameData.GameResult.WIN, MatchManager.GameType.TIC_TAC_TOE.getPrefix() + 2, 200, p1.getUserID());
            UserInformationManager.changeGameHistory(p2, gameData);
        }

        if (p3.getGameHistory().size() == 0) {
            // Chess
            GameData gameData = new GameData(GameData.GameResult.DEFEAT, MatchManager.GameType.CHESS.getPrefix() + 1, -400, p1.getUserID());
            UserInformationManager.changeGameHistory(p3, gameData);

            gameData = new GameData(GameData.GameResult.DEFEAT, MatchManager.GameType.CHESS.getPrefix() + 2, -400, p2.getUserID());
            UserInformationManager.changeGameHistory(p3, gameData);

            // Connect4
            gameData = new GameData(GameData.GameResult.DEFEAT, MatchManager.GameType.CONNECT4.getPrefix() + 1, -300, p3.getUserID());
            UserInformationManager.changeGameHistory(p3, gameData);

            gameData = new GameData(GameData.GameResult.DEFEAT, MatchManager.GameType.CONNECT4.getPrefix() + 3, -200, p1.getUserID());
            UserInformationManager.changeGameHistory(p3, gameData);

            // TicTacToe
            gameData = new GameData(GameData.GameResult.WIN, MatchManager.GameType.TIC_TAC_TOE.getPrefix() + 1, 400, p1.getUserID());
            UserInformationManager.changeGameHistory(p3, gameData);

            gameData = new GameData(GameData.GameResult.DEFEAT, MatchManager.GameType.TIC_TAC_TOE.getPrefix() + 3, -200, p1.getUserID());
            UserInformationManager.changeGameHistory(p3, gameData);
        }

        // Add Friend
        if (p1.getFriendsList().size() == 0) {
            FriendsListManager.sendFriendRequest(p1, p2);
            FriendsListManager.acceptFriendRequest(p1, p2);
        }

        // Create valid player list
        players = new ArrayList<>(Arrays.asList(p1, p2, p3, p4));

        // Overriding database
        testLeaderboardManager = new LeaderboardManager() {
            @Override
            public void getUsersFromDB() {
                initialUsers = new ArrayList<>(players); // Overriden to include limited set of users
            }

            @Override
            public void createNormalLeaderboard() {
                leaderboard.clear();
                for (User u : initialUsers) {
                    if (!u.getGameHistory().isEmpty()) {
                        leaderboard.add(u);
                    }
                }
            }

            @Override
            public void createFriendsLeaderboard() {
                leaderboard.clear(); // empties the current leaderboard

                User self = p1; // self refers to the user overriden to be p1

                ArrayList<String> friendsList = self.getFriendsList();
                for (String friend : friendsList) {
                    assert initialUsers != null;
                    for (User user : initialUsers) {
                        if (user.getUserID().equals(friend) && !user.getGameHistory().isEmpty()) {
                            leaderboard.add(user);
                        }
                    }
                }
                leaderboard.add(self);
            }
        };
        testLeaderboardManager.createNormalLeaderboard();
    }

    @BeforeEach
    void createLeaderboardBase() {
        testLeaderboardManager.createNormalLeaderboard();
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
     * @author Linus Yang
     * Attempts to verify the win rate of a particular player when they have no game history.
     */
    @Test
    public void calculateWinRate0Test() {
        float actual = testLeaderboardManager.calculateWinRate(p4);
        assertEquals(0, actual);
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
     * Attempts to verify the total amount of wins a player has in Chess.
     */
    @Test
    public void calculateGameHistoryWinsChessTest(){
        float actual = testLeaderboardManager.calculateGameHistory(p2, MatchManager.GameType.CHESS, false);
        assertEquals(2, actual);
    }

    /**
     * @author Linus Yang
     * Verify the total amount of wins in TicTacToe a player has
     */
    @Test
    public void calculateGameHistoryWinsTacToeTest() {
        float actual = testLeaderboardManager.calculateGameHistory(p1, MatchManager.GameType.TIC_TAC_TOE, false);
        assertEquals(1, actual);
    }

    @Test
    public void calculateGameHistoryWinsConnect4Test() {
        float actual = testLeaderboardManager.calculateGameHistory(p3, MatchManager.GameType.CONNECT4, false);
        assertEquals(0, actual);
    }

    // "Win Rate" Tests Below

    /**
     * @author Linus Yang
     * Verifies total game history calculations for Chess
     */
    @Test
    public void calculateGameHistoryWRChessTest1() {
        float actual = testLeaderboardManager.calculateGameHistory(p2, MatchManager.GameType.CHESS, true);
        assertEquals(100, actual);
    }

    /**
     * @author Linus Yang
     * Verifies total game history calculations for Chess
     */
    @Test
    public void calculateGameHistoryWRChessTest2() {
        float actual = testLeaderboardManager.calculateGameHistory(p1, MatchManager.GameType.CHESS, true);
        assertEquals(50, actual);
    }

    /**
     * @author Linus Yang
     */
    @Test
    public void noGameHistoryWinRateTest() {
        float actual = testLeaderboardManager.calculateGameHistory(p4, MatchManager.GameType.CHESS, true);
        assertEquals(0, actual);
    }

    // "Wins" tests below.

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
            System.out.println(users.get(i).getUserID());
            System.out.println(leaderboardReturned.get(i).getUserID());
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
            System.out.println(users.get(i).getUserID());
            System.out.println(leaderboardReturned.get(i).getUserID());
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
            System.out.println(users.get(i).getUserID());
            System.out.println(leaderboardReturned.get(i).getUserID());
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


    // "Win Rate" Tests Below.
    /**
     * @author Linus Yang
     * Attempts to sort the leaderboard in descending order of win rate for Chess.
     */
    @Test
    public void sortLeaderboardByWinRateDescendingChessTest() {
        ArrayList<User> users = new ArrayList<>();
        users.add(p2);
        users.add(p1);
        users.add(p3);
        testLeaderboardManager.sortLeaderboardByWinRate(MatchManager.GameType.CHESS);
        testLeaderboardManager.setDescendingTrue();
        ArrayList<User> leaderboardReturned = testLeaderboardManager.getLeaderboardUsers();
        assertEquals(users.size(), leaderboardReturned.size());
        for (int i = 0; i < users.size(); i++) {
            assertEquals(users.get(i), leaderboardReturned.get(i));
        }
    }

    /**
     * @author Linus Yang
     * Attempts to sort the leaderboard in descending order of win rate for Chess.
     */
    @Test
    public void sortLeaderboardByWinRateAscendingChessTest() {
        ArrayList<User> users = new ArrayList<>();
        users.add(p3);
        users.add(p1);
        users.add(p2);
        testLeaderboardManager.sortLeaderboardByWinRate(MatchManager.GameType.CHESS);
        testLeaderboardManager.setAscendingTrue();
        ArrayList<User> leaderboardReturned = testLeaderboardManager.getLeaderboardUsers();
        assertEquals(users.size(), leaderboardReturned.size());
        for (int i = 0; i < users.size(); i++) {
            assertEquals(users.get(i), leaderboardReturned.get(i));
        }
    }

    /**
     * @author Linus Yang
     * Attempts to sort the leaderboard in descending order of win rate for Connect 4.
     */
    @Test
    public void sortLeaderboardByWinRateDescendingConnect4Test() {
        ArrayList<User> users = new ArrayList<>();
        users.add(p2);
        users.add(p1);
        users.add(p3);
        testLeaderboardManager.sortLeaderboardByWinRate(MatchManager.GameType.CONNECT4);
        testLeaderboardManager.setDescendingTrue();
        ArrayList<User> leaderboardReturned = testLeaderboardManager.getLeaderboardUsers();
        assertEquals(users.size(), leaderboardReturned.size());
        for (int i = 0; i < users.size(); i++) {
            assertEquals(users.get(i), leaderboardReturned.get(i));
        }
    }

    /**
     * @author Linus Yang
     * Attempts to sort the leaderboard in ascending order of win rate for Connect 4.
     */
    @Test
    public void sortLeaderboardByWinRateAscendingConnect4Test() {
        ArrayList<User> users = new ArrayList<>();
        users.add(p3);
        users.add(p1);
        users.add(p2);
        testLeaderboardManager.sortLeaderboardByWinRate(MatchManager.GameType.CONNECT4);
        testLeaderboardManager.setAscendingTrue();
        ArrayList<User> leaderboardReturned = testLeaderboardManager.getLeaderboardUsers();
        assertEquals(users.size(), leaderboardReturned.size());
        for (int i = 0; i < users.size(); i++) {
            assertEquals(users.get(i), leaderboardReturned.get(i));
        }
    }

    /**
     * @author Linus Yang
     * Attempts to sort the leaderboard in descending order of win rate for Tic Tac Toe.
     */
    @Test
    public void sortLeaderboardByWinRateDescendingTicTacToeTest() {
        ArrayList<User> users = new ArrayList<>();
        users.add(p2);
        users.add(p3);
        users.add(p1);
        testLeaderboardManager.sortLeaderboardByWinRate(MatchManager.GameType.TIC_TAC_TOE);
        testLeaderboardManager.setDescendingTrue();
        ArrayList<User> leaderboardReturned = testLeaderboardManager.getLeaderboardUsers();
        assertEquals(users.size(), leaderboardReturned.size());
        for (int i = 0; i < users.size(); i++) {
            assertEquals(users.get(i), leaderboardReturned.get(i));
        }
    }

    /**
     * @author Linus Yang
     * Attempts to sort the leaderboard in ascending order of win rate for Tic Tac Toe.
     */
    @Test
    public void sortLeaderboardByWinRateAscendingTicTacToeTest() {
        ArrayList<User> users = new ArrayList<>();
        users.add(p1);
        users.add(p3);
        users.add(p2);
        testLeaderboardManager.sortLeaderboardByWinRate(MatchManager.GameType.TIC_TAC_TOE);
        testLeaderboardManager.setAscendingTrue();
        ArrayList<User> leaderboardReturned = testLeaderboardManager.getLeaderboardUsers();
        assertEquals(users.size(), leaderboardReturned.size());
        for (int i = 0; i < users.size(); i++) {
            assertEquals(users.get(i), leaderboardReturned.get(i));
        }
    }

    /**
     * @author Linus Yang
     * Attempts to sort the leaderboard in descending order of win rate for all.
     */
    @Test
    public void sortLeaderboardByWinRateDescendingAllTest() {
        ArrayList<User> users = new ArrayList<>();
        users.add(p2);
        users.add(p1);
        users.add(p3);
        testLeaderboardManager.sortLeaderboardByWinRate(null);
        testLeaderboardManager.setDescendingTrue();
        ArrayList<User> leaderboardReturned = testLeaderboardManager.getLeaderboardUsers();
        assertEquals(users.size(), leaderboardReturned.size());
        for (int i = 0; i < users.size(); i++) {
            assertEquals(users.get(i), leaderboardReturned.get(i));
        }
    }

    /**
     * @author Linus Yang
     * Attempts to sort the leaderboard in ascending order of win rate for all.
     */
    @Test
    public void sortLeaderboardByWinRateAscendingAllTest() {
        ArrayList<User> users = new ArrayList<>();
        users.add(p3);
        users.add(p1);
        users.add(p2);
        testLeaderboardManager.sortLeaderboardByWinRate(null);
        testLeaderboardManager.setAscendingTrue();
        ArrayList<User> leaderboardReturned = testLeaderboardManager.getLeaderboardUsers();
        assertEquals(users.size(), leaderboardReturned.size());
        for (int i = 0; i < users.size(); i++) {
            assertEquals(users.get(i), leaderboardReturned.get(i));
        }
    }


    // Friends Leaderboard Test
    /**
     * @author Linus Yang
     * Attempts to sort the leaderboard in descending order of win rate for all on the friends list.
     */
    @Test
    public void sortLeaderboardByWinRateDescendingAllFriendTest() {
        testLeaderboardManager.createFriendsLeaderboard();
        ArrayList<User> users = new ArrayList<>();
        users.add(p2);
        users.add(p1);
        testLeaderboardManager.sortLeaderboardByWinRate(null);
        testLeaderboardManager.setDescendingTrue();
        ArrayList<User> leaderboardReturned = testLeaderboardManager.getLeaderboardUsers();
        assertEquals(users.size(), leaderboardReturned.size());
        for (int i = 0; i < users.size(); i++) {
            assertEquals(users.get(i), leaderboardReturned.get(i));
        }
    }

    /**
     * @author Linus Yang
     * Attempts to sort the leaderboard in ascending order of wins for Connect 4.
     */
    @Test
    public void sortLeaderboardByWinsAscendingConnect4FriendTest(){
        testLeaderboardManager.createFriendsLeaderboard();
        ArrayList<User> users = new ArrayList<>();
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
}
