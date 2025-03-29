/**
 * MatchManager
 *
 * This class manages the creation of a match between 2 players
 *
 * @author Mekyah Stephenson
 */
package project.data.matchmaking;
import project.data.authentication.User;

import java.util.ArrayList;

public class MatchManager {
    final int PLAYERS = 2;
    int gameNum = 0; // this filed is a temporary implementation to simulate the behavior of unique game ID's
    ArrayList<Match> activeMatches = new ArrayList<Match>();

    public MatchManager() {
    }


    ArrayList<Match> getActiveMatches(){
        return activeMatches;
    }

    /**
     * @author Hayden Dusyk
     * add a new match to the matches array
     * @param newMatch, the new Match that was started
     */
    public void addMatch(Match newMatch){
        if (newMatch != null) {
            activeMatches.add(newMatch);
        } else throw new NullPointerException("Match cannot be null");
    }

    /**
     * @author Hayden Dusyk
     * Creates a new Match of the given type, between the given players
     * @param gameType the type of games that the new match will be
     * @param player1 one of the player in the new match
     * @param player2 one of the player in the new match
     * @return the gameID of the newly created match
     */
    public String createMatch(String gameType, User player1, User player2) throws Match.GameIDExistsException {
        if ((gameType != null) && (player1 != null) && (player2 != null)) {

            // this serves to simulate the creation of the gameID, as the final program will have to make a call to the
            // server to get the game number that will be combined with the gameType in the same way to make the gameID
            String gameID = gameType + String.valueOf(gameNum);

            ArrayList<User> players = new ArrayList<User>();
            players.add(player1);
            players.add(player2);
            addMatch(new Match(gameID, players));//this error is bc Match.java dose not have the User class properly imported

            // this line simulates the incrimination of the game number.
            gameNum ++;

            return gameID;
        } else throw new NullPointerException("parameters cannot be null");
    }

    /**
     * @author Hayden Dusyk
     * removes an ended match from the matches array
     * @param endedMatch, the match that just ended.
     */
    public void removeMatch(Match endedMatch){
        if (endedMatch != null) {
            // there should probably be an additional check here, to make sure the endedMatch has actually ended and
            // throws an error is the Match is still in progress however there are no methods for me to check this atm
            activeMatches.remove(endedMatch);
        } else throw new NullPointerException("Match cannot be null");
    }

    /**
     * @author Hayden Dusyk
     * removes a Match from the activeMatches array, via gameID
     * @param gameID the gameID of the Match to be removed
     */
    public void removeMatch(String gameID){
        Match tempMatch;
        for (int i = 0; i < activeMatches.size(); i++){
            tempMatch = activeMatches.get(i);
            if(tempMatch.getGameID().equals(gameID)){
                activeMatches.remove(i);
                return;
            }
        }
        throw new RuntimeException("no Match with given gameID, is currently active");
    }
}