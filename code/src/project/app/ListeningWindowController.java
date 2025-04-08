package project.app;

import javafx.stage.Stage;
import project.app.matchmaking.AcceptChallengeDialog;
import project.app.matchmaking.ChallengePlayerController;
import project.data.authentication.Database;
import project.data.matchmaking.MatchManager;
import project.net.Client;
import project.net.Message;
import project.net.MessageType;
import project.net.Observer;

import java.util.Optional;

/**
 * ListeningWindowController
 *
 * This class should be inherited by controller that will control an entire window.
 * Mainly for the purpose of listening for challenge requests.
 *
 * @author Fred Dilger
 */
public abstract class ListeningWindowController extends AbstractController implements Observer {
	public ListeningWindowController(Stage stage, String fxmlPath) {
		this(stage, fxmlPath, null);
	}

	public ListeningWindowController(Stage stage, String fxmlPath, Class<? extends AbstractController> controllerClass) {
		super(stage, fxmlPath, controllerClass);
		Client.addObserver(this);
	}

	/**
	 * This method should be used instead of starting a new controller manually.
	 * Ensures that this observer is removed from the client
	 * @param controller the controller that you want to start
	 */
	@Override
	protected void switchWindow(AbstractController controller) {
		Client.removeObserver(this);
		super.switchWindow(controller);
	}

	/**
	 * Listens for a CHALLENGE_PLAYER request which will bring up a dialog to accept or decline.
	 * Can be overrided to accept different message types.
	 * If it needs to be overrided but also accept challenge request, put 'super.update(message)' at the start of
	 * this method
	 * @param message The broadcasted message from the server
	 */
	@Override
	public void update(Message message) {
		if (message.type == MessageType.CHALLENGE_PLAYER) {
			Client.ChallengeRequest request = (Client.ChallengeRequest) message.data;

			// check that this user is the target of the request
			if (!request.targetID().equals(Client.getUser().getUserID())) {
				return;
			}

			try {
				AbstractDialog<Boolean> challengeRequestDialog = new AcceptChallengeDialog(getStage(),
						Database.readUserFromDBWithUID(request.senderID()), request.gameType());

				Optional<Boolean> response = challengeRequestDialog.showAndWait();

				if (response.isPresent() && response.get() == Boolean.TRUE) { // TODO: if they accepted tell the match manager to put them and the opponent into a match idk
					System.out.println("Challenge accepted");

					ChallengePlayerController controller = new ChallengePlayerController(getStage(), request.gameType());
					controller.waitingForResponse();
					switchWindow(controller);
				}
			} catch (Exception e) {
				System.out.println(e);
			}
		}
	}
}
