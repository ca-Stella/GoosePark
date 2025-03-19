package project.data.matchmaking;

import project.data.profile.User;
import java.util.ArrayList;

/**
 * ELO-based queue structure for users.
 *
 * @author Spike Mellino
 */
public class QueueManager {
  private ArrayList<User> matchQueue = new ArrayList<>();

  public void joinQueue(User user) throws QueueOverflowException {
    
  }

  public void leaveQueue(User user) {
    
  }

  public Match popMatch() throws MatchNotPossibleException {
    
  }

  public boolean isMatchPossible() {
    
  }
}
