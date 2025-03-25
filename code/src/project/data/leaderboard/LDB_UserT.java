package project.data.leaderboard;

public class LDB_UserT {

    // Basic properties required for testing elo
    String username;
    int CHE_elo;
    int CT4_elo;
    int TTT_elo;

    // Constructor is used
    public LDB_UserT(int CHE_elo, int CT4_elo, int TTT_elo) {
        this.CHE_elo = CHE_elo;
        this.CT4_elo = CT4_elo;
        this.TTT_elo = TTT_elo;
    }

    public String getUsername() {
        return username;
    }

    public int getCHE_elo() {
        return CHE_elo;
    }

    public int getCT4_elo() {
        return CT4_elo;
    }

    public int getTTT_elo() {
        return TTT_elo;
    }

    public void setCHE_elo(int elo) {
        this.CHE_elo = elo;
    }

    public void setCT4_elo(int elo) {
        this.CT4_elo = elo;
    }

    public void setTTT_elo(int elo) {
        this.TTT_elo = elo;
    }


}
