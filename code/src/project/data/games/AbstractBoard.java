package project.data.games;

/**
 * This is the abstract class for Board and this is going to be used for all the games.
 * Each game will make a unique board by extending this and executing their own unique board styles.
 */

public abstract class AbstractBoard {

    //TODO is this it for AbstractBoard? I added getters and setters because the attributes are private.
    // but there should be more to it.
    // Less things

    protected boolean isValidMove(){
        //TODO
        return true;
    }

}