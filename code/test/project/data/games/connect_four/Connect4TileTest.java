package project.data.games.connect_four;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import org.junit.jupiter.api.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;


public class Connect4TileTest {

    static Connect4Tile tile;
    private static final Map<ChipType,Image> playerChips = new HashMap<ChipType, Image>();
    private static final Map<ChipType,Image> opponentChips = new HashMap<>();
    private static Image tile_img = new Image(Objects.requireNonNull(Connect4TileTest.class.getResourceAsStream("/project/app/games/connect_four/resources/tile.png")));

    @BeforeEach
    void setUp() {
        Image chip_red = new Image(Objects.requireNonNull(Connect4TileTest.class.getResourceAsStream("/project/app/games/connect_four/resources/chip_red.png")));
        Image chip_yellow = new Image(Objects.requireNonNull(Connect4TileTest.class.getResourceAsStream("/project/app/games/connect_four/resources/chip_yellow.png")));

        Image pc_1 = new Image(Objects.requireNonNull(Connect4TileTest.class.getResourceAsStream("/project/app/games/connect_four/resources/GreenPlainC4Chip.png")));
        Image pc_2 = new Image(Objects.requireNonNull(Connect4TileTest.class.getResourceAsStream("/project/app/games/connect_four/resources/GreenBombC4Chip.png")));
        Image pc_3 = new Image(Objects.requireNonNull(Connect4TileTest.class.getResourceAsStream("/project/app/games/connect_four/resources/GreenGravityC4Chip.png")));
        Image pc_4 = new Image(Objects.requireNonNull(Connect4TileTest.class.getResourceAsStream("/project/app/games/connect_four/resources/GreenNopeC4Chip.png")));
        Image pc_5 = new Image(Objects.requireNonNull(Connect4TileTest.class.getResourceAsStream("/project/app/games/connect_four/resources/HollowC4Chip.png")));
        playerChips.put(ChipType.GREEN,pc_1);
        playerChips.put(ChipType.BOMB,pc_2);
        playerChips.put(ChipType.GRAVITY,pc_3);
        playerChips.put(ChipType.HOLLOW,pc_5);
        playerChips.put(ChipType.NONE,null);

        //opponent chip # = oc_#
        Image oc_1 = new Image(Objects.requireNonNull(Connect4TileTest.class.getResourceAsStream("/project/app/games/connect_four/resources/RedPlainC4Chip.png")));
        Image oc_2 = new Image(Objects.requireNonNull(Connect4TileTest.class.getResourceAsStream("/project/app/games/connect_four/resources/RedBombC4Chip.png")));
        Image oc_3 = new Image(Objects.requireNonNull(Connect4TileTest.class.getResourceAsStream("/project/app/games/connect_four/resources/RedGravityC4Chip.png")));
        Image oc_4 = new Image(Objects.requireNonNull(Connect4TileTest.class.getResourceAsStream("/project/app/games/connect_four/resources/RedNopeC4Chip.png")));

        opponentChips.put(ChipType.RED,oc_1);
        opponentChips.put(ChipType.BOMB,oc_2);
        opponentChips.put(ChipType.GRAVITY,oc_3);
        opponentChips.put(ChipType.HOLLOW,pc_5);
        opponentChips.put(ChipType.NONE,null);
        tile = new Connect4Tile(0,0,playerChips,opponentChips,tile_img);
    }

    @AfterEach
    void tearDown() {
        tile = null;
    }

    @Test
    void testSetChip1(){
        tile.setChip(ChipType.GREEN, true);
        assertEquals(tile.getChip(), ChipType.GREEN);
        assertTrue(tile.getPlayer());
    }

    @Test
    void testSetChip2(){
        tile.setChip(ChipType.BOMB, true);
        assertEquals(tile.getChip(), ChipType.BOMB);
        assertTrue(tile.getPlayer());
    }

    @Test
    void testSetChip3(){
        tile.setChip(ChipType.GRAVITY, true);
        assertEquals(ChipType.GRAVITY, tile.getChip());
    }

    @Test
    void testSetChip4(){
        tile.setChip(ChipType.HOLLOW, true);
        assertEquals(tile.getChip(), ChipType.HOLLOW);
    }

    @Test
    void testSetChip5(){
        tile.setChip(ChipType.NONE, true);
        assertEquals(tile.getChip(), ChipType.NONE);
    }

    @Test
    void testSetChip6(){
        tile.setChip(ChipType.GREEN, false);
        assertEquals(tile.getChip(), ChipType.GREEN);
        assertFalse(tile.getPlayer());
    }

    @Test
    void testSetChip7(){
        tile.setChip(ChipType.BOMB, false);
        assertEquals(tile.getChip(), ChipType.BOMB);
        assertFalse(tile.getPlayer());
    }

    @Test
    void testSetChip8(){
        tile.setChip(ChipType.GRAVITY, false);
        assertEquals(ChipType.GRAVITY, tile.getChip());
    }

    @Test
    void testSetChip9(){
        tile.setChip(ChipType.HOLLOW, false);
        assertEquals(tile.getChip(), ChipType.HOLLOW);
    }

    @Test
    void testSetChip10(){
        tile.setChip(ChipType.NONE, false);
        assertEquals(tile.getChip(), ChipType.NONE);
    }

    @Test
    void testSetChip11(){
        tile.setChip(ChipType.NONE, null);
        assertEquals(tile.getChip(), ChipType.NONE);
    }

//    @Test
//    void testSetChip12(){
//
//    }

    @Test
    void testIsEmpty1(){
        assertTrue(tile.isEmpty());
    }

    @Test
    void testIsEmpty2(){
        tile.setChip(ChipType.HOLLOW,true);
        assertTrue(tile.isEmpty());
    }

    @Test
    void testIsEmpty3(){
        tile.setChip(ChipType.GREEN,true);
        assertFalse(tile.isEmpty());
    }

    @Test
    void testGetChip1(){
        tile.setChip(ChipType.GREEN, true);
        assertEquals(ChipType.GREEN, tile.getChip());
    }

    @Test
    void testGetChip2(){
        tile.setChip(ChipType.RED, false);
        assertEquals(tile.getChip(), ChipType.RED);
    }

    @Test
    void testGetPlayer1(){
        tile.setChip(ChipType.GREEN, true);
        assertTrue(tile.getPlayer());
    }

    @Test
    void testToString(){
        String chip = "[0,0,NONE]";
        assertEquals(tile.toString(), chip);
    }

    @Test
    void testGetRow(){
        assertEquals(0, tile.getRow());
    }

    @Test
    void testGetCol(){
        assertEquals(0, tile.getCol());
    }

    @Test
    void testGetStackpane(){

        ImageView tile_view = new ImageView(tile_img);

        tile_view.setFitHeight(50);
        tile_view.setFitWidth(50);
        tile_view.setPreserveRatio(false);

        ImageView chip_view  = new ImageView();

        chip_view.setFitWidth(50);
        chip_view.setFitHeight(50);
        chip_view.setPreserveRatio(false);

        StackPane sp = new StackPane(tile_view,chip_view);
        assertEquals(sp.getChildren().get(0).getStyle(), tile.getStackPane().getChildren().get(0).getStyle());
        assertEquals(sp.getChildren().get(1).getStyle(), tile.getStackPane().getChildren().get(1).getStyle());
    }

}
