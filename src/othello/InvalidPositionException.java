package othello;

/*Exception qui se déclanche si un pion est mal placé */
public class InvalidPositionException extends Exception {
    public InvalidPositionException(String msg) {
        super(msg);
    }
}
