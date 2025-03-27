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

    /**
     *  I just copied this from Yehya's tests, creates fake user to by used by the tests
     */
    @BeforeEach
    void setUp() {
        // Mock User creation (since User class is not fully implemented)
        player1 = new User("player1", "player1@example.com", "pass1") {
            @Override
            public int getElo() { return 1500; }
            @Override
            public String getUsername() { return "player1"; }
        };

        player2 = new User("player2", "player2@example.com", "pass2") {
            @Override
            public int getElo() { return 1500; }
            @Override
            public String getUsername() { return "player2"; }
        };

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
        MatchManager testMatchManager = new MatchManager();
        assertNotNull(testMatchManager);
    }

    /**
     * @author Hayden Dusyk
     * test on the createMatch method with a vaild Input
     * @throws Match.GameIDExistsException idk rn
     */
    @Test
    void createMatchTest_validInput1() throws Match.GameIDExistsException {
        MatchManager testMatchManager = new MatchManager();
        String gameType = "CHS";
        String gameID = testMatchManager.createMatch(gameType, player1, player2);
        ArrayList<Match> testMatchList = testMatchManager.getActiveMatches();
        assertNotNull(testMatchList.getFirst());
        assertEquals(gameID.substring(0, 3), gameType);
        assertEquals(testMatchList.getFirst().getPlayers(), players);
    }

    /**
     * @author Hayden Dusyk
     * test on the addMatch method with a vaild Input
     * @throws Match.GameIDExistsException idk rn
     */
    @Test
    void addMatchTest_validInput() throws Match.GameIDExistsException {
        MatchManager testMatchManager = new MatchManager();
        Match testMatch = new Match("CHS", players);
        testMatchManager.addMatch(testMatch);
        assertEquals(testMatchManager.getActiveMatches().getFirst(), testMatch);
    }
}
