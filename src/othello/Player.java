/**
 * Classe Player
 * @author Leblanc Zachari
 * @author Anseur Bilal
 */


package othello;
import othello.util.Color;

public class Player {
    //Attributs :
    private String name;
    private Color color;

    /**
     * Constructeur d'un Joueur
     * @param name nom du joueur
     * @param color couleur de pion du joueur
     */
    public Player(String name , Color color){
        this.name = name;
        this.color = color;
    }
    /**
     * getteur getColor
     * @return renvoie la couleur de pion du joueur
     */
    public Color getColor(){
        return this.color;
    }
    /**
     * getteur getName
     * @return renvoie le nom du joueur
     */
    public String getName(){
        return this.name;
    }

}
