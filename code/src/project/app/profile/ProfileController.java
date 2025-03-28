package project.app.profile;

import project.app.AbstractController;
import project.data.authentication.User;

public class ProfileController extends AbstractController {
	private final User user;

	public ProfileController(User user) {
		super("");
		this.user = user;
	}

	// up to the authentication team to fill out ? maybe
}
