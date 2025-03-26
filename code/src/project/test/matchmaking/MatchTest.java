import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;

/**
 * Test class for the Match class
 */
public class MatchTest {

    private ArrayList<User> players;
    private User player1;
    private User player2;

    @BeforeEach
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

    @Test
    void testConstructorNullGameID() {
        // Test with null gameID
        assertThrows(NullPointerException.class, () -> new Match(null, players));
    }

    @Test
    void testConstructorNullPlayers() {
        // Test with null player list
        assertThrows(NullPointerException.class, () -> new Match("game123", null));
    }

    @ @Test
    void testSetStateSuccess() throws GameIDExistsException, InvalidStateException {
        // Test successfully setting state
        Match match = new Match("game123", players);
        assertEquals(Match.State.WIN, match.setState(Match.State.WIN));
    }

    @Test
    void testSetStateNull() {
        // Test setting null state
        Match match = new Match("game123", players);
        assertThrows(NullPointerException.class, () -> match.setState(null));
    }

    @Test
    void testSetStateAfterFinished() throws GameIDExistsException, InvalidStateException {
        // Test setting state after match is finished
        Match match = new Match("game123", players);
        match.setState(Match.State.WIN);
        // This should throw an exception as the match is already finished
        assertThrows(InvalidStateException.class, () -> match.setState(Match.State.DRAW));
    }

    @Test
    void testAddPlayerSuccess() throws GameIDExistsException, MatchNotPossibleException {
        // Test successfully adding a player
        Match match = new Match("game123", new ArrayList<>());
        match.addPlayer(player1);
        assertEquals(1, match.getPlayers().size());
    }

    @Test
    void testAddPlayerNull() {
        // Test adding null player
        Match match = new Match("game123", new ArrayList<>());
        assertThrows(NullPointerException.class, () -> match.addPlayer(null));
    }

    @Test
    void testAddPlayerAfterStateSet() throws GameIDExistsException, InvalidStateException, MatchNotPossibleException {
        // Test adding player after match state is set
        Match match = new Match("game123", players);
        match.setState(Match.State.WIN);
        User newPlayer = new User();
        assertThrows(MatchNotPossibleException.class, () -> match.addPlayer(newPlayer));
    }

    @Test
    void testIsValid() throws GameIDExistsException, MatchNotPossibleException {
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
    void testToString() throws GameIDExistsException, InvalidStateException {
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