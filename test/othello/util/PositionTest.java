package othello.util;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/* Classe de Test pour la classe Position */
public class PositionTest {
    @Test
    public void getXTest(){
        Position pos = new Position(14, 5);
        assertEquals(14, pos.getX());
    }

    @Test
    public void getYTest(){
        Position pos = new Position(14, 15);
        assertEquals(15, pos.getY());
    }

    @Test
    public void equalsTest(){
        Position pos1 = new Position(24,56);
        Position pos2 = new Position(24, 56);
        Position pos3 = new Position(244, 56);
        assertTrue(pos1.equals(pos2));
        assertFalse(pos1.equals(pos3));
    }

    @Test
    public void nextPositionInDirectionTest(){
        Position pos = new Position(56,24);
        Position nextPos = new Position(57,24);
        assertEquals(nextPos, pos.nextPositionInDirection(1,0));
    }
}
