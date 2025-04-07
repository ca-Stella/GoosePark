package project.data.matchmaking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import project.data.authentication.User;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
public class MatchManagerTest {
    private User player1;
    private User player2;
    private ArrayList<User> players;

    private MatchManager testMatchManager;

    /**
     *  I just copied this from Yehya's tests, creates fake user to by used by the tests
     */
    @BeforeEach
    void setUp() {
        // Mock User creation (since User class is not fully implemented)
        player1 = new User("player1", "player1@example.com", "pass1", "id1") {
            @Override
            public int getElo(MatchManager.GameType gameType) { return 1500; }
            @Override
            public String getUsername() { return "player1"; }
        };

        player2 = new User("player2", "player2@example.com", "pass2", "id2") {
            @Override
            public int getElo(MatchManager.GameType gameType) { return 1500; }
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
        assertNull(testMatchManager.getActiveMatches().get(0));
    }

    /**
     * @author Hayden Dusyk
     * test on the createMatch method with a vaild Input
     * @throws Match.GameIDExistsException idk rn
     */
    @Test
    void createMatchTest_validInput1() throws Match.GameIDExistsException {
        MatchManager.GameType gameType = MatchManager.GameType.CHESS;
        String gameID = testMatchManager.createMatch(gameType, player1, player2);
        ArrayList<Match> testMatchList = testMatchManager.getActiveMatches();
        assertNotNull(testMatchList.get(0));
        assertEquals(gameID.substring(0, 3), gameType);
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
    void removeMatchTest_valid1() throws Match.GameIDExistsException {
        Match testMatch = new Match("CHS01test", players);
        testMatchManager.addMatch(testMatch);
        assertEquals(testMatchManager.getActiveMatches().get(0), testMatch);
        testMatchManager.removeMatch(testMatch);
        assertNull(testMatchManager.getActiveMatches().get(0));
    }

    /**
     * @author Hayden Dusyk
     * test to see if the remove match method, can remove a Match via game id
     * @throws Match.GameIDExistsException I low-key def need to ask about how we're doing executions
     */
    @Test
    void removeMatchTest_valid2() throws Match.GameIDExistsException {
        Match testMatch = new Match("CHS01test", players);
        testMatchManager.addMatch(testMatch);
        assertEquals(testMatchManager.getActiveMatches().get(0), testMatch);
        testMatchManager.removeMatch("CHS01test");
        assertNull(testMatchManager.getActiveMatches().get(0));
    }

    /**
     * @author Hayden Dusyk
     * test to see if the remove match method, can remove a Match via game id using diffrent set up
     * @throws Match.GameIDExistsException I low-key def need to ask about how we're doing executions
     */
    @Test
    void removeMatchTest_valid3() throws Match.GameIDExistsException {
        MatchManager.GameType gameType = MatchManager.GameType.CHESS;
        String gameID = testMatchManager.createMatch(gameType, player1, player2);
//        assertNotNull(testMatchManager.activeMatches.get(0));
        testMatchManager.removeMatch(gameID);
//        assertNull(testMatchManager.activeMatches.get(0));
    }

}


