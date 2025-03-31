package project.data.matchmaking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import project.data.authentication.User;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static project.data.matchmaking.Match.State.COMPLETE;
import static project.data.matchmaking.Match.State.IN_PROGRESS;
import static project.data.matchmaking.MatchManager.GameType.*;

public class MatchManagerTest {
    private User player1;
    private User player2;
    private ArrayList<User> players;

    private MatchManager testMatchManager;

    /**
     *  I just copied this from Yehya's tests, creates fake user to be used by the tests
     */
    @BeforeEach
    void setUp() {
        // Mock User creation (since User class is not fully implemented)
        player1 = new User("player1", "player1@example.com", "pass1","userID0") {
//            @Override
//            public String getElo() { return "1500"; }
            @Override
            public String getUsername() { return "player1"; }
        };

        player2 = new User("player2", "player2@example.com", "pass2", "userID1") {
//            @Override
//            public int getElo() { return 1500; }
            @Override
            public String getUsername() { return "player2"; }
        };
        testMatchManager = new MatchManager();
        players = new ArrayList<>();
        players.add(player1);
        players.add(player2);

    }


    /**
     * @author Hayden Dusyk
     * test to verify that a new MatchManager object can susseccfully be created.
     */
    @Test
    void validConstructorTest(){
        assertNotNull(testMatchManager);
    }

    /**
     * @author Hayden Dusyk
     * test to verify that the array of active matches is empty of initialization
     */
    @Test
    void getActiveMatchesTest_empty(){
        assertTrue(testMatchManager.getActiveMatches().isEmpty());
    }

    /**
     * @author Hayden Dusyk
     * test on the createMatch method with a vaild Input
     * @throws Match.GameIDExistsException idk rn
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
     * test on the addMatch method with a vaild Input
     * @throws Match.GameIDExistsException idk rn
     */
    @Test
    void addMatchTest_validInput() throws Match.GameIDExistsException {
        Match testMatch = new Match("CHS01test", players);
        testMatchManager.addMatch(testMatch);
        assertEquals(testMatchManager.getActiveMatches().get(0), testMatch);
    }

    /**
     * @author Hayden Dusyk
     * test to see if the remove match method, can remove a Match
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
     * test to see if the remove match method, can remove a Match via game id
     * @throws Match.GameIDExistsException I low-key def need to ask about how we're doing executions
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
     * test to see if the remove match method, can remove a Match via game id using diffrent set up
     * @throws Match.GameIDExistsException I low-key def need to ask about how we're doing executions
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
     * test to see if the get_Match Method works with a valid input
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
     * test to see if the get_Match Method returns null when empty
     */
    @Test
    void get_MatchTest_invalid1() {
        assertNull(testMatchManager.getMatch("CHS01test"));
    }

    /**
     * @author Hayden Dusyk
     * test to see if the get_Match Method returns null when not empty, but given gameID dose not assosiate with any Matches
     */
    @Test
    void get_MatchTest_invalid2() throws Match.GameIDExistsException {
        testMatchManager.addMatch(new Match("CHS02test",players));
        testMatchManager.addMatch(new Match("CHS03test",players));
        assertNull(testMatchManager.getMatch("CHS01test"));
    }

    /**
     * @author Hayden Dusyk
     * test for get_Match methed when given gmaID is of a match that has been removed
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
     * test to make sure the benerateGame behaves corectly
     * @throws Match.GameIDExistsException idk
     */
    @Test
    void generateGameIDTest_1() throws Match.GameIDExistsException {
        String gameID = testMatchManager.createMatch(CHESS, player1, player2);
        assertEquals(gameID, "CHS0");
    }

    /**
     * @author Hayden Dusyk
     * test to make sure the benerateGame behaves corectly, with diffrent game types
     * @throws Match.GameIDExistsException idk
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
     * test to make sure the benerateGame behaves corectly, when matches are removed from the active manager list
     * @throws Match.GameIDExistsException idk
     */
    @Test
    void generateGameIDTest_3() throws Match.GameIDExistsException {
        String gameID1 = testMatchManager.createMatch(CHESS, player1, player2);
        String gameID2 = testMatchManager.createMatch(CHESS, player1, player2);
        String gameID3 = testMatchManager.createMatch(CHESS, player1, player2);
        testMatchManager.removeMatch(gameID1);
        testMatchManager.removeMatch(gameID3);
        String gameID4 = testMatchManager.createMatch(CHESS, player1, player2);
        assertEquals(gameID4, "CHS3");
    }


    /**
     * @author Hayden Dusyk
     * test for the getOpponentUserID method, with valid input.
     */
    @Test
    void getOpponentUserIDTest_valid1() throws Match.GameIDExistsException {
        String gameID1 = testMatchManager.createMatch(CHESS, player1, player2);
        String oppID = testMatchManager.getOpponentUserID("userID0");
        assertEquals(oppID, "userID1");
    }

    /**
     * @author Hayden Dusyk
     * test for the getOpponentUserID method, with valid input, with diffrent setup.
     */
    @Test
    void getOpponentUserIDTest_valid2() throws Match.GameIDExistsException {
        Match testMatch = new Match("CHS1", players);
        String oppID = testMatchManager.getOpponentUserID("userID1");
        assertEquals(oppID, "userID0");
    }

    /**
     * @author Hayden Dusyk
     * test for the getOpponentUserID method, with an invalid input.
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
     * test for the getOpponentUserID method, with an invalid input of no active Matches.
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
        assertNull(oppID);
    }

    /**
     * @author Hayden Dusyk
     * test to see if the MatchManager can remove a match, by setting its state after creation useing gameID
     */
    @Test
    void matchStateSetTest1() throws Match.GameIDExistsException, Match.InvalidStateException {
        String gameID = testMatchManager.createMatch(CHESS, player1, player2);
        Match testMatch = testMatchManager.getMatch(gameID);
        testMatch.setState(IN_PROGRESS);
        testMatch.setState(COMPLETE);
        assertFalse(testMatchManager.getActiveMatches().isEmpty());
        testMatchManager.removeMatch(gameID);
        assertTrue(testMatchManager.getActiveMatches().isEmpty());
    }

    /**
     * @author Hayden Dusyk
     * test to see if the MatchManager can remove a via match obj, but by setting its state after creation useing gameID
     */
    @Test
    void matchStateSetTest2() throws Match.GameIDExistsException, Match.InvalidStateException {
        String gameID = testMatchManager.createMatch(CHESS, player1, player2);
        Match testMatch = testMatchManager.getMatch(gameID);
        testMatch.setState(IN_PROGRESS);
        testMatch.setState(COMPLETE);
        assertFalse(testMatchManager.getActiveMatches().isEmpty());
        testMatchManager.removeMatch(testMatch);
        assertTrue(testMatchManager.getActiveMatches().isEmpty());
    }
}


