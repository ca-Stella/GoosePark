package project.data.matchmaking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import project.data.authentication.User;

import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;

/**
 * Test class for the Match class
 */
public class MatchTest {

    private User user1;
    private User user2;
    private ArrayList<User> players;
    private String chessGameID;
    private String tttGameID;
    private String c4GameID;

    @BeforeEach
    public void setUp() {
        // Create test users
        user1 = new User("player1", "password1");
        user2 = new User("player2", "password2");

        // Create player list
        players = new ArrayList<>();
        players.add(user1);
        players.add(user2);

        // Game IDs for different game types
        chessGameID = "CHS1";
        tttGameID = "TTT1";
        c4GameID = "C41";
    }

    @Test
    public void testConstructor_ValidInput() throws Match.GameIDExistsException {
        Match match = new Match(chessGameID, players);

        assertEquals(chessGameID, match.getGameID());
        assertEquals(2, match.getPlayers().size());
        assertEquals(Match.State.NOT_STARTED, match.getState());
        assertTrue(match.isValid());
    }

    @Test(expected = NullPointerException.class)
    public void testConstructor_NullGameID() throws Match.GameIDExistsException {
        new Match(null, players);
    }

    @Test(expected = NullPointerException.class)
    public void testConstructor_NullPlayers() throws Match.GameIDExistsException {
        new Match(chessGameID, null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testConstructor_NotEnoughPlayers() throws Match.GameIDExistsException {
        ArrayList<User> singlePlayer = new ArrayList<>();
        singlePlayer.add(user1);

        new Match(chessGameID, singlePlayer);
    }

    @Test
    public void testGetGameType() throws Match.GameIDExistsException {
        Match chessMatch = new Match(chessGameID, players);
        Match tttMatch = new Match(tttGameID, players);
        Match c4Match = new Match(c4GameID, players);
        Match unknownMatch = new Match("UNKNOWN1", players);

        assertEquals("chess", chessMatch.getGameType());
        assertEquals("tictactoe", tttMatch.getGameType());
        assertEquals("connect4", c4Match.getGameType());
        assertEquals("unknown", unknownMatch.getGameType());
    }

    @Test
    public void testGetPlayers() throws Match.GameIDExistsException {
        Match match = new Match(chessGameID, players);

        ArrayList<User> retrievedPlayers = match.getPlayers();

        // Check if we get a copy, not the original
        assertNotSame(players, retrievedPlayers);

        // Check if contents are the same
        assertEquals(players.size(), retrievedPlayers.size());
        assertEquals(players.get(0), retrievedPlayers.get(0));
        assertEquals(players.get(1), retrievedPlayers.get(1));
    }

    @Test
    public void testGetPlayer() throws Match.GameIDExistsException {
        Match match = new Match(chessGameID, players);

        assertEquals(user1, match.getPlayer(0));
        assertEquals(user2, match.getPlayer(1));
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void testGetPlayer_InvalidIndex() throws Match.GameIDExistsException {
        Match match = new Match(chessGameID, players);
        match.getPlayer(2); // Should throw exception
    }

    @Test
    public void testSetState_ValidTransitions() throws Match.GameIDExistsException, Match.InvalidStateException {
        Match match = new Match(chessGameID, players);

        // NOT_STARTED -> IN_PROGRESS
        match.setState(Match.State.IN_PROGRESS);
        assertEquals(Match.State.IN_PROGRESS, match.getState());

        // IN_PROGRESS -> COMPLETE
        match.setState(Match.State.COMPLETE);
        assertEquals(Match.State.COMPLETE, match.getState());
    }

    @Test(expected = Match.InvalidStateException.class)
    public void testSetState_InvalidTransition_NotStartedToComplete() throws Match.GameIDExistsException, Match.InvalidStateException {
        Match match = new Match(chessGameID, players);

        // NOT_STARTED -> COMPLETE (invalid)
        match.setState(Match.State.COMPLETE);
    }

    @Test(expected = Match.InvalidStateException.class)
    public void testSetState_InvalidTransition_CompleteToAny() throws Match.GameIDExistsException, Match.InvalidStateException {
        Match match = new Match(chessGameID, players);

        // Set to COMPLETE state first
        match.setState(Match.State.IN_PROGRESS);
        match.setState(Match.State.COMPLETE);

        // Try to change state after COMPLETE
        match.setState(Match.State.IN_PROGRESS);
    }

    @Test(expected = NullPointerException.class)
    public void testSetState_NullState() throws Match.GameIDExistsException, Match.InvalidStateException {
        Match match = new Match(chessGameID, players);
        match.setState(null);
    }

    @Test
    public void testStartMatch() throws Match.GameIDExistsException, Match.InvalidStateException {
        Match match = new Match(chessGameID, players);

        assertTrue(match.startMatch());
        assertEquals(Match.State.IN_PROGRESS, match.getState());
    }

    @Test(expected = Match.InvalidStateException.class)
    public void testStartMatch_AlreadyStarted() throws Match.GameIDExistsException, Match.InvalidStateException {
        Match match = new Match(chessGameID, players);

        match.startMatch(); // First start
        match.startMatch(); // Should throw exception
    }

    @Test
    public void testCompleteMatch() throws Match.GameIDExistsException, Match.InvalidStateException {
        Match match = new Match(chessGameID, players);

        match.startMatch(); // First start the match
        assertTrue(match.completeMatch());
        assertEquals(Match.State.COMPLETE, match.getState());
    }

    @Test(expected = Match.InvalidStateException.class)
    public void testCompleteMatch_NotStarted() throws Match.GameIDExistsException, Match.InvalidStateException {
        Match match = new Match(chessGameID, players);

        // Try to complete without starting
        match.completeMatch();
    }

    @Test(expected = Match.InvalidStateException.class)
    public void testCompleteMatch_AlreadyCompleted() throws Match.GameIDExistsException, Match.InvalidStateException {
        Match match = new Match(chessGameID, players);

        match.startMatch();
        match.completeMatch(); // First completion
        match.completeMatch(); // Should throw exception
    }

    @Test
    public void testToString() throws Match.GameIDExistsException {
        Match match = new Match(chessGameID, players);

        String result = match.toString();

        // Check that the string contains key information
        assertTrue(result.contains("Match ID: " + chessGameID));
        assertTrue(result.contains("Game Type: chess"));
        assertTrue(result.contains("State: NOT_STARTED"));
        assertTrue(result.contains("Players: 2"));
    }
}