package project.app;

import javafx.stage.Stage;
import project.app.matchmaking.AcceptChallengeDialog;
import project.app.matchmaking.ChallengeController;
import project.net.Client;
import project.net.Message;
import project.net.MessageType;
import project.net.Observer;

import java.io.IOException;
import java.util.ArrayList;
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
	private final ArrayList<AcceptChallengeDialog> challengeRequestDialogs = new ArrayList<>();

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
			// If someone is already sending a request, they shouldn't be able to send another.
			for (AcceptChallengeDialog existingRequest : challengeRequestDialogs) {
				if (existingRequest.getOpponentID().equals(request.senderID())){
					return;
				}
			}
			AcceptChallengeDialog challengeRequest = new AcceptChallengeDialog(getStage(),
					request.senderID(), request.gameType());

			challengeRequestDialogs.add(challengeRequest);

			challengeRequest.showAndWait().ifPresent(response -> {
				if (response) {
					for (AcceptChallengeDialog fortnite : challengeRequestDialogs) {
						fortnite.close();
					}
					challengeRequestDialogs.clear();

					System.out.println("Challenge accepted");
					ChallengeController controller = new ChallengeController(getStage(), request.gameType());
					switchWindow(controller);
					controller.waitingForResponse();
					Client.requestMatch(request);
				} else {
					System.out.println("Challenge rejected");
				}
			});
		} else if (message.type == MessageType.CANCEL_CHALLENGE_REQUEST){
			Client.ChallengeRequest challengeRequest = (Client.ChallengeRequest) message.data;

			for (AcceptChallengeDialog request : challengeRequestDialogs){
				if (request.getOpponentID().equals(challengeRequest.senderID())){
					request.close();
					challengeRequestDialogs.remove(request);
					break;
				}
			}
		}
	}
}
