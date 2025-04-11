package project.data.games.connect_four;
import javafx.application.Platform;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import org.junit.jupiter.api.*;
import javafx.scene.layout.GridPane;
import javafx.scene.image.ImageView;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;



public class Connect4BoardTest {

    private Connect4Board board;
    ChipType green = ChipType.GREEN;
    ChipType red = ChipType.RED;
    ChipType grav = ChipType.GRAVITY;
    ChipType bomb = ChipType.BOMB;
    ChipType none = ChipType.NONE;

    @BeforeEach
    public void setUp(){
        try {
            Platform.startup(() -> {});
        } catch (IllegalStateException e) {
            // already initialized, ignore
        }
        this.board = new Connect4Board();
        board.setGridPane(new GridPane());
        board.setBoardImgView(new ImageView());


        board.setTesting(true);
    }

    @AfterEach
    public void tearDown(){
        board = null;
    }


    @Test
    void applyGravToColumn_OnlyGravChipNoMovement(){
        board.setTile(4,6, grav, true);
        board.applyGravityToColumn(6);
        assertEquals(grav, board.getTile(4, 6).getChip());
    }

    @Test
    void applyGravToColumn_MovesChipsDownNoGrav(){
        board.setTile(2,1, green, true);
        board.setTile(3,1, green, true);
        board.setTile(4,1, green, true);
        board.setTile(5,1, green, true);

        board.applyGravityToColumn(1);

        assertEquals(none, board.getTile(2, 1).getChip());
        assertEquals(green, board.getTile(3, 1).getChip());
        assertEquals(green, board.getTile(4, 1).getChip());
        assertEquals(green, board.getTile(5, 1).getChip());
        assertEquals(green, board.getTile(6, 1).getChip());
    }
    @Test
    void applyGravToColumn_GravChipWithChipAboveIt(){
        board.setTile(1,5, green, true);
        board.setTile(2,5, grav, true);
        board.setTile(4,5, green, true);

        board.applyGravityToColumn(5);

        assertEquals(green, board.getTile(1, 5).getChip());
        assertEquals(grav, board.getTile(2, 5).getChip());
        assertEquals(green, board.getTile(6, 5).getChip());
    }

    @Test
    void applyGravToColumn_MultipleGravChips(){
        board.setTile(3, 4, grav, true);
        board.setTile(4, 4, green, true);
        board.setTile(5, 4, grav, true);
        board.setTile(0, 4, red, true);

        board.applyGravityToColumn(4);

        assertEquals(grav, board.getTile(5, 4).getChip());
        assertEquals(red, board.getTile(2, 4).getChip());
        assertEquals(grav, board.getTile(3, 4).getChip());
        assertEquals(green, board.getTile(4, 4).getChip());
    }

    @Test
    void applyGravToColumn_EmptyColumn(){
        board.applyGravityToColumn(0);
        for (int row = 0; row < 7; row++){
            assertEquals(none, board.getTile(row, 0).getChip());
        }
    }

    @Test
    void triggerBomb_RemoveAllSurroundingChip8Total(){
        board.setTile(6, 2, green, true);
        board.setTile(5, 2, green, true);
        board.setTile(4, 2, green, true);
        board.setTile(6, 3, green, true);
        board.setTile(5, 4, green, true);
        board.setTile(4, 4, green, true);
        board.setTile(6, 4, green, true);
        board.setTile(5, 3, bomb, true);

        board.triggerBomb(5,3, true);

        assertEquals(bomb, board.getTile(6, 3).getChip());

        for (int row = 4; row < 7; row++){
            for (int col = 2; col < 3; col++){
                assertEquals(none, board.getTile(row, col).getChip());
            }

        }
        for (int row = 4; row < 7; row++){
            for (int col = 4; col < 5; col++){
                assertEquals(none, board.getTile(row, col).getChip());
            }
        }
        assertEquals(none, board.getTile(5, 3).getChip());
    }

    @Test
    void triggerBomb_NoChipsToRemove(){
        board.setTile(6, 3, bomb, true);
        board.triggerBomb(6, 3, true);

        for (int row = 0; row < 7; row++){
            for (int col = 0; col < 3; col++){
                assertEquals(none, board.getTile(row, col).getChip());
            }
        }
        for (int row = 0; row < 6; row++){
            for (int col = 3; col < 4; col++){
                assertEquals(none, board.getTile(row, col).getChip());
            }
        }
        assertEquals(bomb, board.getTile(6, 3).getChip());

        for (int row = 0; row < 7; row++){
            for (int col = 4; col < 7; col++){
                assertEquals(none, board.getTile(row, col).getChip());
            }
        }
    }

    @Test
    void triggerBomb_RemovesGravityChip_ChipsAboveFallDown() {
        board.setTile(6, 1, green, true);
        board.setTile(5, 1, bomb, true);
        board.setTile(4, 2, grav, true);
        board.setTile(3, 2, green, true);
        board.setTile(2, 2, green, true);
        board.setTile(1, 2, green, true);
        board.setTile(1, 0, grav, true);

        board.triggerBomb(5, 1, true);

        assertEquals(grav, board.getTile(1, 0).getChip());
        assertEquals(bomb, board.getTile(6, 1).getChip());
        assertEquals(green, board.getTile(5, 2).getChip());
        assertEquals(green, board.getTile(5, 2).getChip());
        assertEquals(green, board.getTile(4, 2).getChip());
        assertEquals(none, board.getTile(3, 2).getChip());
        assertEquals(none, board.getTile(2, 2).getChip());
        assertEquals(none, board.getTile(1, 2).getChip());
        assertEquals(none, board.getTile(1, 5).getChip());

    }


    @Test
    void triggerSpecialChip_triggersOnPlacedBomb() {
        board.setTile(4, 2, green, true);
        board.setTile(5, 3, bomb, true);
        board.setTile(4, 4, green, true);
        board.setTile(6, 3, bomb, true);

        board.triggerSpecialChip(5, 3, bomb, true);

        for (int row = 0; row < 7; row++){
            for (int col = 2; col < 3; col++){
                assertEquals(none, board.getTile(row, col).getChip());
            }
        }

        for (int row = 0; row < 6; row++){
            for (int col = 3; col < 4; col++){
                assertEquals(none, board.getTile(row, col).getChip());
            }
        }
        assertEquals(bomb, board.getTile(6, 3).getChip());

        for (int row = 0; row < 7; row++){
            for (int col = 4; col < 5; col++){
                assertEquals(none, board.getTile(row, col).getChip());
            }
        }
    }

    @Test
    void isColumnFull_TRUE(){
        board.setTile(0, 0, green, true);
        assertTrue(board.isColumnFull(0));
    }
    @Test
    void isColumnFull_False(){
        board.setTile(5, 6, grav, true);
        assertFalse(board.isColumnFull(6));
    }

    @Test
    void placeGravChip_ValidPlacement(){
        board.placeGravityChip(3, 3, true,null);
        assertEquals(ChipType.GRAVITY, board.getTile(3,3).getChip());
    }
    @Test
    void placeGravChip_OnTileWithChipAlreadyPlaced(){
        board.setTile(0, 0, ChipType.GREEN, true);

        board.placeGravityChip(0, 0, true,null);
        assertEquals(ChipType.GREEN, board.getTile(0,0).getChip());
    }
    @Test
    void placeGravChip_WorksOnHollow(){
        board.setTile(4, 5, ChipType.HOLLOW, true);
        board.placeGravityChip(4, 5, true,null);

        assertEquals(ChipType.GRAVITY, board.getTile(4,5).getChip());
    }
    @Test
    void testPlaceGravityChip_RecordsClickCoordinates() {
        board.placeGravityChip(6, 2, true,null);
        assertEquals(6, board.getClk_row());
        assertEquals(2, board.getClk_col());
    }

    @Test
    void testPlaceGravityChip_SetsLastMoveToGravityChip() {
        board.placeGravityChip(0, 3, true,null);
        String move = board.packedMove();

        assertEquals("GRAVITY_CHIP,0,3", move);
    }

    @Test
    void dropPiece_placesRegularChipAtBottom() {
        board.dropPiece(3, green, true,null);
        assertEquals(green, board.getTile(6, 3).getChip());
    }
    @Test
    void dropPiece_stacksAboveOtherChip() {
        board.dropPiece(3, green, true,null);
        board.dropPiece(3, red, true,null);

        assertEquals(green, board.getTile(6, 3).getChip());
        assertEquals(red, board.getTile(5, 3).getChip());
    }
    @Test
    void dropPiece_FullColumn() {
        for (int row = 0; row < 7; row++) {
            board.setTile(row, 4, green, true);
        }

        board.dropPiece(4, red, true,null);

        assertEquals(green, board.getTile(0, 4).getChip());
    }

    @Test
    void dropPiece_ignoresGravityChip() {
        board.dropPiece(5, grav, true,null);
        assertEquals(none, board.getTile(6, 5).getChip());
    }

    @Test
    void dropPiece_landsOnTopOfGravityChip() {
        board.setTile(4, 1, grav, true);

        board.dropPiece(1, green, true,null);

        assertEquals(green, board.getTile(3, 1).getChip());
        assertEquals(grav, board.getTile(4, 1).getChip());
    }


    @Test
    void getDropRow_WithGravityChip(){
        board.setTile(4,2, ChipType.GRAVITY, true);
        int dropRow = board.getDropRow(2);
        //chip should go above grav chip
        assertEquals(3, dropRow);
    }

    @Test
    void getDropRow_placesAboveTopmostGravityChip() {
        board.setTile(6, 2, ChipType.GRAVITY, true);
        board.setTile(4, 2, ChipType.GRAVITY, true);
        board.setTile(3, 2, ChipType.NONE, true);
        board.setTile(2, 2, ChipType.NONE, true);

        int dropRow = board.getDropRow(2);
        assertEquals(3, dropRow);
    }


    @Test
    void getDropRow_NoGravityChip(){
        board.setTile(6,3, ChipType.NONE, true);
        int row = board.getDropRow(3);
        assertEquals(6, row);
    }

    @Test
    void getDropRow_GravityChipRow0(){
        board.setTile(0,0, ChipType.GRAVITY, true);
        int row = board.getDropRow(0);
        assertEquals(-1, row);
    }

    @Test
    void getDropRow_GravityChipWithMoreChipsAbove(){
        board.setTile(5,5, ChipType.GRAVITY, true);
        board.setTile(4,5, ChipType.GREEN, true);
        board.setTile(3,5, ChipType.GREEN, true);
        int row = board.getDropRow(5);
        assertEquals(2, row);
    }

    @Test
    void getDropRow_FullCol(){
        board.setTile(0,1, ChipType.GREEN, true);
        board.setTile(1,1, ChipType.GREEN, true);
        board.setTile(2,1, ChipType.GREEN, true);
        board.setTile(3,1, ChipType.GREEN, true);
        board.setTile(4,1, ChipType.GREEN, true);
        board.setTile(5,1, ChipType.GREEN, true);
        board.setTile(6,1, ChipType.GREEN, true);
        int row = board.getDropRow(1);
        assertEquals(-1, row);
    }

    @Test
    void spinLeftTest1(){
        board.setTile(3,0, green, true);
        board.setTile(4,0, red, false);
        board.setTile(5,0, green, true);
        board.setTile(6,0, red, false);

        board.rotateBoardClockwise(270);

        assertEquals(true,board.getTile(6,3).getPlayer());
        assertEquals(false,board.getTile(6,4).getPlayer());
        assertEquals(true,board.getTile(6,5).getPlayer());
        assertEquals(false,board.getTile(6,6).getPlayer());

    }

    @Test
    void spinRight(){
        board.setTile(3,0, green, true);
        board.setTile(4,0, red, false);
        board.setTile(5,0, green, true);
        board.setTile(6,0, red, false);

        board.rotateBoardClockwise(90);

        assertFalse(board.getTile(6,0).getPlayer());
        assertTrue(board.getTile(6,1).getPlayer());
        assertFalse(board.getTile(6,2).getPlayer());
        assertTrue(board.getTile(6,3).getPlayer());
    }

    @Test
    void spinUp(){
        board.setTile(6,0, green, true);
        board.setTile(6,1, red, false);
        board.setTile(6,2, green, true);
        board.setTile(6,3, red, false);

        board.rotateBoardClockwise(180);

        assertFalse(board.getTile(6,3).getPlayer());
        assertTrue(board.getTile(6,4).getPlayer());
        assertFalse(board.getTile(6,5).getPlayer());
        assertTrue(board.getTile(6,6).getPlayer());
    }

    @Test
    void spinNo(){
        board.setTile(3,0,green,true);
        board.setTile(4,0,red,false);
        board.setTile(5,0,green,true);
        board.setTile(6,0,red,false);

        board.rotateBoardClockwise(0);

        assertTrue(board.getTile(3,0).getPlayer());
        assertFalse(board.getTile(4,0).getPlayer());
        assertTrue(board.getTile(5,0).getPlayer());
        assertFalse(board.getTile(6,0).getPlayer());
    }

    @Test
    void spinInvalid(){
        board.setTile(3,0,green,true);
        board.setTile(4,0,red,false);
        board.setTile(5,0,green,true);
        board.setTile(6,0,red,false);

        assertThrows(IllegalArgumentException.class, () -> board.rotateBoardClockwise(45));
    }

    @Test
    void spinLeftWithNegative(){
        board.setTile(3,0, green, true);
        board.setTile(4,0, red, false);
        board.setTile(5,0, green, true);
        board.setTile(6,0, red, false);

        board.rotateBoardClockwise(-90);

        assertEquals(true,board.getTile(6,3).getPlayer());
        assertEquals(false,board.getTile(6,4).getPlayer());
        assertEquals(true,board.getTile(6,5).getPlayer());
        assertEquals(false,board.getTile(6,6).getPlayer());

    }

    @Test
    void playerPerTile(){
        board.setTile(0,0,ChipType.GREEN,true);
        board.setTile(0,1, ChipType.RED, false);

        String string = " --TRUE--  --FALSE-  --NULL--  --NULL--  --NULL--  --NULL--  --NULL-- \n" +
                " --NULL--  --NULL--  --NULL--  --NULL--  --NULL--  --NULL--  --NULL-- \n" +
                " --NULL--  --NULL--  --NULL--  --NULL--  --NULL--  --NULL--  --NULL-- \n" +
                " --NULL--  --NULL--  --NULL--  --NULL--  --NULL--  --NULL--  --NULL-- \n" +
                " --NULL--  --NULL--  --NULL--  --NULL--  --NULL--  --NULL--  --NULL-- \n" +
                " --NULL--  --NULL--  --NULL--  --NULL--  --NULL--  --NULL--  --NULL-- \n" +
                " --NULL--  --NULL--  --NULL--  --NULL--  --NULL--  --NULL--  --NULL-- \n";

        assertEquals(string, board.playerPerTile());
    }

    @Test
    void visibilityPerTile(){
        board.setTile(3,3,ChipType.GRAVITY, true);
        board.setTile(4,4, ChipType.BOMB, false);

        String string = " --TRUE--  --TRUE--  --TRUE--  --TRUE--  --TRUE--  --TRUE--  --TRUE-- \n" +
                " --TRUE--  --TRUE--  --TRUE--  --TRUE--  --TRUE--  --TRUE--  --TRUE-- \n" +
                " --TRUE--  --TRUE--  --TRUE--  --TRUE--  --TRUE--  --TRUE--  --TRUE-- \n" +
                " --TRUE--  --TRUE--  --TRUE--  --TRUE--  --TRUE--  --TRUE--  --TRUE-- \n" +
                " --TRUE--  --TRUE--  --TRUE--  --TRUE--  --TRUE--  --TRUE--  --TRUE-- \n" +
                " --TRUE--  --TRUE--  --TRUE--  --TRUE--  --TRUE--  --TRUE--  --TRUE-- \n" +
                " --TRUE--  --TRUE--  --TRUE--  --TRUE--  --TRUE--  --TRUE--  --TRUE-- \n";

        assertEquals(string, board.visibilityPerTile());
    }

    @Test
    void packLastMove1(){
        Action a = Action.NONE;

        board.packLastMove(a,6,3);

        assertEquals("NONE", board.getAction());
    }

    @Test
    void packLastMove2(){
        Action a = Action.DEFAULT;

        board.packLastMove(a,6,3);

        assertEquals("DEFAULT,3", board.getAction());
    }

    @Test
    void packLastMove3(){
        Action a = Action.GRAVITY_CHIP;

        board.packLastMove(a,6,3);

        assertEquals("GRAVITY_CHIP,6,3", board.getAction());
    }

    @Test
    void packLastMove4(){
        Action a = Action.GRAVITY_CHANGE;

        board.packLastMove(a,6,3);

        assertEquals("GRAVITY_CHANGE,DOWN", board.getAction());
    }

    @Test
    void packLastMove5(){
        Action a = Action.BOMB;

        board.packLastMove(a,6,3);

        assertEquals("BOMB,3", board.getAction());
    }

    @Test
    void getBoardSize(){
        assertEquals(7,board.getBoardSize());
    }

    @Test
    void getBoard(){
        Connect4Tile[][] grid = board.getBoard();
        Connect4Tile[][] actual = new Connect4Tile[7][7];
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                actual[i][j] = board.getTile(i,j);
            }
        }
        assertEquals(Arrays.deepToString(actual), Arrays.deepToString(grid));
    }

    @Test
    void GetDirectionAndSetGravity(){
        board.setGravity(Direction.LEFT);
        assertEquals(board.getGravity(), Direction.LEFT);
    }

    @Test
    void printBoard(){
        board.dropPiece(0,red,false,null);

        Action a = Action.DEFAULT;

        board.packLastMove(a,6,0);

        StringBuilder sb = new StringBuilder();

        sb.append(board);
        sb.append(",");
        sb.append(board.getAction());

        assertEquals(sb.toString(), board.printBoard());
    }

    @Test
    void applyGravityUp(){
        board.dropPiece(3,green, true,null);
        board.dropPiece(4,red, false,null);
        board.dropPiece(4,green,true, null);

        board.applyGravity(Direction.UP);

        assertEquals(board.getTile(0,3).getChip(), ChipType.GREEN);
        assertEquals(board.getTile(0,3).getPlayer(), true);

        assertEquals(board.getTile(1,4).getChip(), red);
        assertEquals(board.getTile(1,4).getPlayer(), false);

        assertEquals(board.getTile(0,4).getPlayer(), true);
        assertEquals(board.getTile(0,4).getChip(), green);
    }

    @Test
    void applyGravityLeft(){
        board.dropPiece(3,green, true,null);
        board.dropPiece(4,red, false,null);
        board.dropPiece(4,green,true, null);

        System.out.println(board);

        board.applyGravity(Direction.LEFT);

        System.out.println(board);

        assertEquals(board.getTile(6,0).getChip(), ChipType.GREEN);
        assertEquals(board.getTile(6,0).getPlayer(), true);

        assertEquals(board.getTile(6,1).getChip(), red);
        assertEquals(board.getTile(6,1).getPlayer(), false);

        assertEquals(board.getTile(5,0).getPlayer(), true);
        assertEquals(board.getTile(5,0).getChip(), green);
    }

    @Test
    void applyGravityRight() {
        board.dropPiece(3, green, true, null);
        board.dropPiece(4, red, false, null);
        board.dropPiece(4, green, true, null);

        System.out.println(board);

        board.applyGravity(Direction.RIGHT);

        System.out.println(board);

        assertEquals(board.getTile(6, 6).getChip(), ChipType.RED);
        assertEquals(board.getTile(6, 6).getPlayer(), false);

        assertEquals(board.getTile(6, 5).getChip(), green);
        assertEquals(board.getTile(6, 5).getPlayer(), true);

        assertEquals(board.getTile(5, 6).getPlayer(), true);
        assertEquals(board.getTile(5, 6).getChip(), green);
    }

    @Test
    void toStringMethodTest(){
        board.dropPiece(3,green, true,null);
        board.dropPiece(4,red, false,null);
        board.dropPiece(4,green,true, null);

        String grid = " -------  -------  -------  -------  -------  -------  ------- \n" +
                " -------  -------  -------  -------  -------  -------  ------- \n" +
                " -------  -------  -------  -------  -------  -------  ------- \n" +
                " -------  -------  -------  -------  -------  -------  ------- \n" +
                " -------  -------  -------  -------  -------  -------  ------- \n" +
                " -------  -------  -------  -------   GREEN   -------  ------- \n" +
                " -------  -------  -------   GREEN     RED    -------  ------- \n";

        assertEquals(grid, board.toString());
    }


    @Test
    void getDropRowGravity_AboveGravityChip_ReturnsAboveIt() {
        board.setTile(4, 2, grav, true);
        board.setTile(3, 2, none, null);
        int row = board.getDropRowGravity(2, 2, false);
        assertEquals(3, row);
    }


    @Test
    void getDropRowGravity_NoSpace_ReturnsNegativeOne() {
        for (int i = 0; i < 7; i++) {
            board.setTile(i, 2, green, true);
        }
        int row = board.getDropRowGravity(3, 2, false);
        assertEquals(-1, row);
    }

    @Test
    void unpackMove_GravityChipMovePlacesChip() {
        board.unpackMove("GRAVITY_CHIP,2,5", () -> {});
        assertEquals(grav, board.getTile(2, 5).getChip());
    }

    @Test
    void unpackMove_GravityChangeSetsDirection() {
        board.unpackMove("GRAVITY_CHANGE,LEFT", () -> {});
        assertEquals(Direction.LEFT, board.getGravity());
    }

    @Test
    void unpackMove_InvalidColumnFull_NoPlacement() {
        for (int i = 0; i < 7; i++) {
            board.setTile(i, 4, green, true);
        }

        board.unpackMove("DEFAULT,4", () -> {});
        assertNotEquals(red, board.getTile(0, 4).getChip());
    }

    @Test
    void storeOnClickCoordinates_StoresCorrectValues() {
        board.storeOnClickCoordinates(2, 6);
        assertEquals(2, board.getClk_row());
        assertEquals(6, board.getClk_col());
    }

    @Test
    void unpackMove_GravityChip_AddsGravityChipToSpecificTile() {
        String move = "GRAVITY_CHIP,4,1";
        board.unpackMove(move, () -> {});
        assertEquals(grav, board.getTile(4, 1).getChip());
    }

    @Test
    void unpackMove_GravityChange_UpdatesDirectionToLeft() {
        String move = "GRAVITY_CHANGE,LEFT";
        board.unpackMove(move, () -> {});
        assertEquals(Direction.LEFT, board.getGravity());
    }

    @Test
    void unpackMove_None_DoesNothing() {
        board.setTile(6, 3, green, true);
        String move = "NONE";
        board.unpackMove(move, () -> {});
        assertEquals(green, board.getTile(6, 3).getChip());
        assertEquals(Direction.DOWN, board.getGravity());
    }

    @Test
    void triggerSpecialChip_triggersSelfBomb() {
        board.setTile(5, 3, bomb, true);
        board.setTile(4, 3, green, true);

        board.triggerSpecialChip(5, 3, bomb, true);

        assertEquals(none, board.getTile(4, 3).getChip());
    }


}
