package project.data.games.chess;
import javafx.geometry.Pos;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class PiecePromotionDialog extends Dialog<PieceType> {
    private static final Image WHITE_QUEEN = new Image(PiecePromotionDialog.class.getResource("/assets/chess/whiteQueen.png").toExternalForm());
    private static final Image WHITE_ROOK  = new Image(PiecePromotionDialog.class.getResource("/assets/chess/whiteRook.png").toExternalForm());
    private static final Image WHITE_BISHOP= new Image(PiecePromotionDialog.class.getResource("/assets/chess/whiteBishop.png").toExternalForm());
    private static final Image WHITE_KNIGHT= new Image(PiecePromotionDialog.class.getResource("/assets/chess/whiteKnight.png").toExternalForm());

    private static final Image BLACK_QUEEN = new Image(PiecePromotionDialog.class.getResource("/assets/chess/blackQueen.png").toExternalForm());
    private static final Image BLACK_ROOK  = new Image(PiecePromotionDialog.class.getResource("/assets/chess/blackRook.png").toExternalForm());
    private static final Image BLACK_BISHOP= new Image(PiecePromotionDialog.class.getResource("/assets/chess/blackBishop.png").toExternalForm());
    private static final Image BLACK_KNIGHT= new Image(PiecePromotionDialog.class.getResource("/assets/chess/blackKnight.png").toExternalForm());

    /**
     * Creates a dialog prompting the user to choose a piece for pawn promotion.
     *
     * @param isWhite whether we are promoting a white pawn or black pawn
     */
    public PiecePromotionDialog(boolean isWhite) {
        setTitle("Pawn Promotion");
        setHeaderText("Choose a piece for promotion:");
        // Remove default buttons, since we'll handle clicks ourselves
        getDialogPane().getButtonTypes().clear();

        // Build a horizontal box to hold the piece options
        HBox hBox = new HBox(20);
        hBox.setAlignment(Pos.CENTER);

        // Add each piece option (queen, rook, bishop, knight)
        hBox.getChildren().addAll(
                createPieceOption(isWhite ? WHITE_QUEEN : BLACK_QUEEN, "Queen",  PieceType.QUEEN),
                createPieceOption(isWhite ? WHITE_ROOK  : BLACK_ROOK,  "Rook",   PieceType.ROOK),
                createPieceOption(isWhite ? WHITE_BISHOP: BLACK_BISHOP,"Bishop", PieceType.BISHOP),
                createPieceOption(isWhite ? WHITE_KNIGHT: BLACK_KNIGHT,"Knight", PieceType.KNIGHT)
        );

        getDialogPane().setContent(hBox);
    }

    /**
     * Helper method to create a clickable VBox containing an ImageView + Label.
     * Clicking on this VBox sets the dialog's result to the given PieceType and closes the dialog.
     */
    private VBox createPieceOption(Image pieceImg, String pieceName, PieceType type) {
        ImageView imageView = new ImageView(pieceImg);
        imageView.setFitWidth(60);
        imageView.setFitHeight(60);

        Label label = new Label(pieceName);

        VBox vBox = new VBox(5, imageView, label);
        vBox.setAlignment(Pos.CENTER);

        vBox.setOnMouseClicked(e -> {
            setResult(type);
            close(); // close the dialog
        });

        return vBox;
    }

}
