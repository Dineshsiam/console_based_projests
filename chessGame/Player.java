package chessGame;
import java.util.*;
public class Player {
    private String name;
    private List<PieceType> opp=new ArrayList<>();
    private Color color;
    Player(String name,Color color){
        this.name=name;
        this.color=color;
    }
    Color getPlayerColor(){
        return color;
    }
    String getName(){
        return name;
    }
    List<PieceType> getOpponentPiece(){
        return opp;
    }
    void putOpponentPiece(PieceType str){
        opp.add(str);
    }
}
