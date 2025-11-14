/**
 * Classe Board pour repéenter la plateau
 * @author Leblanc Zachari
 * @author Anseur Bilal
 */


package othello;
import othello.util.*;

public class Board {
    //Attributs :
    private Pawn[][] pawns;
    private int size = 8;


    /**
     * Constructeur du plateau
     */
    public Board(){
        this.pawns = new Pawn[size][size];
        
        pawns[3][3] = new Pawn(Color.WHITE);
        pawns[4][4] = new Pawn(Color.WHITE);
        pawns[4][3] = new Pawn(Color.BLACK);
        pawns[3][4] = new Pawn(Color.BLACK);
    }

    /**
     * Méthode permettant de savoir si le plateau est complet 
     * @return true si le platau est complet, false sinon
    */
    public boolean isFull(){
        int caseVide = 0;
        for (int i = 0; i<size; i++){
            for(int j = 0; j<size; j++){
                if(this.pawns[i][j] == null){
                    caseVide++;
                }
            }
        }
        return caseVide == 0;
    }
    /**
     * Renvoie le nombre de pions noirs et blancs sur le plateau 
     * @return le nombre de pions noirs et blancs sur le plateau
     */
    public String numberOfPawnsOnBoard(){
        return "Il y a " + this.getNumberPawns(Color.BLACK) + " pions noirs et " + this.getNumberPawns(Color.WHITE) + " pions blancs sur le plateau.";
    }

    /**
     * Renvoie le pion à la position indiquée
     * @param pos position
     * @return le pion à la position indiquée
     * @exception InvalidPositionException
     */
    public Pawn getPawnAt(Position pos) throws InvalidPositionException{
        try{
            return this.pawns[pos.getX()][pos.getY()];
        }
        catch (ArrayIndexOutOfBoundsException e){
            throw new InvalidPositionException("erreur de position methode getPawnat" );
        }
    }

    /**
     * place un pion dans la position indiquée
     * @param pos position
     * @param pion pion à placer
     * @exception InvalidPositionException
     */
    public void putPawnAt(Pawn pion, Position pos) throws InvalidPositionException{
        try{
            this.pawns[pos.getX()][pos.getY()] = pion;
        }
        catch (ArrayIndexOutOfBoundsException e){
            throw new InvalidPositionException("erreur de position putPawnAt");
        }
    }

    /**
     * methode pour connaitre la longeur du plateau
     * @return la longueur du plateau
     */
    public int getSize(){
        return this.size;
    }

    /**renvoie le nombre de pions blancs sur le plateau
     * @return le nombre de pions blancs sur le plateau
     */
    public int getNumberPawns(Color color){
        int nbPions = 0;
        for(int i = 0; i<size; i++){
            for(int j = 0; j<size; j++){
                if(this.pawns[i][j] != null && this.pawns[i][j].getColor() == color){
                    nbPions++;
                }
            }
        }
        return nbPions;
    }

    /**
     * renvoie true si la case vide, false sinon
     * @param pos une position
     * @return boolean
     * @exception InvalidPositionException
     */
    public boolean isEmpty(Position pos) throws InvalidPositionException {
        return this.getPawnAt(pos) == null;
    }

    /**
     * Méthode qui permet d'afficher le plateau de jeu
     * @throws InvalidPositionException
     */
    public void display() throws InvalidPositionException{
        System.out.print("  ");
        for(int e=1; e<this.getSize()+1;e++){
            System.out.print(+e+" ");
        }
        System.out.println("");
        for(int i = 0;i<this.getSize() ; i++){
            System.out.print(i+1+" ");
            for(int j = 0; j < this.getSize(); j++){
                
                Position pos = new Position(i,j);
                if(this.getPawnAt(pos) == null){
                    System.out.print("- ");
                }
                else if(this.getPawnAt(pos).getColor() == Color.WHITE){
                    System.out.print("W ");
                }
                else if(this.getPawnAt(pos).getColor() == Color.BLACK){
                    System.out.print("B ");
                }
            
            }
            System.out.println("");
        }   
    }
        
}

