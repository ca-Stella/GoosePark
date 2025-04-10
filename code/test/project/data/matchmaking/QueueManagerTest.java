package project.data.matchmaking;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import project.data.authentication.*;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the QueueManager class.
 * @author Spike Mellino
 */
class QueueManagerTest {
    private QueueManager queueManager;

    private User p1;

    private User p2;

    private User p3;


    /**
     * Setup copied partly from MatchManagerTest.
     */
    @BeforeEach
    void setUp() {
        // Create QueueManager
        queueManager = new QueueManager(MatchManager.GameType.CHESS);

        // Set up players
        p1 = Database.readUserFromDBWithEmail("queue_player1@example.com");
        p2 = Database.readUserFromDBWithEmail("queue_player2@example.com");
        p3 = Database.readUserFromDBWithEmail("queue_player3@example.com");
        if (p1 == null) p1 = RegisterUser.registerAccount("player1", "queue_player1@example.com", "pass");
        if (p2 == null) p2 = RegisterUser.registerAccount("player2", "queue_player2@example.com", "pass");
        if (p3 == null) p3 = RegisterUser.registerAccount("player3", "queue_player3@example.com", "pass");

        // Log in players
        LogInUser.login("queue_player1@example.com", "pass");
        LogInUser.login("queue_player2@example.com", "pass");
        LogInUser.login("queue_player3@example.com", "pass");

        // Set elos
        UserInformationManager.changeElo(p1, 1000, MatchManager.GameType.CHESS);
        UserInformationManager.changeElo(p1, 1500, MatchManager.GameType.CHESS);
        UserInformationManager.changeElo(p1, 2000, MatchManager.GameType.CHESS);
    }

    /**
     * Destroys users from the database.
     */
    @AfterEach
    void cleanUp() {
        p1.logOut();
        p2.logOut();
        p3.logOut();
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
        queueManager.joinQueue(p3); // p3 was userA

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
        assertFalse(queueManager.isMatchPossible(1024));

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
