package project.data.matchmaking;

import org.junit.jupiter.api.*;
import project.data.authentication.*;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test class for Match.java
 * Tests all functionality and edge cases of the Match class
 *
 * @author Yahya Asmara
 */
public class MatchTest {

    // Test users
    private User testUser1;
    private User testUser2;
    private ArrayList<User> validPlayers;
    private String validGameID;
    private String testUser1ID;
    private String testUser2ID;


//    @BeforeEach
//    void setUp() {
//        // Create test users
//        testUser1 = RegisterUser.registerAccount("match_user_1", "match_user1@gmail.com", "123!password");
//        testUser2 = RegisterUser.registerAccount("match_user_2", "match_user2@gmail.com", "!p123assword");
//
//        testUser1 = LogInUser.login("match_user1@gmail.com","123!password");
//        testUser2 = LogInUser.login("match_user2@gmail.com","!p123assword");
//
//        // Set initial Elo ratings for test users
//        UserInformationManager.changeElo(testUser1, 1200, MatchManager.GameType.CHESS);
//        UserInformationManager.changeElo(testUser2, 1400, MatchManager.GameType.CHESS);
//        UserInformationManager.changeElo(testUser1, 1000, MatchManager.GameType.TIC_TAC_TOE);
//        UserInformationManager.changeElo(testUser2, 1100, MatchManager.GameType.TIC_TAC_TOE);
//        UserInformationManager.changeElo(testUser1, 1300, MatchManager.GameType.CONNECT4);
//        UserInformationManager.changeElo(testUser2, 1250, MatchManager.GameType.CONNECT4);
//
//        // Create valid player list
//        validPlayers = new ArrayList<>(Arrays.asList(testUser1, testUser2));
//
//        // Valid game ID
//        validGameID = "CHS123";
//    }

    @AfterEach
    void cleanDatabase() {
        testUser1ID = testUser1.getUserID();
        testUser2ID = testUser2.getUserID();

        testUser1.logOut();
        testUser2.logOut();

        // Database.deleteUserFromDB(testUser1ID);
        // Database.deleteUserFromDB(testUser2ID);
    }

    @Test
    void testTest() {
        User user = Database.readUserFromDBWithEmail("testuser1@gmail.com");
        Database.deleteUserFromDB(user.getUserID());
    }

    @Nested
    @DisplayName("Constructor Tests")
    class ConstructorTests {

        @Test
        @DisplayName("Constructor creates a valid match with two players")
        void constructorCreatesValidMatch() throws Match.GameIDExistsException {
            Match match = new Match(validGameID, validPlayers);

            assertNotNull(match);
            assertEquals(validGameID, match.getGameID());
            assertEquals(2, match.getPlayers().size());
            assertEquals(Match.State.NOT_STARTED, match.getState());
            assertTrue(match.getStartingPlayerIndex() == 0 || match.getStartingPlayerIndex() == 1);
            assertTrue(match.isValid());
        }

        @Test
        @DisplayName("Constructor with specific starting player index")
        void constructorWithSpecificStartingPlayer() throws Match.GameIDExistsException {
            Match match = new Match(validGameID, validPlayers, 1);

            assertEquals(1, match.getStartingPlayerIndex());
            assertEquals(testUser2, match.getStartingPlayer());
        }

        @Test
        @DisplayName("Constructor throws NullPointerException when gameID is null")
        void constructorThrowsExceptionWhenGameIDIsNull() {
            Exception exception = assertThrows(NullPointerException.class, () -> {
                new Match(null, validPlayers);
            });

            assertTrue(exception.getMessage().contains("Game ID cannot be null"));
        }

        @Test
        @DisplayName("Constructor throws NullPointerException when players list is null")
        void constructorThrowsExceptionWhenPlayersIsNull() {
            Exception exception = assertThrows(NullPointerException.class, () -> {
                new Match(validGameID, null);
            });

            assertTrue(exception.getMessage().contains("Players list cannot be null"));
        }

        @Test
        @DisplayName("Constructor throws IllegalArgumentException when player count is not 2")
        void constructorThrowsExceptionWhenPlayerCountIsInvalid() {
            ArrayList<User> singlePlayer = new ArrayList<>();
            singlePlayer.add(testUser1);

            Exception exception = assertThrows(IllegalArgumentException.class, () -> {
                new Match(validGameID, singlePlayer);
            });

            assertTrue(exception.getMessage().contains("Match must have exactly 2 players"));

            ArrayList<User> threePlayers = new ArrayList<>(validPlayers);
            // threePlayers.add(new User("user3", "User Three", "password"));

            exception = assertThrows(IllegalArgumentException.class, () -> {
                new Match(validGameID, threePlayers);
            });

            assertTrue(exception.getMessage().contains("Match must have exactly 2 players"));
        }

        @Test
        @DisplayName("Constructor throws IllegalArgumentException when starting player index is invalid")
        void constructorThrowsExceptionWhenStartingPlayerIndexIsInvalid() {
            Exception exception = assertThrows(IllegalArgumentException.class, () -> {
                new Match(validGameID, validPlayers, -1);
            });

            assertTrue(exception.getMessage().contains("Starting player index must be either 0 or 1"));

            exception = assertThrows(IllegalArgumentException.class, () -> {
                new Match(validGameID, validPlayers, 2);
            });

            assertTrue(exception.getMessage().contains("Starting player index must be either 0 or 1"));
        }

    }

}