/**
 * Classe OthelloGame pour représenter le jeu 
 * @author Leblanc Zachari
 * @author Anseur Bilal
 */



package othello;
import othello.util.*;

public class OthelloGame{
    //attributs de la classe

    private Board board;
    private Player joueur1;
    private Player joueur2;

    //constructeur 
    public OthelloGame(Board board, Player joueur1, Player joueur2){
        this.board = board;
        this.joueur1 = joueur1;
        this.joueur2 = joueur2;
    }

    /**
     * renvoie true si la position est valide, false sinon
     * @param pos position
     * @return boolean
     */
    public boolean isValidPosition(Position pos){
        int x = pos.getX();
        int y = pos.getY();
        return y < this.board.getSize() && x < this.board.getSize() && x >= 0 && y >= 0;
    }
    
    public boolean isEmpty(Position pos) throws InvalidPositionException{
        return this.isValidPosition(pos) && this.getBoard().getPawnAt(pos) == null;
    }

    /**
     * Méthode qui permet de savoir si on peut poser un pion dans une direction donnée
     * @param i direction en x
     * @param j direction en y
     * @param pos position du pion
     * @param joueur joueur qui agit
     * @return true si l'encadrement est possible , false sinon
     * @throws InvalidPositionException
     */
    public boolean encadrement(int i, int j, Position pos, Player joueur) throws InvalidPositionException{
        if(!this.isEmpty(pos)){
            return false;
        }

        Position nextPosition = pos.nextPositionInDirection(i, j);

        if(!(this.isValidPosition(nextPosition))){
            return false;
        }
        
        Pawn nextPawn = this.board.getPawnAt(nextPosition);

        if(nextPawn == null || nextPawn.getColor() == joueur.getColor()){
            return false;
        }
        while (this.isValidPosition(nextPosition)) {
            nextPawn = this.board.getPawnAt(nextPosition);
            if (nextPawn == null) {
                return false;  
            }

            if (nextPawn.getColor() == joueur.getColor()) {
               return true;  
            }

            nextPosition = nextPosition.nextPositionInDirection(i, j);
        }


        return (this.isEmpty(nextPosition)) && nextPawn.getColor() == joueur.getColor();
    }

    /**
     * Méthode qui permet de jouer a une position
     * @param pos la position ou on veut jouer
     * @param joueur le joueur qui agit
     * @throws InvalidPositionException
     */
    public void playAtPosition(Position pos,Player joueur) throws InvalidPositionException{
        try{
            this.applyConsequence(pos, joueur);
        }
        catch (InvalidPositionException e){
            throw new InvalidPositionException("Position invalide");
        }
    }
    /**
     * Méthode qui permet de définir les conséquences de la pose d'un pion
     * @param pos position du pion
     * @param joueur joueur qui agit
     * @throws InvalidPositionException
     */
    private void applyConsequence(Position pos,Player joueur) throws InvalidPositionException{
        boolean encadrementPossible = false;
        Pawn pawn = new Pawn(joueur.getColor());
        for(int i = -1; i<2 ; i++){
            for(int j = -1 ; j<2 ; j++){
                
                if(this.isEmpty(pos)&&this.encadrement(i, j, pos, joueur)){
                    encadrementPossible = true;
                    Position nextPos = pos.nextPositionInDirection(i, j);
                    Pawn nextPawn = this.board.getPawnAt(nextPos);
                    while(!this.isEmpty(nextPos) && nextPawn.getColor() != joueur.getColor()){
                        this.board.putPawnAt(pawn,nextPos);
                        nextPos = nextPos.nextPositionInDirection(i,j);
                        nextPawn = this.board.getPawnAt(nextPos);
                    }
                }

            }
        }
        if(encadrementPossible){
            this.board.putPawnAt(pawn, pos);
        }
        else{
            throw new InvalidPositionException("position invalid");
        }
    }

    /**
     * Méthode qui permet de définir le joueur suivant
     * @param currentPlayer joueur actuel
     * @return le joueur suivant
     * @throws InvalidPositionException
     */
    public Player nextPlayer(Player currentPlayer) throws InvalidPositionException{
        if(currentPlayer == joueur1){
            if(this.canPlay(joueur2)){
                return joueur2;
            }
            return joueur1;
        }
        else if(this.canPlay(joueur1)){
            return joueur1;
        }
        return joueur2;
    }
    
    /**
     * Méthode qui renvoie le plateau
     * @return le plateau
     */
    public Board getBoard(){
        return this.board;  
    }

    /**
     * Méthode qui permet de voir si un joueur peut encore joueur ou non
     * @param joueur joueur actuel
     * @return true si il peut encore jouer , false sinon
     * @throws InvalidPositionException
     */
    public boolean canPlay(Player joueur) throws InvalidPositionException{
        for (int i = 0; i<this.board.getSize(); i++){
            for (int j = 0; j<this.board.getSize(); j++){
                Position pos = new Position(i, j);
                for (int dx = -1; dx<2; dx++){
                    for (int dy = -1; dy<2; dy++){
                        if(this.encadrement(dx, dy, pos, joueur)){
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /**
     * Prédicat qui vérifie si la partie est terminée
     * @return true si le plateau est plein , false sinon
     * @throws InvalidPositionException
     */
    public boolean isFinished() throws InvalidPositionException{
        return this.board.isFull(); 
    }
}

