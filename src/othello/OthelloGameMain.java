package othello;
import java.io.IOException;

import othello.util.*;

/*Classe Main du jeu */
public class OthelloGameMain {
    
    public static void main(String[] args) throws InvalidPositionException, IOException{
        

        Board board = new Board();
        System.out.println("Joueur 1 entrez votre nom: ");
        String j1 = Input.readString();
        System.out.println("Joueur 2 entrez votre nom: ");
        String j2 = Input.readString();
        Player joueur1 = new Player(j1, Color.BLACK);
        Player joueur2 = new Player(j2, Color.WHITE);
    
        OthelloGame othello = new OthelloGame(board,joueur1,joueur2);
        Player currentPlayer = joueur1;
        othello.getBoard().display();
        while(!(othello.isFinished())){
            System.out.println(currentPlayer.getName() + " joue.");

            System.out.println("Saisir une valeur en x entre 1 et 8");
            int posX = Input.readInt();

            System.out.println("Saisir une valeur en y entre 1 et 8");
            int posY = Input.readInt();
            
            Position pos = new Position(posX-1, posY-1);
            othello.playAtPosition(pos, currentPlayer);
            currentPlayer = othello.nextPlayer(currentPlayer);

            othello.getBoard().display();

        }
        if(othello.getBoard().getNumberPawns(Color.BLACK) > othello.getBoard().getNumberPawns(Color.WHITE)){
            System.out.println("Victoire de " +joueur1.getName()+". avec: "+othello.getBoard().getNumberPawns(Color.BLACK)+" pions.");
        }
        else if (othello.getBoard().getNumberPawns(Color.BLACK) < othello.getBoard().getNumberPawns(Color.WHITE)){
            System.out.println("Victoire de " +joueur2.getName()+". avec: "+othello.getBoard().getNumberPawns(Color.WHITE)+" pions.");
        }

        else{
            System.out.println("égalité "+othello.getBoard().getNumberPawns(Color.WHITE)+" pions.");
        }
            


    }

}
    


