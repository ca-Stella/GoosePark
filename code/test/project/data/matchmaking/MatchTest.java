package project.data.matchmaking;

import project.data.authentication.GameData;
import project.data.authentication.RegisterUser;
import project.data.authentication.User;
import project.data.authentication.UserInformationManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test class for Match.java
 * Tests all functionality and edge cases of the Match class
 *
 * @author Yahya Asmara
 */
public class MatchTest {

    // Test users
    private User testUser1;
    private User testUser2;
    private ArrayList<User> validPlayers;
    private String validGameID;

    @BeforeEach
    void setUp() {
        // Create test users
        testUser1 = RegisterUser.registerAccount("user1", "user1@gmail.com", "password");
        testUser2 = RegisterUser.registerAccount("user2", "user2@gmail.com", "password");

        // Set initial Elo ratings for test users
        UserInformationManager.changeElo(testUser1, 1200, MatchManager.GameType.CHESS);
        UserInformationManager.changeElo(testUser2, 1400, MatchManager.GameType.CHESS);
        UserInformationManager.changeElo(testUser1, 1000, MatchManager.GameType.TIC_TAC_TOE);
        UserInformationManager.changeElo(testUser2, 1100, MatchManager.GameType.TIC_TAC_TOE);
        UserInformationManager.changeElo(testUser1, 1300, MatchManager.GameType.CONNECT4);
        UserInformationManager.changeElo(testUser2, 1250, MatchManager.GameType.CONNECT4);

        // Create valid player list
        validPlayers = new ArrayList<>(Arrays.asList(testUser1, testUser2));

        // Valid game ID
        validGameID = "CHS123";
    }

}