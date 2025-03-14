package game_logic;

import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import profile.User;

import java.security.Provider;

/**
 * This class serves as the general GUI that each game will be played on.
 */

public class AbstractGameController {

    protected final String message = "I am limited by the technology of my time, but one day you will figure this out...";
    private User player;
    private User opponent;
    private IGameLogic gameWindow;      //TODO It says IGame in the diagram, let me know if I should change or add smth
    private Provider.Service server;    //TODO I have no idea how to make server so I just added some random service
    private Button playerButton;
    private Button opponentButton;
    private Button forfeitButton;
    private Button sendButton;          //send message Button
    private TextField chatField;

    /**
     * This method is used to get an opponent.
     * @return a user that is going to be the player's opponent.
     */

    public User getOpponent(){
        //TODO CODE IMPLEMENTATION
        //In the diagram it says "ProfileData" which I believe we should have changed before submitting iteration 1
        return null;
    }

    /**
     * This method is used to update chat on the player's and opponent's chatField
     */

    private void updateChat(){
        //TODO CODE IMPLEMENTATION
    }

    /**
     * This method is used by the player to view their opponent's profile in game.
     * @return the profile of their opponent
     */

    private User viewProfile(){
        //TODO CODE IMPLEMENTATION
        //TODO in the diagram, it says that this returns ProfileData which should be updated to UserData or something
        return null;
    }

    /**
     * This method is used to send a message to the opponent.
     * @param message is the string message that is going to be sent to the opponent.
     */

    private void sendMessage(String message){
        //TODO CODE IMPLEMENTATION
    }

    /**
     * This method is used by the player to forfeit the ongoing game.
     */

    private void forfeit(){
        //TODO CODE IMPLEMENTATION
    }

    /**
     * This method is used to end the ongoing game on both the player's and opponent's client.
     */

    private void endGame(){
        //TODO CODE IMPLEMENTATION
    }

    /**
     * This method is used to end the player's turn and enable the opponent to make a move.
     */

    private void switchTurn(){
        //TODO CODE IMPLEMENTATION
    }

}
