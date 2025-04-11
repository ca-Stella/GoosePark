package project.data.authentication;

import javafx.scene.image.Image;

import java.io.Serializable;
import java.util.Objects;

/**
 * Enum that contains the types of profile avatars that the user can have
 */
public enum ProfileAvatar implements Serializable {
    BENT_NECK_GOOSE,
    BENT_NECK_GOOSE_BLUSH,
    BLUSHY,
    GOOSE_GLASSES,
    GOOSE_KNIFE,
    GOOSE_TOKEN_BLUE,
    ANGWY_GOOSE,
    GOTH_GOOSE,
    MUSTACHE_GOOSE,
    SLEEPY_GOOSE,
    SWIMMING_GOOSE;

    private final String filename;

    ProfileAvatar() {
        this(null);
    }

    ProfileAvatar(String filename) {
        if (filename == null) {
            filename = name().toLowerCase() + ".png";
        }
        this.filename = filename;
    }

    public String getFilename() {
        return filename;
    }

    public Image getImage() {
        return new Image(Objects.requireNonNull(getClass().getResourceAsStream("/assets/images/avatars/" + filename)));
    }
}
