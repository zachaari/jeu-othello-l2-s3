package othello;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import othello.util.Color;

/* Classe de Test pour la classe Player */
public class PlayerTest {
    @Test
    public void getColorTest(){
        Player j = new Player("Bob", Color.BLACK);
        assertEquals(Color.BLACK, j.getColor());
    }

    @Test
    public void getNameTest(){
        Player j = new Player("Bob", Color.WHITE);
        assertEquals("Bob", j.getName());
    }
}
