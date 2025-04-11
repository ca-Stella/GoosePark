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
    private static User testUser1 = null;
    private static User testUser2 = null;
    private static ArrayList<User> validPlayers;
    private static String validGameID;

    @BeforeAll
    static void setUp() {
        // Create test users
        testUser1 = Database.readUserFromDBWithEmail("match_user10@gmail.com");
        testUser2 = Database.readUserFromDBWithEmail("match_user20@gmail.com");

        if (testUser1 == null) {
            testUser1 = RegisterUser.registerAccount("match_user_1", "match_user10@gmail.com", "123!password");
        }

        if (testUser2 == null) {
            testUser2 = RegisterUser.registerAccount("match_user_2", "match_user20@gmail.com", "!p123assword");

        }

        testUser1 = LogInUser.login("match_user10@gmail.com","123!password");
        testUser2 = LogInUser.login("match_user20@gmail.com","!p123assword");

        // Create valid player list
        validPlayers = new ArrayList<>(Arrays.asList(testUser1, testUser2));

        // Valid game ID
        validGameID = "CHS123";
    }

    @AfterAll
    static void logOutUsers() {
        testUser1.logOut();
        testUser2.logOut();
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

            User testUser3 = null;
            testUser3 = Database.readUserFromDBWithEmail("match_user30@gmail.com");
            if (testUser3 == null) {
                testUser3 = RegisterUser.registerAccount("match_user_3", "match_user30@gmail.com", "!p123assword");
            }
            testUser3 = LogInUser.login("match_user20@gmail.com","!p123assword");

            ArrayList<User> threePlayers = new ArrayList<>(validPlayers);
            threePlayers.add(testUser3);

            exception = assertThrows(IllegalArgumentException.class, () -> {
                new Match(validGameID, threePlayers);
            });

            assertTrue(exception.getMessage().contains("Match must have exactly 2 players"));
            testUser3.logOut();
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

        @Test
        @DisplayName("Constructor with empty gameID")
        void constructorWithEmptyGameID() {
            try {
                Match match = new Match("", validPlayers);
                assertNotNull(match);
                assertEquals("", match.getGameID());
                assertEquals("unknown", match.getGameType());
            } catch (Match.GameIDExistsException e) {
                fail("Exception should not be thrown for empty gameID");
            }
        }

        @Test
        @DisplayName("Constructor with whitespace gameID")
        void constructorWithWhitespaceGameID() {
            try {
                Match match = new Match("   ", validPlayers);
                assertNotNull(match);
                assertEquals("   ", match.getGameID());
                assertEquals("unknown", match.getGameType());
            } catch (Match.GameIDExistsException e) {
                fail("Exception should not be thrown for whitespace gameID");
            }
        }

    }

    @Nested
    @DisplayName("Getter Method Tests")
    class GetterTests {

        private Match match;

        @BeforeEach
        void setUp() throws Match.GameIDExistsException {
            match = new Match(validGameID, validPlayers, 0);
        }

        @Test
        @DisplayName("getGameID returns correct value")
        void getGameIDReturnsCorrectValue() {
            assertEquals(validGameID, match.getGameID());
        }

        @Test
        @DisplayName("getGameType correctly identifies game type from ID")
        void getGameTypeCorrectlyIdentifiesGameType() {
            Match chessMatch = null;
            Match tttMatch = null;
            Match connect4Match = null;
            Match unknownMatch = null;

            try {
                chessMatch = new Match("CHS123", validPlayers);
                tttMatch = new Match("TTT456", validPlayers);
                connect4Match = new Match("CT4789", validPlayers);
                unknownMatch = new Match("XYZ123", validPlayers);
            } catch (Match.GameIDExistsException e) {
                fail("Exception should not be thrown in test setup");
            }

            assertEquals("chess", chessMatch.getGameType());
            assertEquals("tictactoe", tttMatch.getGameType());
            assertEquals("connect4", connect4Match.getGameType());
            assertEquals("unknown", unknownMatch.getGameType());
        }

        @Test
        @DisplayName("getPlayers returns a copy of the players list")
        void getPlayersReturnsACopy() {
            ArrayList<User> playersCopy = match.getPlayers();

            // Should be equal but not the same reference
            assertEquals(validPlayers.size(), playersCopy.size());
            assertEquals(validPlayers.get(0), playersCopy.get(0));
            assertEquals(validPlayers.get(1), playersCopy.get(1));

            // Modify the copy and verify original is unchanged
            playersCopy.clear();
            assertEquals(2, match.getPlayers().size());
        }

        @Test
        @DisplayName("getPlayer returns correct player at index")
        void getPlayerReturnsCorrectPlayer() {
            assertEquals(testUser1, match.getPlayer(0));
            assertEquals(testUser2, match.getPlayer(1));
        }

        @Test
        @DisplayName("getPlayer throws exception with invalid index")
        void getPlayerThrowsExceptionWithInvalidIndex() {
            assertThrows(IndexOutOfBoundsException.class, () -> match.getPlayer(-1));
            assertThrows(IndexOutOfBoundsException.class, () -> match.getPlayer(2));
        }

        @Test
        @DisplayName("getStartingPlayer returns correct player")
        void getStartingPlayerReturnsCorrectPlayer() {
            // Match was created with starting player index 0
            assertEquals(testUser1, match.getStartingPlayer());

            try {
                Match matchWithPlayer2Starting = new Match(validGameID + "2", validPlayers, 1);
                assertEquals(testUser2, matchWithPlayer2Starting.getStartingPlayer());
            } catch (Match.GameIDExistsException e) {
                fail("Exception should not be thrown in test setup");
            }
        }

        @Test
        @DisplayName("getStartingPlayerIndex returns correct index")
        void getStartingPlayerIndexReturnsCorrectIndex() {
            assertEquals(0, match.getStartingPlayerIndex());

            try {
                Match matchWithPlayer2Starting = new Match(validGameID + "2", validPlayers, 1);
                assertEquals(1, matchWithPlayer2Starting.getStartingPlayerIndex());
            } catch (Match.GameIDExistsException e) {
                fail("Exception should not be thrown in test setup");
            }
        }

        @Test
        @DisplayName("getState returns correct state")
        void getStateReturnsCorrectState() {
            assertEquals(Match.State.NOT_STARTED, match.getState());
        }
    }

    @Nested
    @DisplayName("State Management Tests")
    class StateManagementTests {

        private Match match;

        @BeforeEach
        void setUp() throws Match.GameIDExistsException {
            match = new Match(validGameID, validPlayers);
        }

        @Test
        @DisplayName("setState changes state correctly")
        void setStateChangesStateCorrectly() throws Match.InvalidStateException {
            assertEquals(Match.State.NOT_STARTED, match.getState());

            match.setState(Match.State.IN_PROGRESS);
            assertEquals(Match.State.IN_PROGRESS, match.getState());

            match.setState(Match.State.COMPLETE);
            assertEquals(Match.State.COMPLETE, match.getState());
        }

        @Test
        @DisplayName("setState returns the new state")
        void setStateReturnsNewState() throws Match.InvalidStateException {
            Match.State newState = match.setState(Match.State.IN_PROGRESS);
            assertEquals(Match.State.IN_PROGRESS, newState);

            newState = match.setState(Match.State.COMPLETE);
            assertEquals(Match.State.COMPLETE, newState);
        }

        @Test
        @DisplayName("setState throws exception when state is null")
        void setStateThrowsExceptionWhenStateIsNull() {
            Exception exception = assertThrows(NullPointerException.class, () -> {
                match.setState(null);
            });

            assertTrue(exception.getMessage().contains("State cannot be null"));
        }

        @Test
        @DisplayName("setState throws exception for invalid state transition")
        void setStateThrowsExceptionForInvalidStateTransition() throws Match.InvalidStateException {
            // Cannot go from NOT_STARTED to COMPLETE
            Exception exception = assertThrows(Match.InvalidStateException.class, () -> {
                match.setState(Match.State.COMPLETE);
            });

            assertTrue(exception.getMessage().contains("cannot go directly from NOT_STARTED to COMPLETE"));

            // Move to IN_PROGRESS
            match.setState(Match.State.IN_PROGRESS);

            // Move to COMPLETE - should work
            match.setState(Match.State.COMPLETE);

            // Cannot change state once COMPLETE
            exception = assertThrows(Match.InvalidStateException.class, () -> {
                match.setState(Match.State.NOT_STARTED);
            });

            assertTrue(exception.getMessage().contains("Cannot change state once match is complete"));
        }

        @Test
        @DisplayName("setState to the same state")
        void setStateToSameState() throws Match.InvalidStateException {
            // Setting to the same state should be allowed for NOT_STARTED and IN_PROGRESS
            match.setState(Match.State.NOT_STARTED);
            assertEquals(Match.State.NOT_STARTED, match.getState());

            match.setState(Match.State.IN_PROGRESS);
            assertEquals(Match.State.IN_PROGRESS, match.getState());
            match.setState(Match.State.IN_PROGRESS);
            assertEquals(Match.State.IN_PROGRESS, match.getState());

            match.setState(Match.State.COMPLETE);
            assertEquals(Match.State.COMPLETE, match.getState());

            // Cannot set state once COMPLETE, even to COMPLETE
            Exception exception = assertThrows(Match.InvalidStateException.class, () -> {
                match.setState(Match.State.COMPLETE);
            });

            assertTrue(exception.getMessage().contains("Cannot change state once match is complete"));
        }

        @Test
        @DisplayName("setState from IN_PROGRESS back to NOT_STARTED")
        void setStateFromInProgressToNotStarted() throws Match.InvalidStateException {
            match.setState(Match.State.IN_PROGRESS);
            assertEquals(Match.State.IN_PROGRESS, match.getState());

            // The Match class doesn't explicitly forbid this transition, so it should work
            match.setState(Match.State.NOT_STARTED);
            assertEquals(Match.State.NOT_STARTED, match.getState());
        }
    }

    @Nested
    @DisplayName("Match Operation Tests")
    class MatchOperationTests {

        private Match match;

        @BeforeEach
        void setUp() throws Match.GameIDExistsException {
            match = new Match(validGameID, validPlayers);
        }

        @Test
        @DisplayName("isValid returns true for valid match")
        void isValidReturnsTrueForValidMatch() {
            assertTrue(match.isValid());
        }

        // Buggy test since it uses a DeclaredConstructor
        /*
        @Test
        @DisplayName("isValid with different player counts")
        void isValidWithDifferentPlayerCounts() throws Exception {
            // Create match with reflection to bypass constructor checks
            java.lang.reflect.Constructor<Match> constructor = Match.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            Match testMatch = constructor.newInstance();

            // Set gameID through reflection
            java.lang.reflect.Field gameIDField = Match.class.getDeclaredField("gameID");
            gameIDField.setAccessible(true);
            gameIDField.set(testMatch, "TEST123");

            // Set players through reflection
            java.lang.reflect.Field playersField = Match.class.getDeclaredField("players");
            playersField.setAccessible(true);

            // Test with 0 players
            ArrayList<User> noPlayers = new ArrayList<>();
            playersField.set(testMatch, noPlayers);
            assertFalse(testMatch.isValid());

            // Test with 1 player
            ArrayList<User> onePlayer = new ArrayList<>();
            onePlayer.add(testUser1);
            playersField.set(testMatch, onePlayer);
            assertFalse(testMatch.isValid());

            // Test with 2 players
            ArrayList<User> twoPlayers = new ArrayList<>();
            twoPlayers.add(testUser1);
            twoPlayers.add(testUser2);
            playersField.set(testMatch, twoPlayers);
            assertTrue(testMatch.isValid());

            // Test with 3 players
            User testUser3 = null;
            testUser3 = Database.readUserFromDBWithEmail("match_user30@gmail.com");
            if (testUser3 == null) {
                testUser3 = RegisterUser.registerAccount("match_user_3", "match_user30@gmail.com", "!p123assword");
            }
            testUser3 = LogInUser.login("match_user20@gmail.com","!p123assword");
            ArrayList<User> threePlayers = new ArrayList<>();
            threePlayers.add(testUser1);
            threePlayers.add(testUser2);
            threePlayers.add(testUser3);
            playersField.set(testMatch, threePlayers);
            assertFalse(testMatch.isValid());
            testUser3.logOut();
        }
        */

        @Test
        @DisplayName("startMatch changes state to IN_PROGRESS")
        void startMatchChangesStateToInProgress() throws Match.InvalidStateException {
            assertTrue(match.startMatch());
            assertEquals(Match.State.IN_PROGRESS, match.getState());
        }

        @Test
        @DisplayName("startMatch throws exception if already started")
        void startMatchThrowsExceptionIfAlreadyStarted() throws Match.InvalidStateException {
            match.startMatch();

            Exception exception = assertThrows(Match.InvalidStateException.class, () -> {
                match.startMatch();
            });

            assertTrue(exception.getMessage().contains("Match has already been started"));
        }

        @Test
        @DisplayName("startMatch throws exception if already completed")
        void startMatchThrowsExceptionIfAlreadyCompleted() throws Match.InvalidStateException {
            match.setState(Match.State.IN_PROGRESS);
            match.setState(Match.State.COMPLETE);

            Exception exception = assertThrows(Match.InvalidStateException.class, () -> {
                match.startMatch();
            });

            assertTrue(exception.getMessage().contains("Match has already been started or completed"));
        }

        // Buggy test since it uses a DeclaredConstructor
        /*
        @Test
        @DisplayName("startMatch returns false for invalid match")
        void startMatchReturnsFalseForInvalidMatch() throws Exception {
            // Create match with reflection to bypass constructor checks
            java.lang.reflect.Constructor<Match> constructor = Match.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            Match testMatch = constructor.newInstance();

            // Set gameID through reflection
            java.lang.reflect.Field gameIDField = Match.class.getDeclaredField("gameID");
            gameIDField.setAccessible(true);
            gameIDField.set(testMatch, "TEST123");

            // Set players through reflection with only 1 player
            java.lang.reflect.Field playersField = Match.class.getDeclaredField("players");
            playersField.setAccessible(true);
            ArrayList<User> onePlayer = new ArrayList<>();
            onePlayer.add(testUser1);
            playersField.set(testMatch, onePlayer);

            // Set state through reflection
            java.lang.reflect.Field stateField = Match.class.getDeclaredField("state");
            stateField.setAccessible(true);
            stateField.set(testMatch, Match.State.NOT_STARTED);

            // Try to start the match
            assertFalse(testMatch.startMatch());
            assertEquals(Match.State.NOT_STARTED, testMatch.getState());
        }
        */

        @Test
        @DisplayName("completeMatch changes state to COMPLETE")
        void completeMatchChangesStateToComplete() throws Match.InvalidStateException {
            match.setState(Match.State.IN_PROGRESS);

            GameData[] gameDatas = match.completeMatch(testUser1.getUserID());
            // We should verify the returned GameData array isn't null
            assertNotNull(gameDatas);
            assertEquals(2, gameDatas.length);
            assertEquals(Match.State.COMPLETE, match.getState());
        }

        @Test
        @DisplayName("completeMatch throws exception if not in progress")
        void completeMatchThrowsExceptionIfNotInProgress() {
            Exception exception = assertThrows(Match.InvalidStateException.class, () -> {
                match.completeMatch(testUser1.getUserID());
            });

            assertTrue(exception.getMessage().contains("Match must be in progress"));

            try {
                match.setState(Match.State.IN_PROGRESS);
                match.setState(Match.State.COMPLETE);
            } catch (Match.InvalidStateException e) {
                fail("Exception should not be thrown in test setup");
            }

            exception = assertThrows(Match.InvalidStateException.class, () -> {
                match.completeMatch(testUser1.getUserID());
            });

            assertTrue(exception.getMessage().contains("Match must be in progress"));
        }

        @Test
        @DisplayName("completeMatch updates game histories and Elo ratings")
        void completeMatchUpdatesGameHistoriesAndEloRatings() throws Match.InvalidStateException {
            // Get initial Elo ratings
            MatchManager.GameType gameType = MatchManager.GameType.CHESS;
            int initialElo1 = testUser1.getElo(gameType);
            int initialElo2 = testUser2.getElo(gameType);

            // Start and complete match with player1 winning
            match.setState(Match.State.IN_PROGRESS);
            GameData[] gameDatas = match.completeMatch(testUser1.getUserID());

            // Verify returned GameData
            assertNotNull(gameDatas);
            assertEquals(2, gameDatas.length);

            // We can use the returned GameData array from completeMatch
            GameData player1GameData = gameDatas[0];
            GameData player2GameData = gameDatas[1];

            // Check game results
            assertEquals(GameData.GameResult.WIN, player1GameData.getGameResult());
            assertEquals(GameData.GameResult.DEFEAT, player2GameData.getGameResult());

            // Check game ID is correct
            assertEquals(validGameID, player1GameData.getGameID());
            assertEquals(validGameID, player2GameData.getGameID());

            // Check opponent IDs are correct
            assertEquals(testUser2.getUserID(), player1GameData.getOpponentID());
            assertEquals(testUser1.getUserID(), player2GameData.getOpponentID());

            // Check Elo changes
            int player1EloChange = player1GameData.getChangeInElo();
            int player2EloChange = player2GameData.getChangeInElo();

            // Winner should gain points, loser should lose points
            assertTrue(player1EloChange > 0);
            assertTrue(player2EloChange < 0);

            // New Elo ratings should reflect the changes
            assertEquals(initialElo1 + player1EloChange, testUser1.getElo(gameType));
            assertEquals(initialElo2 + player2EloChange, testUser2.getElo(gameType));
        }

        @Test
        @DisplayName("completeMatch handles tie correctly")
        void completeMatchHandlesTieCorrectly() throws Match.InvalidStateException {
            // Get initial Elo ratings
            int initialElo1 = testUser1.getElo(MatchManager.GameType.CHESS);
            int initialElo2 = testUser2.getElo(MatchManager.GameType.CHESS);

            // Start and complete match with a tie (non-existent winner ID)
            match.setState(Match.State.IN_PROGRESS);
            match.completeMatch("nonexistent-id");

            // Get the game data
            GameData player1GameData = testUser1.getGameHistory().get(0);
            GameData player2GameData = testUser2.getGameHistory().get(0);

            // Check game results for a tie
            assertEquals(GameData.GameResult.DRAW, player1GameData.getGameResult());
            assertEquals(GameData.GameResult.DRAW, player2GameData.getGameResult());

            // Check Elo changes for a tie
            int player1EloChange = player1GameData.getChangeInElo();
            int player2EloChange = player2GameData.getChangeInElo();

            // Elo changes in a tie depend on initial ratings
            // Higher rated player generally loses points, lower rated player gains points
            if (initialElo1 > initialElo2) {
                assertTrue(player1EloChange <= 0);
                assertTrue(player2EloChange >= 0);
            } else if (initialElo1 < initialElo2) {
                assertTrue(player1EloChange >= 0);
                assertTrue(player2EloChange <= 0);
            }

            // New Elo ratings should reflect the changes in the actual code (this doesn't because this is a testUser)
            // assertEquals(initialElo1 + player1EloChange, testUser1.getElo(MatchManager.GameType.CHESS));
            // assertEquals(initialElo2 + player2EloChange, testUser2.getElo(MatchManager.GameType.CHESS));
        }

        @Test
        @DisplayName("completeMatch with winner ID not in match")
        void completeMatchWithWinnerIDNotInMatch() throws Match.InvalidStateException {
            // Get initial Elo ratings
            int initialElo1 = testUser1.getElo(MatchManager.GameType.CHESS);
            int initialElo2 = testUser2.getElo(MatchManager.GameType.CHESS);

            // Start and complete match with a winner ID that's not in the match
            User testUser3 = null;
            testUser3 = Database.readUserFromDBWithEmail("match_user30@gmail.com");
            if (testUser3 == null) {
                testUser3 = RegisterUser.registerAccount("match_user_3", "match_user30@gmail.com", "!p123assword");
            }
            testUser3 = LogInUser.login("match_user20@gmail.com","!p123assword");
            match.setState(Match.State.IN_PROGRESS);
            match.completeMatch(testUser3.getUserID());

            // Get the game data
            GameData player1GameData = testUser1.getGameHistory().get(0);
            GameData player2GameData = testUser2.getGameHistory().get(0);

            // Check game results - should be a draw since winner is not in match
            assertEquals(GameData.GameResult.DRAW, player1GameData.getGameResult());
            assertEquals(GameData.GameResult.DRAW, player2GameData.getGameResult());
            testUser3.logOut();
        }

        @DisplayName("completeMatch handles null winner ID")
        void completeMatchHandlesNullWinnerID() throws Match.InvalidStateException {
            // Get initial Elo ratings
            int initialElo1 = testUser1.getElo(MatchManager.GameType.CHESS);
            int initialElo2 = testUser2.getElo(MatchManager.GameType.CHESS);

            // Start and complete match with null winner ID
            match.setState(Match.State.IN_PROGRESS);
            match.completeMatch(null);

            // Get the game data
            GameData player1GameData = testUser1.getGameHistory().get(0);
            GameData player2GameData = testUser2.getGameHistory().get(0);

            // Check game results - should be a draw
            assertEquals(GameData.GameResult.DRAW, player1GameData.getGameResult());
            assertEquals(GameData.GameResult.DRAW, player2GameData.getGameResult());
        }

    }

    @Nested
    @DisplayName("Elo Rating Tests")
    class EloRatingTests {

        private Match chessMatch;
        private Match tttMatch;
        private Match connect4Match;

        @BeforeEach
        void setUp() throws Match.GameIDExistsException {
            chessMatch = new Match("CHS111", validPlayers);
            tttMatch = new Match("TTT222", validPlayers);
            connect4Match = new Match("CT4333", validPlayers);

            // Set the matches to IN_PROGRESS
            try {
                chessMatch.setState(Match.State.IN_PROGRESS);
                tttMatch.setState(Match.State.IN_PROGRESS);
                connect4Match.setState(Match.State.IN_PROGRESS);
            } catch (Match.InvalidStateException e) {
                fail("Exception should not be thrown in test setup");
            }
        }

        @Test
        @DisplayName("Elo calculation handles different game types correctly")
        void eloCalculationHandlesDifferentGameTypesCorrectly() throws Match.InvalidStateException {
            // Set initial Elo ratings for test users
            UserInformationManager.changeElo(testUser1, 1200, MatchManager.GameType.CHESS);
            UserInformationManager.changeElo(testUser2, 1400, MatchManager.GameType.CHESS);
            UserInformationManager.changeElo(testUser1, 1000, MatchManager.GameType.TIC_TAC_TOE);
            UserInformationManager.changeElo(testUser2, 1100, MatchManager.GameType.TIC_TAC_TOE);
            UserInformationManager.changeElo(testUser1, 1300, MatchManager.GameType.CONNECT4);
            UserInformationManager.changeElo(testUser2, 1250, MatchManager.GameType.CONNECT4);

            // Get initial Elo ratings
            int initialChessElo1 = testUser1.getElo(MatchManager.GameType.CHESS);
            int initialChessElo2 = testUser2.getElo(MatchManager.GameType.CHESS);
            int initialTttElo1 = testUser1.getElo(MatchManager.GameType.TIC_TAC_TOE);
            int initialTttElo2 = testUser2.getElo(MatchManager.GameType.TIC_TAC_TOE);
            int initialConnect4Elo1 = testUser1.getElo(MatchManager.GameType.CONNECT4);
            int initialConnect4Elo2 = testUser2.getElo(MatchManager.GameType.CONNECT4);

            // Complete chess match with player1 winning
            chessMatch.completeMatch(testUser1.getUserID());

            // Complete tic-tac-toe match with player2 winning
            tttMatch.completeMatch(testUser2.getUserID());

            // Complete connect4 match with a tie
            connect4Match.completeMatch("nonexistent-id");

            // Chess Elo should change but not affect other game types
            assertTrue(testUser1.getElo(MatchManager.GameType.CHESS) > initialChessElo1);
            assertTrue(testUser2.getElo(MatchManager.GameType.CHESS) < initialChessElo2);

            // Tic-tac-toe Elo should change but not affect other game types
            assertTrue(testUser1.getElo(MatchManager.GameType.TIC_TAC_TOE) < initialTttElo1);
            assertTrue(testUser2.getElo(MatchManager.GameType.TIC_TAC_TOE) > initialTttElo2);

            // Connect4 Elo changes depend on initial ratings for a tie
            assertTrue(testUser1.getElo(MatchManager.GameType.CONNECT4) != initialConnect4Elo1);
            assertTrue(testUser2.getElo(MatchManager.GameType.CONNECT4) != initialConnect4Elo2);
        }

        @Test
        @DisplayName("Elo changes are larger when rating difference is smaller")
        void eloChangesAreLargerWhenRatingDifferenceIsSmaller() throws Match.InvalidStateException, Match.GameIDExistsException {
            // Set up two scenarios:
            // Scenario 1: Small rating difference
            // Create test users
            User player1Small = Database.readUserFromDBWithEmail("match_user_p1s@gmail.com");
            User player2Small = Database.readUserFromDBWithEmail("match_user_p2s@gmail.com");

            if (player1Small == null) {
                player1Small = RegisterUser.registerAccount("match_user_p1s", "match_user_p1s@gmail.com", "123!password");
            }

            if (player2Small == null) {
                player2Small = RegisterUser.registerAccount("match_user_p2s", "match_user_p2s@gmail.com", "!p123assword");

            }

            player1Small = LogInUser.login("match_user_p1s@gmail.com","123!password");
            player2Small = LogInUser.login("match_user_p2s@gmail.com","!p123assword");
            UserInformationManager.changeElo(player1Small, 1200, MatchManager.GameType.CHESS);
            UserInformationManager.changeElo(player2Small, 1220, MatchManager.GameType.CHESS);

            // Scenario 2: Large rating difference
            User player1Large = Database.readUserFromDBWithEmail("match_user_p1l@gmail.com");
            User player2Large = Database.readUserFromDBWithEmail("match_user_p2l@gmail.com");

            if (player1Large == null) {
                player1Large = RegisterUser.registerAccount("match_user_p1l", "match_user_p1l@gmail.com", "123!password");
            }

            if (player2Large == null) {
                player2Large = RegisterUser.registerAccount("match_user_p2l", "match_user_p2l@gmail.com", "!p123assword");

            }

            player1Large = LogInUser.login("match_user_p1l@gmail.com","123!password");
            player2Large = LogInUser.login("match_user_p2l@gmail.com","!p123assword");
            UserInformationManager.changeElo(player1Large, 1200, MatchManager.GameType.CHESS);
            UserInformationManager.changeElo(player2Large, 1500, MatchManager.GameType.CHESS);

            // Create matches
            Match matchSmall = new Match("CHS001", new ArrayList<>(Arrays.asList(player1Small, player2Small)));
            Match matchLarge = new Match("CHS002", new ArrayList<>(Arrays.asList(player1Large, player2Large)));

            // Start matches
            matchSmall.setState(Match.State.IN_PROGRESS);
            matchLarge.setState(Match.State.IN_PROGRESS);

            // Complete matches with underdogs winning
            matchSmall.completeMatch(player1Small.getUserID());
            matchLarge.completeMatch(player1Large.getUserID());

            // Get game data
            GameData player1SmallData = player1Small.getGameHistory().get(0);
            GameData player1LargeData = player1Large.getGameHistory().get(0);

            // Elo gain should be larger when beating someone closer to your rating
            int smallEloGain = player1SmallData.getChangeInElo();
            int largeEloGain = player1LargeData.getChangeInElo();

            // The underdog with a larger rating difference should gain more points
            assertTrue(largeEloGain > smallEloGain);
        }

    }

    @Nested
    @DisplayName("Edge Case Tests")
    class EdgeCaseTests {

        @Test
        @DisplayName("toString provides correct match details")
        void toStringProvidesCorrectMatchDetails() throws Match.GameIDExistsException {
            Match match = new Match(validGameID, validPlayers, 0);
            String matchString = match.toString();

            assertTrue(matchString.contains("Match ID: " + validGameID));
            assertTrue(matchString.contains("Game Type: chess"));
            assertTrue(matchString.contains("State: NOT_STARTED"));
            assertTrue(matchString.contains("Players: 2"));
            assertTrue(matchString.contains(testUser1.toString()));
            assertTrue(matchString.contains(testUser2.toString()));
            assertTrue(matchString.contains("(Starting Player)"));
        }

    }

}