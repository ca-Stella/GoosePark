package project.app.matchmaking;

import javafx.application.Platform;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import project.app.AbstractController;
import project.app.ListeningWindowController;
import project.app.authentication.LogoutButton;
import project.app.games.GameSelectMenuController;
import project.app.games.chess.ChessController;
import project.app.games.connect_four.Connect4Controller;
import project.app.games.tictactoe.TicTacToeController;
import project.app.profile.ProfileButton;
import project.data.authentication.Database;
import project.data.authentication.User;
import project.data.matchmaking.Match;
import project.data.matchmaking.MatchManager;
import project.net.Client;
import javafx.event.ActionEvent;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;
import project.net.Message;
import project.net.MessageType;
import javafx.scene.input.MouseEvent;

import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import java.util.ArrayList;


public class ChallengeController extends ListeningWindowController {
    @FXML private Button backButton;

    @FXML private Pane logoutPane;

    @FXML private AnchorPane profilePane;

    @FXML private TextField searchProfileTextField;
    @FXML private Button challengeButton;

    @FXML private AnchorPane searchResultAnchorPane;
    @FXML private VBox searchResultVBox;
    @FXML private Button logoutButton;
    @FXML private Button profileButton;

    @FXML private Pane waitingPane;
    @FXML private VBox mainVBox;

    private Timer updateTimer = new Timer();

    private MatchManager.GameType gameType;
    private ArrayList<HBox> matchingUserResults;
    private User selectedUser;
    private Timer timeoutTimer = new Timer();
    ArrayList<User> users;

    public ChallengeController(Stage stage, MatchManager.GameType gameType) {
        super(stage, "challenge-player.fxml");
        this.gameType = gameType;
        matchingUserResults = new ArrayList<>();
        updateTimer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                // TODO: if there are no players online, return to the game select menu
                // preferably open a dialog box telling the user this before sending them back
                Platform.runLater(() -> updatePlayerView());
            }
        }, 5000, 10000);
    }

    @Override
    protected void connect() {
        users = Client.getOnlineUsers();
        profileButton = (Button) new ProfileButton(getStage(), Client.getUser()).load();
        profilePane.getChildren().add(profileButton);
        logoutButton = (Button) new LogoutButton(getStage()).load();
        logoutPane.getChildren().add(logoutButton);

        challengeButton.setDisable(true);
        updatePlayerView();
        onSearched(null);
    }

    private void updatePlayerView() {
        users.clear();
        users = Client.getOnlineUsers();
        users.remove(Client.getUser());
    }

    @FXML
    void onSearched(KeyEvent event) {
        // regular expression matching code was adapted from:
        // https://www.w3schools.com/java/java_regex.asp
        matchingUserResults = new ArrayList<>();
        Pattern pattern = Pattern.compile(".*("+searchProfileTextField.getText()+").*", Pattern.CASE_INSENSITIVE);
        for (User user : users) {
            Matcher matcher = pattern.matcher(user.getUsername());
            if (matcher.matches()) {
                // If there is a match, create profile search result
                ChallengeSearchResult res = new ChallengeSearchResult(getStage(), user, gameType, this);
                HBox resHBox = (HBox) res.load();

                // Set click response
                resHBox.setOnMouseReleased(new EventHandler<MouseEvent>() {
                    @Override
                    public void handle(MouseEvent mouseEvent) {
                        // If none have been selected before, designate selected and enable challenge button
                        if (selectedUser == null) {
                            setSelected(res.getUser());
                            challengeButton.setDisable(false);
                        } else {
                            if (res.getUser().equals(selectedUser)) {
                                // If they are cancelling their choice, clear selected and remove style and disable
                                // the challenge button
                                setSelected(null);
                                resHBox.getStyleClass().removeAll("selected-challenge-result");
                                challengeButton.setDisable(true);
                            } else {
                                // Else, clear all selections and then style and set as selected
                                clearAllSelection();
                                resHBox.getStyleClass().add("selected-challenge-result");
                                setSelected(res.getUser());
                            }
                        }
                    }
                });
                matchingUserResults.add(resHBox);
            }
        }
        updateResultPane();
    }


    private void clearAllSelection() {
        for (HBox res : matchingUserResults) {
            res.getStyleClass().removeAll("selected-challenge-result");
            setSelected(null);
        }
    }
    @Override
    public void update(Message message) {
        super.update(message);
        if (message.type == MessageType.MATCH_CREATED) {
            Match match = (Match) message.data;

            if (!match.getPlayers().contains(Client.getUser())) {
                return;
            }
            // TODO: we should probably make sure that the match is the same type as the one they requested but that should be implied like tf
            AbstractController controller;
            switch (gameType) {
                case TIC_TAC_TOE -> controller = new TicTacToeController(getStage(), match);
                case CONNECT4 -> controller = new Connect4Controller(getStage(), match);
                case CHESS -> controller = new ChessController(getStage(), match);
                default -> {
                    return;
                }
            }
            switchWindow(controller);
        }
    }

    private void updateResultPane() {
        searchResultVBox.getChildren().clear();
        for (HBox userResult : matchingUserResults ) {
            searchResultVBox.getChildren().add(userResult);
        }
    }

    @FXML
    void onBack(ActionEvent event) {
        switchWindow(new GameSelectMenuController(getStage()));
    }

    protected void setSelected(User user){
        selectedUser = user;
    }

    @FXML
    void onChallengePressed(){
        if (selectedUser == null){
            return;
        }
        try {
            Client.challengePlayer(new Client.ChallengeRequest(
                    Client.getUser().getUserID(),
                    selectedUser.getUserID(),
                    gameType
            ));

            waitingForResponse();
            System.out.println("Player challenged!");


        } catch (NullPointerException e) {
            System.out.println("Client user is null.");
        }
    }

    public void waitingForResponse() {
        mainVBox.setVisible(false);
        waitingPane.setVisible(true);
        timeoutTimer.schedule(new TimerTask() {
            @Override
            public void run() {
                // TODO: Dialog saying that the challenge request has timed out
                // on dialog close, return the player to the game select screen
                Platform.runLater(() -> switchWindow(new GameSelectMenuController(getStage())));
            }
        }, 15000); // 15 seconds ?
    }



}
