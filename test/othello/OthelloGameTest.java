package othello;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import othello.util.*;

public class OthelloGameTest {

    @Test
    public void testIsValidPosition() {
        Board board = new Board();
        Player player1 = new Player("Alice", Color.BLACK);
        Player player2 = new Player("Bob", Color.WHITE);
        OthelloGame game = new OthelloGame(board, player1, player2);
        
        Position validPos = new Position(0, 0);
        Position invalidPos = new Position(-1, 0);
        assertTrue(game.isValidPosition(validPos));
        assertFalse(game.isValidPosition(invalidPos));
    }

    @Test
    public void testEncadrement() throws InvalidPositionException {
        Board board = new Board();
        Player player1 = new Player("Alice", Color.BLACK);
        Player player2 = new Player("Bob", Color.WHITE);
        OthelloGame game = new OthelloGame(board, player1, player2);
        Position pos1 = new Position(2,3);
        Position pos2 = new Position(1,1);
        assertTrue(game.encadrement(1,0, pos1, player1));
        assertFalse(game.encadrement(1,0, pos2, player2));

    }

    @Test 
    public void encadrementTestPawnNotNull() throws InvalidPositionException {
        Board board = new Board();
        Player player1 = new Player("Alice", Color.BLACK);
        Player player2 = new Player("Bob", Color.WHITE);
        OthelloGame game = new OthelloGame(board, player1, player2);
        Position pos1 = new Position(2,3);
        assertTrue(game.encadrement(1,0,pos1,player1));
        game.playAtPosition(pos1,player1);
        assertFalse(game.encadrement(1,0,pos1,player1));
    }

    @Test
    public void testPlayAtPosition() throws InvalidPositionException {
        Board board = new Board();
        Player player1 = new Player("Alice", Color.BLACK);
        Player player2 = new Player("Bob", Color.WHITE);
        OthelloGame game = new OthelloGame(board, player1, player2);
        Position pos1 = new Position(2,3);
        Position pos2 = new Position(1,1);
        game.playAtPosition(pos1, player1);
        assertEquals(Color.BLACK, game.getBoard().getPawnAt(pos1).getColor());
    }

    @Test
    public void testCanPlay() throws InvalidPositionException {
        Board board = new Board();
        Player player1 = new Player("Alice", Color.BLACK);
        Player player2 = new Player("Bob", Color.WHITE);
        OthelloGame game = new OthelloGame(board, player1, player2);
        
        assertTrue(game.canPlay(player1)); 
    }

    @Test
    public void testIsFinished() throws InvalidPositionException {
        Board board = new Board();
        Player player1 = new Player("Alice", Color.BLACK);
        Player player2 = new Player("Bob", Color.WHITE);
        OthelloGame game = new OthelloGame(board, player1, player2);
        
        assertFalse(game.isFinished()); 
    }

    @Test
    public void isEmptyTest() throws InvalidPositionException{
        Board board = new Board();
        Player player1 = new Player("Alice", Color.BLACK);
        Player player2 = new Player("Bob", Color.WHITE);
        OthelloGame game = new OthelloGame(board, player1, player2);
        Position pos1 = new Position(3,3);
        Position pos2 = new Position(2,3);
        assertFalse(game.isEmpty(pos1));
        assertTrue(game.isEmpty(pos2));
    }
}