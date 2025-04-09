package project.data.authentication;

import java.util.ArrayList;
import java.util.HashMap;
import project.data.matchmaking.MatchManager;

public class ProfileDTO {
    public String username;
    public String email;
    public int totalGamesPlayed;
    public int wins;
    public int losses;
    public HashMap<MatchManager.GameType, Integer> ranking;
    public ArrayList<GameData> matchHistory;

    public ProfileDTO(String username, String email,
                      int totalGamesPlayed, int wins, int losses,
                      HashMap<MatchManager.GameType, Integer> ranking,
                      ArrayList<GameData> matchHistory) {
        this.username = username;
        this.email = email;
        this.totalGamesPlayed = totalGamesPlayed;
        this.wins = wins;
        this.losses = losses;
        this.ranking = ranking;
        this.matchHistory = matchHistory;
    }
}
