/**
 * MatchManager
 *
 * This class manages the creation of a match between 2 players
 *
 * @author Mekyah Stephenson
 */

import java.util.ArrayList

public class MatchManager {
    const int PLAYERS = 2;
    String gameID;
    ArrayList<Match> matches = new ArrayList<Match>();
    QueueManager queue = new QueueManager();

    public MatchManager(String gameID) {
        this.gameID = gameID;
    }

    String getGameID() {
        return gameID;
    }

    void queueUser(User user) throws QueueOverflowException {
        queue.joinQueue(user)
    }

    Match[] getMatches() throws MatchNotException {
        return matches;
    }
}