package othello.util;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import othello.InvalidPositionException;
import othello.util.Color;


/* Classe de Test pour la classe Pawn */
public class PawnTest {
    @Test 
    public void getColorTest(){
        Pawn p = new Pawn(Color.WHITE);
        assertEquals(Color.WHITE, p.getColor());
    }

    @Test
    public void changeColorTest(){
     Pawn p = new Pawn(Color.WHITE);
     p.changeColor();
     assertEquals(Color.BLACK, p.getColor());   
    }

}
