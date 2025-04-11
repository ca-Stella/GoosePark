package project.data.matchmaking;

import org.junit.jupiter.api.*;
import project.data.authentication.*;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the QueueManager class.
 * @author Spike Mellino
 */
class QueueManagerTest {
    private static QueueManager queueManager;

    private static User p1;

    private static User p2;

    private static User p3;


    /**
     * Setup copied partly from MatchManagerTest.
     */
    @BeforeAll
    static void setUp() {
        // Create QueueManager
        queueManager = new QueueManager(MatchManager.GameType.CHESS);

        // Create test users
        p1 = Database.readUserFromDBWithEmail("player1@gmail.com");
        p2 = Database.readUserFromDBWithEmail("player2@gmail.com");
        p3 = Database.readUserFromDBWithEmail("player3@gmail.com");

        if (p1 == null) {
            p1 = RegisterUser.registerAccount("player01", "player1@gmail.com", "password!123");
        }

        if (p2 == null) {
            p2 = RegisterUser.registerAccount("player02", "player2@gmail.com", "password!123");
        }

        if (p3 == null) {
            p3 = RegisterUser.registerAccount("player03", "player3@gmail.com", "password!123");
        }

        // Log in players
        p1 = LogInUser.login("player1@gmail.com", "password!123");
        p2 = LogInUser.login("player2@gmail.com", "password!123");
        p3 = LogInUser.login("player3@gmail.com", "password!123");

        // Set elos
        UserInformationManager.changeElo(p1, 1000, MatchManager.GameType.CHESS);
        UserInformationManager.changeElo(p2, 1500, MatchManager.GameType.CHESS);
        UserInformationManager.changeElo(p3, 2000, MatchManager.GameType.CHESS);
    }

    /**
     * Destroys users from the database.
     */
    @AfterAll
    static void cleanUp() {
        p1.logOut();
        p2.logOut();
        p3.logOut();
    }

    /**
     * Recreates the QueueManager
     */
    @BeforeEach
    void createQueue() {
        queueManager = new QueueManager(MatchManager.GameType.CHESS);
    }

    /**
     * Ensures that having a player leave an empty queue yields
     * an exception.
     */
    @Test
    void testVoidQueue() {
        assertThrows(QueueManager.NotInQueueException.class, () -> {
            queueManager.leaveQueue(p1);
        });
    }

    /**
     * Ensures that:
     * --- 1. Having a player leave a queue with other players in it,
     *     of which they are not in, will return an error
     * --- 2. Having a player leave a queue they were in actually causes
     *     them to leave.
     */
    @Test
    void testLeaveQueue() throws QueueManager.NotInQueueException, QueueManager.InQueueException {
        queueManager.joinQueue(p1); // p1 was userA

        // Test if p2 leaving causes an error
        assertThrows(QueueManager.NotInQueueException.class, () -> {
            queueManager.leaveQueue(p2);
        });

        // Make p1 leave twice--see if the second time causes a NotInQueueException
        queueManager.leaveQueue(p1);
        assertThrows(QueueManager.NotInQueueException.class, () -> {
            queueManager.leaveQueue(p1);
        });
    }
    
    /**
     * Tests if joinQueue enqueues a user, and that duplicate joins are not possible.
     */
    @Test
    void testJoinQueue() throws QueueManager.InQueueException {
        queueManager.joinQueue(p1);

        // Test duplicate joins, and if p1 is in the queue
        assertThrows(QueueManager.InQueueException.class, () -> {
            queueManager.joinQueue(p1);
        });

        // no matches should be possible
        assertFalse(queueManager.isMatchPossible(1000));
    }

    /**
     * Test the isMatchPossible function, and QueueManager.popMatch returning
     * exceptions when a match is not possible.
     */
    @Test
    void testIsMatchPossible() throws QueueManager.InQueueException {
        queueManager.joinQueue(p1);
        queueManager.joinQueue(p3);

        // no matches should be possible, the users have too much of different elo
        assertFalse(queueManager.isMatchPossible(512));
        assertThrows(QueueManager.MatchNotPossibleException.class, () -> {
            queueManager.popMatch(512);
        });

        // But this *should* be possible, if we increase our tolerance level...
        assertTrue(queueManager.isMatchPossible(1024));

        // Now matches should be possible (with our earlier tolerance level)!
        queueManager.joinQueue(p2);
        assertTrue(queueManager.isMatchPossible(512));
    }


    /**
     * Tests to make sure popMatch() returns two users, with the right tolerance level.
     */
    @Test
    void testMatchmaking() throws QueueManager.InQueueException, QueueManager.MatchNotPossibleException {
        // add two users with the same elo
        queueManager.joinQueue(p1);
        queueManager.joinQueue(p2);
        queueManager.joinQueue(p3);

        // Assert match order is in FIFO order for the queue
        ArrayList<User> match = queueManager.popMatch(512);
        assertEquals(match.get(0), p1);
        assertEquals(match.get(1), p2);
    }

}
