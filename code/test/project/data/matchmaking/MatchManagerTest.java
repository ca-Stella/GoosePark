package project.data.matchmaking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import project.data.authentication.User;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static project.data.matchmaking.Match.State.*;
import static project.data.matchmaking.MatchManager.GameType.*;

public class MatchManagerTest {
    private User player1;
    private User player2;
    private ArrayList<User> players;

    private MatchManager testMatchManager;

    /**
     *  I just copied this code from Yehya's tests in the MatchTest class, to create fake users to be used by the tests
     */
    @BeforeEach
    void setUp() {
        // Mock User creation (since User class is not fully implemented)
        player1 = new User("player1", "player1@example.com", "pass1","userID0") {

        };

        player2 = new User("player2", "player2@example.com", "pass2", "userID1") {

        };
        testMatchManager = new MatchManager();
        players = new ArrayList<>();
        players.add(player1);
        players.add(player2);

    }


    /**
     * @author Hayden Dusyk
     * Test to verify that a new MatchManager object can successfully be created.
     */
    @Test
    void validConstructorTest(){
        assertNotNull(testMatchManager);
    }

    /**
     * @author Hayden Dusyk
     * Test to verify that the array of active matches is empty on initialization.
     */
    @Test
    void getActiveMatchesTest_empty(){
        assertTrue(testMatchManager.getActiveMatches().isEmpty());
    }

    /**
     * @author Hayden Dusyk
     * Test to verify that the array of active matches is not empty when there is an active match.
     */
    @Test
    void getActiveMatchesTest_notEmpty() throws Match.GameIDExistsException {
        String gameID = testMatchManager.createMatch(CHESS, player1, player2);
        assertNotNull(testMatchManager.getActiveMatches().get(0));
    }

    /**
     * @author Hayden Dusyk
     * Tests that the getActiveMatches method works corectly, when passed a GameType.
     */
    @Test
    void getActiveMatchesTest2() throws Match.GameIDExistsException {
        String gameID = testMatchManager.createMatch(CHESS, player1, player2);
        assertTrue(testMatchManager.getActiveMatches(TIC_TAC_TOE).isEmpty());
        assertNotNull(testMatchManager.getActiveMatches(CHESS).get(0));
    }

    /**
     * @author Hayden Dusyk
     * Tests that the getActiveMatches method works corectly, when passed a GameType. with more matches
     */
    @Test
    void getActiveMatchesTest3() throws Match.GameIDExistsException {
        String gameID = testMatchManager.createMatch(CHESS, player1, player2);
        String gameID2 = testMatchManager.createMatch(CONNECT4, player1, player2);
        assertTrue(testMatchManager.getActiveMatches(TIC_TAC_TOE).isEmpty());
        assertNotNull(testMatchManager.getActiveMatches(CHESS).get(0));
        assertNotNull(testMatchManager.getActiveMatches(CONNECT4).get(0));
        String gameID3 = testMatchManager.createMatch(TIC_TAC_TOE, player1, player2);
        assertNotNull(testMatchManager.getActiveMatches(CONNECT4).get(0));
    }

    /**
     * @author Hayden Dusyk
     * Tests that the getActiveMatches method works corectly, when passed a GameType.
     */
    @Test
    void getActiveMatchesTest4() throws Match.GameIDExistsException {
        String gameID1 = testMatchManager.createMatch(CHESS, player1, player2);
        String gameID2 = testMatchManager.createMatch(CHESS, player1, player2);
        String gameID4 = testMatchManager.createMatch(TIC_TAC_TOE, player1, player2);
        String gameID3 = testMatchManager.createMatch(CHESS, player1, player2);
        int counter = 0;
        ArrayList<Match> testMatchListChess = testMatchManager.getActiveMatches(CHESS);
        for(Match match : testMatchListChess){
            assertEquals(match.getGameType(), "chess");
            counter ++;
        }
        assertEquals(3, counter);
        assertNotNull(testMatchManager.getActiveMatches(TIC_TAC_TOE).get(0));

    }

    /**
     * @author Hayden Dusyk
     * Tests that the getActiveMatches method works corectly, with multiple matches.
     */
    @Test
    void getActiveMatchesTest5() throws Match.GameIDExistsException {
        String gameID1 = testMatchManager.createMatch(CHESS, player1, player2);
        String gameID2 = testMatchManager.createMatch(CONNECT4, player1, player2);
        String gameID4 = testMatchManager.createMatch(TIC_TAC_TOE, player1, player2);
        String gameID3 = testMatchManager.createMatch(CHESS, player1, player2);
        int counter = 0;
        ArrayList<Match> testMatchListChess = testMatchManager.getActiveMatches();
        for(Match match : testMatchListChess){
            assertNotNull(match);
            counter ++;
        }
        assertEquals(4, counter);

    }

    /**
     * @author Hayden Dusyk
     * Tests that the createMatch method works with a valid Input.
     */
    @Test
    void createMatchTest_validInput1() throws Match.GameIDExistsException {
        String gameID = testMatchManager.createMatch(CHESS, player1, player2);
        ArrayList<Match> testMatchList = testMatchManager.getActiveMatches();
        assertNotNull(testMatchList.get(0));
        assertEquals(gameID.substring(0, 3), "CHS");
        assertEquals(testMatchList.get(0).getPlayers(), players);
    }

    /**
     * @author Hayden Dusyk
     * Tests that a match cannot be created with 2 of the same player
     */
    @Test
    void createMatchTest_inValidInput1() throws Match.GameIDExistsException {

        Exception exception = assertThrows(NullPointerException.class, () ->{
            String gameID = testMatchManager.createMatch(CHESS, player1, player1);
        });

        assertEquals("Parameters cannot be null or equal", exception.getMessage());
    }

    /**
     * @author Hayden Dusyk
     * Tests that the addMatch method works with a valid Input.
     */
    @Test
    void addMatchTest_validInput() throws Match.GameIDExistsException {
        Match testMatch = new Match("CHS01test", players);
        testMatchManager.addMatch(testMatch);
        assertEquals(testMatchManager.getActiveMatches().get(0), testMatch);
    }

    /**
     * @author Hayden Dusyk
     * Tests if the remove match method can remove a Match when passed a valid input, that is a Match object.
     */
    @Test
    void removeMatchTest_valid1() throws Match.GameIDExistsException, Match.InvalidStateException {
        Match testMatch = new Match("CHS01test", players);
        testMatch.setState(IN_PROGRESS);
        testMatch.setState(COMPLETE);
        testMatchManager.addMatch(testMatch);
        assertEquals(testMatchManager.getActiveMatches().get(0), testMatch);
        testMatchManager.removeMatch(testMatch);
        assertTrue(testMatchManager.getActiveMatches().isEmpty());
    }

    /**
     * @author Hayden Dusyk
     * Tests if the remove match method can remove a Match when passed a valid input, that is a gameID string.
     */
    @Test
    void removeMatchTest_valid2() throws Match.GameIDExistsException, Match.InvalidStateException {
        Match testMatch = new Match("CHS01test", players);
        testMatch.setState(IN_PROGRESS);
        testMatch.setState(COMPLETE);
        testMatchManager.addMatch(testMatch);
        assertEquals(testMatchManager.getActiveMatches().get(0), testMatch);
        testMatchManager.removeMatch("CHS01test");
        assertTrue(testMatchManager.getActiveMatches().isEmpty());
    }

    /**
     * @author Hayden Dusyk
     * Uses a different set-up, to test if the remove match method can remove a Match when passed a valid input, that is a gameID string.
     */
    @Test
    void removeMatchTest_valid3() throws Match.GameIDExistsException, Match.InvalidStateException {
        String gameID = testMatchManager.createMatch(CHESS, player1, player2);
        assertNotNull(testMatchManager.getActiveMatches().get(0));
        Match testMatch = testMatchManager.getMatch(gameID);
        testMatch.setState(IN_PROGRESS);
        testMatch.setState(COMPLETE);
        testMatchManager.removeMatch(gameID);
        assertTrue(testMatchManager.getActiveMatches().isEmpty());
    }

    /**
     * @author Hayden Dusyk
     * Tests if the get_Match Method works with a valid input.
     */
    @Test
    void get_MatchTest_valid1() throws Match.GameIDExistsException {
        String gameID = "CHS01test";
        Match testMatch = new Match(gameID, players);
        testMatchManager.addMatch(testMatch);
        assertEquals(testMatchManager.getMatch(gameID), testMatch);
    }

    /**
     * @author Hayden Dusyk
     * Tests if the get_Match Method returns null when the activeMatches array is empty.
     */
    @Test
    void get_MatchTest_invalid1() {
        assertNull(testMatchManager.getMatch("CHS01test"));
    }

    /**
     * @author Hayden Dusyk
     * Tests if the get_Match Method returns null when given a gameID that does not associate with any Matches in the activeMatches array.
     */
    @Test
    void get_MatchTest_invalid2() throws Match.GameIDExistsException {
        testMatchManager.addMatch(new Match("CHS02test",players));
        testMatchManager.addMatch(new Match("CHS03test",players));
        assertNull(testMatchManager.getMatch("CHS01test"));
    }

    /**
     * @author Hayden Dusyk
     * Tests that the get_Match method returns null, after the target Match has been removed from the activeMatches array.
     */
    @Test
    void get_MatchTest_invalid3() throws Match.GameIDExistsException, Match.InvalidStateException {
        String gameID = "CHS01test";
        Match testMatch = new Match(gameID,players);
        testMatch.setState(IN_PROGRESS);
        testMatch.setState(COMPLETE);
        testMatchManager.addMatch(testMatch);
        assertNotNull(testMatchManager.getMatch(gameID));
        testMatchManager.removeMatch(gameID);
        assertNull(testMatchManager.getMatch(gameID));
    }

    /**
     * @author Hayden Dusyk
     * Test to make sure the generateGame behaves correctly
     */
    @Test
    void generateGameIDTest_1() throws Match.GameIDExistsException {
        String gameID = testMatchManager.createMatch(CHESS, player1, player2);
        assertEquals(gameID, "CHS0");
    }

    /**
     * @author Hayden Dusyk
     * Test to make sure the generateGame behaves correctly, with different game types.
     */
    @Test
    void generateGameIDTest_2() throws Match.GameIDExistsException {
        String gameID1 = testMatchManager.createMatch(CHESS, player1, player2);
        String gameID2 = testMatchManager.createMatch(TIC_TAC_TOE, player1, player2);
        String gameID3 = testMatchManager.createMatch(CONNECT4, player1, player2);
        assertEquals(gameID1, "CHS0");
        assertEquals(gameID2, "TTT0");
        assertEquals(gameID3, "CT40");
    }

    /** @author Hayden Dusyk
     * Test to make sure the generateGame behaves correctly, when matches are removed from the activeMatches array.
     */
    @Test
    void generateGameIDTest_3() throws Match.GameIDExistsException, Match.InvalidStateException {
        String gameID1 = testMatchManager.createMatch(CHESS, player1, player2);
        String gameID2 = testMatchManager.createMatch(CHESS, player1, player2);
        String gameID3 = testMatchManager.createMatch(CHESS, player1, player2);
        testMatchManager.getMatch(gameID1).setState(IN_PROGRESS);
        testMatchManager.getMatch(gameID1).setState(COMPLETE);
        testMatchManager.removeMatch(gameID1);
        testMatchManager.getMatch(gameID3).setState(IN_PROGRESS);
        testMatchManager.getMatch(gameID3).setState(COMPLETE);
        testMatchManager.removeMatch(gameID3);
        String gameID4 = testMatchManager.createMatch(CHESS, player1, player2);
        assertEquals(gameID4, "CHS3");
    }


    /**
     * @author Hayden Dusyk
     * Tests that the getOpponentUserID method works with a valid input.
     */
    @Test
    void getOpponentUserIDTest_valid1() throws Match.GameIDExistsException {
        String gameID1 = testMatchManager.createMatch(CHESS, player1, player2);
        String oppID = testMatchManager.getOpponentUserID("userID0");
        assertEquals(oppID, "userID1");
    }

    /**
     * @author Hayden Dusyk
     * Uses a different set-up to test that the getOpponentUserID method works with a valid input.
     */
    @Test
    void getOpponentUserIDTest_valid2() throws Match.GameIDExistsException {
        Match testMatch = new Match("CHS1", players);
        testMatchManager.addMatch(testMatch);
        String oppID = testMatchManager.getOpponentUserID("userID1");
        assertEquals(oppID, "userID0");
    }


    /**
     * @author Hayden Dusyk
     * Tests that the getOpponentUserID method returns null when passed an invalid input.
     */
    @Test
    void getOpponentUserIDTest_invalid1() throws Match.GameIDExistsException {
        Match testMatch = new Match("CHS1", players);
        testMatchManager.addMatch(testMatch);
        String oppID = testMatchManager.getOpponentUserID("userID2");
        assertNull(oppID);
    }

    /**
     * @author Hayden Dusyk
     * Tests that the getOpponentUserID method returns null after the match with the target player has been removed.
     */
    @Test
    void getOpponentUserIDTest_invalid2() throws Match.GameIDExistsException {
        String oppID = testMatchManager.getOpponentUserID("userID0");
        assertNull(oppID);
    }

    /**
     * @author Hayden Dusyk
     * test for the getOpponentUserID method, after match with target player has been removed, therefor input invalid.
     */
    @Test
    void getOpponentUserIDTest_invalid3() throws Match.GameIDExistsException, Match.InvalidStateException {
        Match testMatch = new Match("CHS1", players);
        testMatch.setState(IN_PROGRESS);
        testMatch.setState(COMPLETE);
        testMatchManager.addMatch(testMatch);
        String oppID = testMatchManager.getOpponentUserID("userID1");
        assertEquals(oppID, "userID0");
        testMatchManager.removeMatch(testMatch);
        oppID = testMatchManager.getOpponentUserID("userID1");
        assertNull(oppID);
    }

    /**
     * @author Hayden Dusyk
     * Tests that the MatchManager can remove a match, by setting its state after creation using gameID.
     */
    @Test
    void matchStateSetTest1() throws Match.GameIDExistsException, Match.InvalidStateException {
        String gameID = testMatchManager.createMatch(CHESS, player1, player2);
        testMatchManager.updateMatchStatus(gameID,IN_PROGRESS);
        testMatchManager.updateMatchStatus(gameID,COMPLETE);
        assertFalse(testMatchManager.getActiveMatches().isEmpty());
        testMatchManager.removeMatch(gameID);
        assertTrue(testMatchManager.getActiveMatches().isEmpty());
    }

    /**
     * @author Hayden Dusyk
     * Tests that the updateMatchStatus updates the status of the match with target gameID.
     */
    @Test
    void updateMatchStatusTest1() throws Match.GameIDExistsException, Match.InvalidStateException {
        String gameID = testMatchManager.createMatch(CHESS, player1, player2);
        assertEquals(testMatchManager.getMatch(gameID).getState(), NOT_STARTED);
        testMatchManager.updateMatchStatus(gameID, IN_PROGRESS);
        assertEquals(testMatchManager.getMatch(gameID).getState(), IN_PROGRESS);
        testMatchManager.updateMatchStatus(gameID, COMPLETE);
        assertEquals(testMatchManager.getMatch(gameID).getState(), COMPLETE);
    }

    /**
     * @author Hayden Dusyk
     * Tests that the updateMatchStatus updates the status of the match with target gameID, but with multiple active matches.
     */
    @Test
    void updateMatchStatusTest2() throws Match.GameIDExistsException, Match.InvalidStateException {
        String gameID1 = testMatchManager.createMatch(CHESS, player1, player2);
        assertEquals(testMatchManager.getMatch(gameID1).getState(), NOT_STARTED);
        String gameID2 = testMatchManager.createMatch(CHESS, player1, player2);
        assertEquals(testMatchManager.getMatch(gameID2).getState(), NOT_STARTED);
        testMatchManager.updateMatchStatus(gameID1, IN_PROGRESS);
        assertEquals(testMatchManager.getMatch(gameID2).getState(), NOT_STARTED);
        assertEquals(testMatchManager.getMatch(gameID1).getState(), IN_PROGRESS);
    }

    /**
     * @author Hayden Dusyk
     * Tests that the getChesGameCounter method works corectly.
     */
    @Test
    void getChessGameCounterTest() throws Match.GameIDExistsException {
        assertEquals(testMatchManager.getChessGameCounter(), 0);
        String gameID1 = testMatchManager.createMatch(CHESS, player1, player2);
        assertEquals(testMatchManager.getChessGameCounter(), 1);
    }

    /**
     * @author Hayden Dusyk
     * Tests that the getTicTacToeGameCounter method works corectly.
     */
    @Test
    void getTicTacToeGameCounterTest() throws Match.GameIDExistsException {
        assertEquals(testMatchManager.getTicTacToeGameCounter(), 0);
        String gameID1 = testMatchManager.createMatch(TIC_TAC_TOE, player1, player2);
        assertEquals(testMatchManager.getTicTacToeGameCounter(), 1);
    }

    /**
     * @author Hayden Dusyk
     * Tests that the getConnect4GameCounter method works corectly.
     */
    @Test
    void getConnect4GameCounterTest() throws Match.GameIDExistsException {
        assertEquals(testMatchManager.getConnect4GameCounter(), 0);
        String gameID1 = testMatchManager.createMatch(CONNECT4, player1, player2);
        assertEquals(testMatchManager.getConnect4GameCounter(), 1);
    }

    /**
     * @author Hayden Dusyk
     * Tests that the counter getter methods from the matchManager class works corectly, when ran in seqence with each other.
     */
    @Test
    void getCountersTest1() throws Match.GameIDExistsException {
        assertEquals(testMatchManager.getConnect4GameCounter(), 0);
        assertEquals(testMatchManager.getTicTacToeGameCounter(), 0);
        assertEquals(testMatchManager.getChessGameCounter(), 0);
        String gameID1 = testMatchManager.createMatch(CHESS, player1, player2);
        assertEquals(testMatchManager.getConnect4GameCounter(), 0);
        assertEquals(testMatchManager.getTicTacToeGameCounter(), 0);
        assertEquals(testMatchManager.getChessGameCounter(), 1);
        String gameID2 = testMatchManager.createMatch(CHESS, player1, player2);
        assertEquals(testMatchManager.getConnect4GameCounter(), 0);
        assertEquals(testMatchManager.getTicTacToeGameCounter(), 0);
        assertEquals(testMatchManager.getChessGameCounter(), 2);
        String gameID3 = testMatchManager.createMatch(CONNECT4, player1, player2);
        assertEquals(testMatchManager.getConnect4GameCounter(), 1);
        assertEquals(testMatchManager.getTicTacToeGameCounter(), 0);
        assertEquals(testMatchManager.getChessGameCounter(), 2);
        String gameID4 = testMatchManager.createMatch(TIC_TAC_TOE, player1, player2);
        assertEquals(testMatchManager.getConnect4GameCounter(), 1);
        assertEquals(testMatchManager.getTicTacToeGameCounter(), 1);
        assertEquals(testMatchManager.getChessGameCounter(), 2);
        String gameID5 = testMatchManager.createMatch(CONNECT4, player1, player2);
        assertEquals(testMatchManager.getConnect4GameCounter(), 2);
        assertEquals(testMatchManager.getTicTacToeGameCounter(), 1);
        assertEquals(testMatchManager.getChessGameCounter(), 2);
        String gameID7 = testMatchManager.createMatch(CHESS, player1, player2);
        assertEquals(testMatchManager.getConnect4GameCounter(), 2);
        assertEquals(testMatchManager.getTicTacToeGameCounter(), 1);
        assertEquals(testMatchManager.getChessGameCounter(), 3);
        String gameID8 = testMatchManager.createMatch(TIC_TAC_TOE, player1, player2);
        assertEquals(testMatchManager.getConnect4GameCounter(), 2);
        assertEquals(testMatchManager.getTicTacToeGameCounter(), 2);
        assertEquals(testMatchManager.getChessGameCounter(), 3);
        String gameID9 = testMatchManager.createMatch(TIC_TAC_TOE, player1, player2);
        assertEquals(testMatchManager.getConnect4GameCounter(), 2);
        assertEquals(testMatchManager.getTicTacToeGameCounter(), 3);
        assertEquals(testMatchManager.getChessGameCounter(), 3);
    }

    /**
     * @author Hayden Dusyk
     * Tests that the setChesGameCounter method works corectly.
     */
    @Test
    void setChessGameCounterTest() throws Match.GameIDExistsException {
        testMatchManager.setChessGameCounter(5);
        assertEquals(testMatchManager.getChessGameCounter(), 5);
        String gameID1 = testMatchManager.createMatch(CHESS, player1, player2);
        assertEquals(testMatchManager.getChessGameCounter(), 6);
    }

    /**
     * @author Hayden Dusyk
     * Tests that the setTicTacToeGameCounter method works corectly.
     */
    @Test
    void setTicTacToeGameCounterTest() throws Match.GameIDExistsException {
        testMatchManager.setTicTacToeGameCounter(12);
        assertEquals(12,testMatchManager.getTicTacToeGameCounter());
        String gameID1 = testMatchManager.createMatch(TIC_TAC_TOE, player1, player2);
        assertEquals(testMatchManager.getTicTacToeGameCounter(), 13);
    }

    /**
     * @author Hayden Dusyk
     * Tests that the setConnect4GameCounter method works corectly.
     */
    @Test
    void setConnect4GameCounterTest() throws Match.GameIDExistsException {
        testMatchManager.setConnect4GameCounter(3);
        assertEquals(testMatchManager.getConnect4GameCounter(), 3);
        String gameID1 = testMatchManager.createMatch(CONNECT4, player1, player2);
        assertEquals(testMatchManager.getConnect4GameCounter(), 4);
    }



}


