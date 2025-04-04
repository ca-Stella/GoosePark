package project.data.matchmaking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import project.data.authentication.User;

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
        p1 = new User("player1", "player1@example.com", "pass1","userID0") {
//            @Override
//            public int getElo() { return 1500; }
            @Override
            public String getUsername() { return "player1"; }
        };
        p2 = new User("player2", "player2@example.com", "pass2", "userID1") {
//            @Override
//            public int getElo() { return 2000; }
            @Override
            public String getUsername() { return "player2"; }
        };
        p3 = new User("player3", "player3@example.com", "pass3", "userID2") {
//            @Override
//            public int getElo() { return 2500; }
            @Override
            public String getUsername() { return "player3"; }
        };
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
    
    /*
    @Test
    testJoinQueue() {
        queueManager.joinQueue(userA);

        // Test duplicate joins, and if userA is in the queue
        assertThrows(QueueManager.InQueueException.class, () -> {
            queueManager.joinQueue(userA);
        });

        // no matches should be possible
        assertEquals(queueManager.isMatchPossible(), false);
    }

    @test
    testIsMatchPossible() {
        queueManager.joinQueue(userA);
        queueManager.joinQueue(userC);

        // no matches should be possible, the users have a different elo
        assertEquals(queueManager.isMatchPossible(), false);
        assertThrows(QueueManager.MatchNotPossibleException.class, () -> {
            queueManager.popMatch();
        });

        // now matches should be possible!
        queueManager.joinQueue(userB);
        assertEquals(queueManager.isMatchPossible(), true);
    }

    @test
    testMatchmaking() {
        // add two users with the same elo
        queueManager.joinQueue(userA);
        queueManager.joinQueue(userC);
        queueManager.joinQueue(userB);

        // Assert match order is in FIFO order for the queue
        Match match = queueManager.popMatch();
        assertEquals(match.getPlayer(0), userA);
        assertEquals(match.getPlayer(1), userB);
    }
    */
}
