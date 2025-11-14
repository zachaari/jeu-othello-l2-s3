/**
 * Classe Position pour représenter la position
 * @author Leblanc Zachari
 * @author Anseur Bilal
 */


package othello.util;

public class Position {
    // Attributs:
    private int x;
    private int y;
    /**
     * Constructeur d'une position
     * @param x position en x dans la grille
     * @param y position en y dans la grille
     */
    public Position(int x , int y){
        this.x = x;
        this.y = y;
    }
    /**
     * getteur getX
     * @return renvoie la position en x
     */
    public int getX(){
        return this.x;
    }
    /**
     * getteur getY
     * @return renvoie la position en y 
     */
    public int getY(){
        return this.y;
    }

    /**
     * Methode equals entre deux position
     * @return true si deux position sont equals false sinon
     */
    public boolean equals(Object o){
        if (! (o instanceof Position))
            return false;
            // else
        Position other = (Position) o;
        return (this.x == other.x) && (this.y == other.y);
    }

    /**
     * methode qui renvoie la position voisine d'une position en fonction d'une direction
     * @param d une direction
     * @return une position
     */
    public Position nextPositionInDirection(int i , int j){
        int x = this.getX()+i;
        int y = this.getY()+j;
        return new Position(x,y);
    }

    /**
     * renvoie une chaine representant une position
     * @return une chaine
     */
    public String toString(){
        return "x: "+ this.getX()+", y: "+this.getY();
    }
}