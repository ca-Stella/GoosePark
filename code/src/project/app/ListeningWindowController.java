package project.app;

import javafx.stage.Stage;
import project.net.Message;
import project.net.Observer;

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
//		Client.addObserver(this);
	}

	/**
	 * This method should be used instead of starting a new controller manually.
	 * Ensures that this observer is removed from the client
	 * @param controller the controller that you want to start
	 */
	@Override
	protected void switchWindow(AbstractController controller) {
//		Client.removeObserver(this);
		super.switchWindow(controller);
	}

	@Override
	public void update(Message message) {
		// TODO: check for message type
		// maybe we should have a challenge request message? that has who it's from and who it's to and the game type
//		if (!(message instanceof ChallengeRequest request)) {
//			return;
//		}
//		if (!request.target().equals(Client.getUser().getID())) {
//			return;
//		}

		// TODO: create accept request dialog
		// TODO: get response from the dialog
		// TODO: if they accepted tell the match manager to put them and the opponent into a match idk
		// should this also be listening for a match then? idk how match manager works
	}
}
