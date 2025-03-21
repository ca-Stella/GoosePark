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
    ArrayList<Match> matches = new ArrayList<Match>();

    public MatchManager() {
    }

    String getGameID() {
        return gameID;
    }

    Match[] getMatches() throws MatchNotException {
        return matches;
    }

    /**
     * @author Hayden Dusyk
     * add a new match to the matches array
     * @param newMatch, the new Match that was started
     */
    void newMatchStarted(Match newMatch){
        if (newMatch != null) {
            matches.add(newMatch);
        } else throw new NullPointerException("Match cannot be null");
    }

    /**
     * @author Hayden Dusyk
     * Creates a new Match of the given type, between the given players
     * @param gameType the type of games that the new match will be
     * @param Player1 one of the player in the new match
     * @param Player2 one of the player in the new match
     * @return the gameID of the newly created match
     */
    String createMatch(String gameType, User Player1, User Player2){
        return "";
    }

    /**
     * @author Hayden Dusyk
     * removes an ended match from the matches array
     * @param endedMatch, the match that just ended.
     */
    void removeEndedMatch(Match endedMatch){
        if (endedMatch != null) {
            // there should probly be an additinal check here, to make sure the endedMatch has actully ended and
            // throws an error is the Match is still in progress however there are no methods for me to check this atm
            matches.remove(endedMatch)
        } else throw new NullPointerException("Match cannot be null");
    }
}