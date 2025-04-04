package project.data.matchmaking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import project.data.authentication.User;
import project.data.authentication.RegisterUser;
import project.data.authentication.LoginUser;
import project.data.authentication.UserInformationManager;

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
        p1 = RegisterUser.registerAccount("player1", "player1@example.com", "pass");
        p2 = RegisterUser.registerAccount("player2", "player2@example.com", "pass");
        p3 = RegisterUser.registerAccount("player3", "player3@example.com", "pass");

        // Log in players
        LoginUser.login("player1@example.com", "pass");
        LoginUser.login("player2@example.com", "pass");
        LoginUser.login("player3@example.com", "pass");

        // Set elos
        UserInformationManager.changeElo(p1, 1000, MatchManager.GameType.CHESS);
        UserInformationManager.changeElo(p1, 1500, MatchManager.GameType.CHESS);
        UserInformationManager.changeElo(p1, 2000, MatchManager.GameType.CHESS);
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
     *     of which they are not in, will return an an error
     * --- 2. Having a player leave a queue they were in actually causes
     *     them to leave.
     */
    @Test
    void testLeaveQueue() throws QueueManager.NotInQueueException, QueueManager.InQueueException {
        queueManager.joinQueue(p3); // p3 was usera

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
    testJoinQueue() {
        queueManager.joinQueue(userA);

        // Test duplicate joins, and if userA is in the queue
        assertThrows(QueueManager.InQueueException.class, () -> {
            queueManager.joinQueue(userA);
        });

        // no matches should be possible
        assertEquals(queueManager.isMatchPossible(1000), false);
    }

    /**
     * Test the isMatchPossible function, and QueueManager.popMatch returning
     * exceptions when a match is not possible.
     */
    @test
    testIsMatchPossible() {
        queueManager.joinQueue(userA);
        queueManager.joinQueue(userC);

        // no matches should be possible, the users have too much of different elo
        assertEquals(queueManager.isMatchPossible(512), false);
        assertThrows(QueueManager.MatchNotPossibleException.class, () -> {
            queueManager.popMatch(512);
        });

        // But this *should* be possible, if we increase our tolerance level...
        assertEquals(queueManager.isMatchPossible(1024), false);

        // Now matches should be possible (with our earlier tolerance level)!
        queueManager.joinQueue(userB);
        assertEquals(queueManager.isMatchPossible(512), true);
    }


    /**
     * Tests to make sure popMatch() returns two users, with the right tolerance level.
     */
    @test
    testMatchmaking() {
        // add two users with the same elo
        queueManager.joinQueue(userA);
        queueManager.joinQueue(userC);
        queueManager.joinQueue(userB);

        // Assert match order is in FIFO order for the queue
        ArrayList<User> match = queueManager.popMatch(512);
        assertEquals(match.get(0), userA);
        assertEquals(match.get(1), userB);
    }

}
