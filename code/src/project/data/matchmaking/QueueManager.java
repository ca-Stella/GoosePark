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
  private ArrayList<User> matchQueue = new ArrayList<>();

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
  

  /*
   * Pops two players from a match based on a tolerance level t.
   * It begins by finding two players with the lowest elo difference.
   * If that difference is smaller than t, it pops those players from
   * the queue and creates a match from them.
   * @param t The tolerance level.
   * @return A match--if making a match is possible (given t, and the size of the queue)
   */
  public Match popMatch(float t) throws MatchNotPossibleException, Match.GameIDExistsException {
    User p1 = null;
    User p2 = null;
    for (User u : matchQueue) {
      for (User v : matchQueue) {
        // Calculate difference between elo for u, v and p1, p2
        float uvElo = Math.abs(u.getElo() - v.getElo());
        float p12Elo = Math.abs(p1.getElo() - p2.getElo());
        if (u != v && p1 != null && p2 != null && uvElo < p12Elo) {
          p1 = u;
          p2 = v;
        }
      }
    }
    if (p1 != null && p2 != null && Math.abs(p1.getElo() - p2.getElo()) < t) {
      ArrayList<User> players = new ArrayList<>(); // TODO store players arraylist instead of p1, p2?
                                                   // depends if we wanna make a match
      players.add(p1);
      players.add(p2);
      return new Match("", players); // TODO: pass game id?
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
        float uvElo = Math.abs(u.getElo() - v.getElo());
        if (uvElo < t) {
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

  private class NotInQueueException extends Exception {
  }

  private class InQueueException extends Exception {
  }

  private class MatchNotPossibleException extends Exception {
  }
}
