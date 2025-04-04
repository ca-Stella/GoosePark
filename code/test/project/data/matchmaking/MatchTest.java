package project.data.matchmaking;

// import project.data.authentication.GameData;
import project.data.authentication.User;
// import project.data.authentication.UserInformationManager;
import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.Test;
// import org.junit.jupiter.api.DisplayName;
// import org.junit.jupiter.api.Nested;

import java.util.ArrayList;
import java.util.UUID;

// import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for Match.java
 */
class MatchTest {

    // Test users
    private User player1;
    private User player2;
    private ArrayList<User> players;
    private String chessGameID;
    private String tttGameID;
    private String ct4GameID;

    @BeforeEach
    void setUp() {
        // Create test users with unique IDs
        player1 = new TestUser("player1", "player1@example.com", "password", UUID.randomUUID().toString());
        player2 = new TestUser("player2", "player2@example.com", "password", UUID.randomUUID().toString());

        // Create player list
        players = new ArrayList<>();
        players.add(player1);
        players.add(player2);

        // Create game IDs
        chessGameID = "CHS123";
        tttGameID = "TTT456";
        ct4GameID = "CT4789";
    }

    // Helper class to create User objects for testing
    static class TestUser extends User {
        public TestUser(String user, String email, String pass, String userID) {
            super(user, email, pass, userID);
        }
    }


}