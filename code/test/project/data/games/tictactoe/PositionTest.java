package project.data.games.tictactoe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PositionTest {
    private Position top;
    private Position topleft;
    private Position topright;
    private Position bot;
    private Position botleft;
    private Position botright;
    private Position mid;
    private Position midleft;
    private Position midright;

    @BeforeEach
    void BeforeEach() {
        top = Position.TOP;
        topleft = Position.TOPLEFT;
        topright = Position.TOPRIGHT;
        bot = Position.BOT;
        botleft = Position.BOTLEFT;
        botright = Position.BOTRIGHT;
        midright = Position.MIDRIGHT;
        midleft= Position.MIDLEFT;
        mid= Position.MID;
    }


    @Test
    void testPositionGetInd() {
        assertEquals(0, topleft.getInd(), "top left ind");
        assertEquals(1, top.getInd(), "top ind");
        assertEquals(2, topright.getInd(), "top right ind");
        assertEquals(3, midleft.getInd(), "mid left ind");
        assertEquals(4, mid.getInd(), "mid ind");
        assertEquals(5, midright.getInd(), "mid right ind");
        assertEquals(6, botleft.getInd(), "bot left ind");
        assertEquals(7, bot.getInd(), "bot ind");
        assertEquals(8, botright.getInd(), "bot right ind");
    }

    @Test
    void testPositionGetRow() {
        assertEquals(0, topleft.getRow(), "top left row");
        assertEquals(0, top.getRow(), "top row");
        assertEquals(0, topright.getRow(),"top right row");
        assertEquals(1, midleft.getRow(), "mid left row");
        assertEquals(1, mid.getRow(), "mid row");
        assertEquals(1, midright.getRow(), "mid right row");
        assertEquals(2, botleft.getRow(), "bot left row");
        assertEquals(2, bot.getRow(), "bot row");
        assertEquals(2, botright.getRow(), "bot right row");
    }

    @Test
    void testPositionGetCol() {
        assertEquals(0, topleft.getCol(), "top left col");
        assertEquals(1, top.getCol(), "top col");
        assertEquals(2, topright.getCol(), "top right col");
        assertEquals(0, midleft.getCol(), "mid left col");
        assertEquals(1, mid.getCol(), "mid col");
        assertEquals(2, midright.getCol(), "mid right col");
        assertEquals(0, botleft.getCol(), "bot left col");
        assertEquals(1, bot.getCol(), "bot col");
        assertEquals(2, botright.getCol(), "bot right col");
    }

    @Test
    void indToPos() {
        assertEquals(topleft, Position.indToPos(0), "top left indToPos");
        assertEquals(top, Position.indToPos(1), "top indToPos");
        assertEquals(topright, Position.indToPos(2), "top right indToPos");
        assertEquals(midleft, Position.indToPos(3), "mid left indToPos");
        assertEquals(mid, Position.indToPos(4), "mid indToPos");
        assertEquals(midright, Position.indToPos(5), "mid right indToPos");
        assertEquals(botleft, Position.indToPos(6), "bot left indToPos");
        assertEquals(bot, Position.indToPos(7), "bot indToPos");
        assertEquals(botright, Position.indToPos(8), "bot right indToPos");
        assertNull(Position.indToPos(9), "null indToPos");

    }

    @Test
    void PosToStr(){
        assertEquals("top left", topleft.toString());
        assertEquals("top middle", top.toString());
        assertEquals("top right", topright.toString());
        assertEquals("middle left", midleft.toString());
        assertEquals("middle middle", mid.toString());
        assertEquals("middle right", midright.toString());
        assertEquals("bottom left", botleft.toString());
        assertEquals("bottom middle", bot.toString());
        assertEquals("bottom right", botright.toString());
    }
}