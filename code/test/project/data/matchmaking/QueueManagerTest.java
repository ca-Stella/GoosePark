package project.data.matchmaking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import project.data.matchmaking.QueueManager;
import project.data.authentication.User;

class QueueManagerTest {
    /*
    private final queueManager = new QueueManager();

    // I'm not sure how users work since we didn't implement
    // them yet.Feel free to update this stub once we've sorted that out. - Spike
    private final userA = new User("user A","user A email",0,null);

    private final userA = new User("user B","user B email",0,null);

    private final userC = new User("user C","user C email",5,null);

    @Test
    testVoidQueue() {
        assertThrows(QueueManager.NotInQueueException.class, () -> {
            queueManager.leaveQueue(userA);
        });
    }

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
