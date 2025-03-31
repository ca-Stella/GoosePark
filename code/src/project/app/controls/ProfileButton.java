package project.app.controls;

import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import project.data.authentication.User;

import java.io.InputStream;

public class ProfileButton extends Button {
	private ImageView profileImageView = new ImageView();

	public ProfileButton(User user) {
		super(user.getUsername());
//		String imagePath = String.format("/profile/%s.png", user.getUsername());
		InputStream is = getClass().getResourceAsStream("path_to_image.png");
		if (is != null) {
			profileImageView.setImage(new Image(is));
		} else {
			profileImageView.setImage(null);
		}
	}
}
