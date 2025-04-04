package project.data.matchmaking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import project.data.authentication.GameData;
import project.data.authentication.User;
import project.data.authentication.UserInformationManager;

import java.util.ArrayList;
import java.util.UUID;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test class for Match.java
 *
 * @author Yahya Asmara
 */
class MatchTest {

    // Test data
    private String validGameID;
    private ArrayList<User> validPlayers;
    private User player1;
    private User player2;
    private Match match;

    /**
     * Set up common test data before each test
     */
    @BeforeEach
    void setUp() {
        // Create valid game ID
        validGameID = "CHS123";

        // Create test users - we're creating minimal test doubles here
        player1 = new TestUser("player1", "player1@example.com", "password1", "user1");
        player2 = new TestUser("player2", "player2@example.com", "password2", "user2");

        // Create valid players list
        validPlayers = new ArrayList<>();
        validPlayers.add(player1);
        validPlayers.add(player2);
    }

    /**
     * Test doubles for User and UserInformationManager to avoid dependencies
     */
    static class TestUser extends User {
        public TestUser(String user, String email, String pass, String userID) {
            super(user, email, pass, userID);
        }
    }

}