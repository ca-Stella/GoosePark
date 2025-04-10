package project.data.matchmaking;

import project.data.authentication.User;
import java.util.ArrayList;

/**
 * QueueManager
 *
 * ELO-based queue structure for users.
 *
 * @author Spike Mellino
 */
public class QueueManager {
  private float TOLERANCE_STEP = 10;
  private ArrayList<User> matchQueue = new ArrayList<>();
  private MatchManager.GameType type;
  private float tolerance = 0;

  /**
   * Public constructor for QueueManager.
   * @param type The game type, for the game that the QueueManager manages.
   */
  public QueueManager(MatchManager.GameType type) {
    this.type = type;
  }

  /*
   * Adds a user to the queue.
   * If the user is already in the queue, <code>joinQueue</code>
   * throws an exception.
   * @param user The user to add to the queue.
   */
  public void joinQueue(User user) throws InQueueException {
    if (!matchQueue.contains(user)) {
      matchQueue.add(user);
    } else {
      throw new InQueueException();
    }
  }

  /*
   * Removes a user from the queue.
   * If the user isn't in the queue, <code>leaveQueue</code>
   * throws an exception.
   * @param user The user to remove from the queue.
   */
  public void leaveQueue(User user) throws NotInQueueException {
    if (matchQueue.contains(user)) {
        matchQueue.remove(user);
    } else {
      throw new NotInQueueException();
    }
  }

  /**
   * Calls popMatch(), and if a MatchNotPossibleException has been reached,
   * increases the tolerance and returns and empty array.
   * NOTE: This method will increase the tolerance if it's called when the queue
   * is empty. Make sure to call it when the queue has at least two users, so it will
   * only increase tolerance when those users have too much of an elo difference.
   * @return A list of users in a match; an empty array if no matches can be made.
   */
  public ArrayList<User> popMatch() {
    try {
      ArrayList<User> match = popMatch(tolerance);
      tolerance = 0;
      return match;
    } catch(MatchNotPossibleException e) {
      tolerance += TOLERANCE_STEP;
      return new ArrayList<User>();
    }
  }
  

  /**
   * Pops two players based on a tolerance level t.
   * It begins by finding two players with the lowest elo difference.
   * If that difference is smaller than t, it pops those players from
   * the queue and creates a match from them.
   * @param t The tolerance level.
   * @return A match--if making a match is possible (given t, and the size of the queue)
   */
  public ArrayList<User> popMatch(float t) throws MatchNotPossibleException {
    ArrayList<User> players = new ArrayList<>();
    
    // SCAN:
    User[] toAdd = scan();
    
    // APPEND:
    if (diff(toAdd[0], toAdd[1]) < t) {
      players.add(toAdd[0]);
      players.add(toAdd[1]);
      try {
        leaveQueue(toAdd[0]);
        leaveQueue(toAdd[1]);
      } catch (NotInQueueException e) {
        System.out.println(e.toString());
      }
    }

    // RETURN:
    if (players.size() >= 2) {
      return players;
    } else {
      throw new MatchNotPossibleException();
    }
  }

  /**
   * Returns true if it is possible to make a match given a tolerance level <it>t</it>.
   * @param t The tolerance level.
   * @return Whether a match is possible.
   */
  public boolean isMatchPossible(float t) {
    for (User u : matchQueue) {
      for (User v : matchQueue) {
        if (u != v && diff(u, v) < t) {
          return true;
        }
      }
    }
    return false;
  }

  /**
   * Returns the number of users in the queue.
   * @return The size of the queue; or, the number of users in it
   */
  public int size() {
    return matchQueue.size();
  }

  
  /**
   * Scans for two players with the lowest elo, and returns them.
   * @return The two players with the lowest difference in elo.
   */
  private User[] scan() throws MatchNotPossibleException {
    // If the number of players is less than 2, return MatchNotPossibleException--there's too few users to do a scan.
    if (size() < 2) {
      throw new MatchNotPossibleException();
    }
    
    // Get two players arbitrarily. They could have the lowest elo--but we'll scan to see if we can find anything lower.
    User p1 = matchQueue.get(0);
    User p2 = matchQueue.get(1);
    
    // Scan for two players with a lower elo.
    for (User u : matchQueue) {
      for (User v : matchQueue) {
        // Calculate difference between elo for u, v and p1, p2
        if (u != v && p1 != null && p2 != null && diff(u, v) < diff(p1, p2)) {
          p1 = u;
          p2 = v;
        }
      }
    }
    
    // Return the users with the lowest elo.
    return new User[] {p1, p2};
  }

  /**
   * Gets the elo difference between two users.
   * @param u1
   * @param u2
   */
  private float diff(User u1, User u2) {
    return Math.abs(u1.getElo(this.type) - u2.getElo(this.type));
  }

  public class NotInQueueException extends Exception {
  }

  public class InQueueException extends Exception {
  }

  public class MatchNotPossibleException extends Exception {
  }
}
