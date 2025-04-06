package project.data.authentication;

import project.data.authentication.exceptions.NotLoggedInException;
import project.data.authentication.exceptions.ProfileDataNotFoundException;

public class ViewProfile {

    public ProfileDTO viewOwnProfile(User user) throws NotLoggedInException, ProfileDataNotFoundException {
        if (user == null) {
            throw new ProfileDataNotFoundException("User profile could not be retrieved.");
        }

        if (!user.isLoggedin()) {
            throw new NotLoggedInException("User is not logged in.");
        }

        String username = user.getUsername();
        String email = user.getEmail();
        int wins = user.getWinCount();
        int losses = user.getLossCount();
        int totalGames = wins + losses;
        var elo = user.getElo();
        var history = user.getGameHistory();

        return new ProfileDTO(username, email, totalGames, wins, losses, elo, history);
    }
}