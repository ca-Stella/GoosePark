package project.data.matchmaking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import project.data.authentication.User;
import project.data.matchmaking.Match;

import java.util.ArrayList;

public class MatchTest {
    private User player1;
    private User player2;
    private ArrayList<User> players;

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

        players = new ArrayList<>();
        players.add(player1);
        players.add(player2);
    }

    @Test
    void testConstructor_ValidInput() throws Match.GameIDExistsException {
        Match match = new Match("CHS001", players);

        assertNotNull(match);
        assertEquals("CHS001", match.getGameID());
        assertEquals(Match.State.NOT_STARTED, match.getState());
        assertEquals(2, match.getPlayers().size());
        assertTrue(match.getPlayers().contains(player1));
        assertTrue(match.getPlayers().contains(player2));
    }

    @Test
    void testConstructor_NullGameID() {
        assertThrows(NullPointerException.class, () -> {
            new Match(null, players);
        });
    }

    @Test
    void testConstructor_NullPlayers() {
        assertThrows(NullPointerException.class, () -> {
            new Match("CHS001", null);
        });
    }

    @Test
    void testConstructor_IncorrectPlayerCount() {
        ArrayList<User> incorrectPlayers = new ArrayList<>();
        incorrectPlayers.add(player1);

        assertThrows(IllegalArgumentException.class, () -> {
            new Match("CHS001", incorrectPlayers);
        });
    }

    @Test
    void testGetGameType() throws Match.GameIDExistsException {
        Match chessMatch = new Match("CHS001", players);
        assertEquals("chess", chessMatch.getGameType());

        Match tictactoeMatch = new Match("TTT001", players);
        assertEquals("tictactoe", tictactoeMatch.getGameType());

        Match connect4Match = new Match("CT4001", players);
        assertEquals("connect4", connect4Match.getGameType());

        Match unknownMatch = new Match("XYZ001", players);
        assertEquals("unknown", unknownMatch.getGameType());
    }

    @Test
    void testGetPlayer() throws Match.GameIDExistsException {
        Match match = new Match("CHS001", players);

        assertEquals(player1, match.getPlayer(0));
        assertEquals(player2, match.getPlayer(1));

        assertThrows(IndexOutOfBoundsException.class, () -> {
            match.getPlayer(2);
        });
    }

    @Test
    void testStartMatch() throws Match.GameIDExistsException, Match.InvalidStateException {
        Match match = new Match("CHS001", players);

        assertTrue(match.startMatch());
        assertEquals(Match.State.IN_PROGRESS, match.getState());

        // Cannot start an already started match
        assertThrows(Match.InvalidStateException.class, () -> {
            match.startMatch();
        });
    }

    @Test
    void testCompleteMatch() throws Match.GameIDExistsException, Match.InvalidStateException {
        Match match = new Match("CHS001", players);

        // Must start the match first
        match.startMatch();

        //assertTrue(match.completeMatch(0));
        assertEquals(Match.State.COMPLETE, match.getState());

        // Cannot complete an already completed match
        assertThrows(Match.InvalidStateException.class, () -> {
            //match.completeMatch(0);
        });
    }

    @Test
    void testInvalidStateTransitions() throws Match.GameIDExistsException, Match.InvalidStateException {
        Match match = new Match("CHS001", players); // State initialized to NOT_STARTED

        // Cannot go directly from NOT_STARTED to COMPLETE
        assertThrows(Match.InvalidStateException.class, () -> {
            match.setState(Match.State.COMPLETE);
        });

        // Start the match
        match.startMatch();

        // Force setting state to COMPLETE
        //match.completeMatch(0);

        // Cannot go back to NOT_STARTED
        assertThrows(Match.InvalidStateException.class, () -> {
            match.setState(Match.State.NOT_STARTED);
        });
    }

    @Test
    void testToString() throws Match.GameIDExistsException {
        Match match = new Match("CHS001", players);

        String matchString = match.toString();
        assertTrue(matchString.contains("Match ID: CHS001"));
        assertTrue(matchString.contains("Game Type: chess"));
        assertTrue(matchString.contains("State: NOT_STARTED"));
        assertTrue(matchString.contains("Players: 2"));
        // Failed test because getUsername() is not implemented yet
        assertTrue(matchString.contains("1. " + player1.getUsername()));
        assertTrue(matchString.contains("2. " + player2.getUsername()));
    }

}