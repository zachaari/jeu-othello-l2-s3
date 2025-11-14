package othello;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import othello.Board;
import othello.InvalidPositionException;
import othello.util.*;



/* Classe de Test pour la classe Board */
public class BoardTest{

    @Test
    public void getPawnAtTest() throws InvalidPositionException{
        Board board = new Board();
        Pawn p = new Pawn(Color.BLACK);
        Position pos1 = new Position(2,2);
        Position pos2 = new Position(128,5523);
        Position pos3 = new Position(1,1);
        board.putPawnAt(p, pos1);

        assertEquals(p, board.getPawnAt(pos1));
        assertThrows(InvalidPositionException.class, ()->board.getPawnAt(pos2));
        assertEquals(null, board.getPawnAt(pos3));
    }

    @Test
    public void getPanwAtNull() throws InvalidPositionException{
        Board board = new Board();
        Position pos3 = new Position(1,1);
        assertEquals(null, board.getPawnAt(pos3));
    }

    @Test
    public void isFullTest()throws InvalidPositionException{
        Board board = new Board();
        assertFalse(board.isFull());
        Pawn pion = new Pawn(Color.BLACK);
        for(int i = 0;i<board.getSize();i++){
            for(int j = 0; j<board.getSize();j++){
                Position p = new Position(i, j);
                if(board.getPawnAt(p) == null){
                    board.putPawnAt(pion, p);
                }
            }
        }
        assertTrue(board.isFull());

    }
}