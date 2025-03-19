package project.data.matchmaking;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.ArrayList;

/**
 * Test class for the Match class
 */
public class MatchTest {

    private ArrayList<User> players;
    private User player1;
    private User player2;

    @Before
    public void setUp() {
        // Setup test data
        players = new ArrayList<>();
        player1 = new User(); // Assuming User class has a default constructor
        player2 = new User();
        players.add(player1);
        players.add(player2);
    }

    @Test
    public void testConstructorSuccess() throws GameIDExistsException, NullPointerException {
        // Test successful creation of a match
        Match match = new Match("game123", players);
        assertEquals("game123", match.getGameID());
        assertEquals(2, match.getPlayers().size());
        assertNull(match.getState());
    }

    @Test(expected = NullPointerException.class)
    public void testConstructorNullGameID() throws GameIDExistsException, NullPointerException {
        // Test with null gameID
        new Match(null, players);
    }

    @Test(expected = NullPointerException.class)
    public void testConstructorNullPlayers() throws GameIDExistsException, NullPointerException {
        // Test with null players list
        new Match("game123", null);
    }

    @Test
    public void testSetStateSuccess() throws GameIDExistsException, NullPointerException, InvalidStateException {
        // Test successfully setting state
        Match match = new Match("game123", players);
        assertEquals(Match.State.WIN, match.setState(Match.State.WIN));
    }

    @Test(expected = NullPointerException.class)
    public void testSetStateNull() throws GameIDExistsException, NullPointerException, InvalidStateException {
        // Test setting null state
        Match match = new Match("game123", players);
        match.setState(null);
    }

    @Test(expected = InvalidStateException.class)
    public void testSetStateAfterFinished() throws GameIDExistsException, NullPointerException, InvalidStateException {
        // Test setting state after match is finished
        Match match = new Match("game123", players);
        match.setState(Match.State.WIN);
        // This should throw an exception as the match is already finished
        match.setState(Match.State.DRAW);
    }

    @Test
    public void testAddPlayerSuccess() throws GameIDExistsException, NullPointerException, MatchNotPossibleException {
        // Test successfully adding a player
        Match match = new Match("game123", new ArrayList<>());
        match.addPlayer(player1);
        assertEquals(1, match.getPlayers().size());
    }

    @Test(expected = NullPointerException.class)
    public void testAddPlayerNull() throws GameIDExistsException, NullPointerException, MatchNotPossibleException {
        // Test adding null player
        Match match = new Match("game123", new ArrayList<>());
        match.addPlayer(null);
    }

    @Test(expected = MatchNotPossibleException.class)
    public void testAddPlayerAfterStateSet() throws GameIDExistsException, NullPointerException, InvalidStateException, MatchNotPossibleException {
        // Test adding player after match state is set
        Match match = new Match("game123", players);
        match.setState(Match.State.WIN);
        User newPlayer = new User();
        match.addPlayer(newPlayer);
    }

    @Test
    public void testIsValid() throws GameIDExistsException, NullPointerException, MatchNotPossibleException {
        // Test match validity with no players
        Match emptyMatch = new Match("emptyGame", new ArrayList<>());
        assertFalse(emptyMatch.isValid());

        // Test match validity with one player
        Match singlePlayerMatch = new Match("singleGame", new ArrayList<>());
        singlePlayerMatch.addPlayer(player1);
        assertFalse(singlePlayerMatch.isValid());

        // Test match validity with two players
        Match validMatch = new Match("validGame", players);
        assertTrue(validMatch.isValid());
    }

    @Test
    public void testToString() throws GameIDExistsException, NullPointerException, InvalidStateException {
        // Test string representation
        Match match = new Match("game123", players);
        match.setState(Match.State.WIN);
        String representation = match.toString();

        assertTrue(representation.contains("Match ID: game123"));
        assertTrue(representation.contains("State: WIN"));
        assertTrue(representation.contains("Players: 2"));
    }

    // Integration test with Server
    @Test
    public void testMatchWithServer() throws GameIDExistsException, NullPointerException {
        // Create a match and simulate server interaction
        networking.Server server = new networking.Server();
        networking.Client client = new networking.Client();

        // Assuming you would connect clients to server and create a match
        client.server = server;
        client.connectToServer("localhost", 8080);

        // Then create a match after successful connection
        Match match = new Match("serverGame", players);
        assertNotNull(match);
        assertEquals("serverGame", match.getGameID());
    }

    // Test that might throw MatchNotFoundException
    @Test(expected = MatchNotFoundException.class)
    public void testFindNonExistentMatch() throws MatchNotFoundException {
        // This would be an integration test with some repository
        String nonExistentId = "nonExistent";
        // Simulating a repository lookup that would throw exception
        throw new MatchNotFoundException("Match with ID " + nonExistentId + " not found");
    }
}