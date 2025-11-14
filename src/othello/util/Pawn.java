/**
 * Classe Pawn pour représenter les pions
 * @author Leblanc Zachari
 * @author Anseur Bilal
 */

package othello.util;

public class Pawn {
    //Attributs:
    public Color color;
    public Position pos;

    
    /**
     * Constructeur d'un Pion
     * @param color couleur d'un pion
     * @param pos position d'un pion grace a la classe Position
     */
    public Pawn(Color color){
        this.color = color;
    }
    /**
     * getteur getColor
     * @return renvoie la couleur d'un pion
     */
    public Color getColor(){
        return this.color;
    }
    /**
     * Methode qui change la couleur du pion
     */
    public void changeColor(){
        if(this.color.equals(Color.BLACK)){
            this.color = Color.WHITE;
        }
        else{
            this.color = Color.BLACK;
        }
    }
}
