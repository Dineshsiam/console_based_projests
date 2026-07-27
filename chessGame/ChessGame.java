package chessGame;
import java.util.*;
public class ChessGame {
    ChessBoard board=new ChessBoard();
    public void startGame(){
        System.out.println("Welcome to the Chess game :");
        System.out.println("Enter the player 1 name ");
        Scanner sc=new Scanner(System.in);
        String name=sc.nextLine();
        Player p1=new Player(name,Color.WHITE);
        System.out.println("Enter the player 2 name ");
        System.out.println();
        String name2=sc.nextLine();
        Player p2=new Player(name2,Color.BLACK);
        board.resetChessBoard();
        board.printChessBoard();
        Player currentPlayer=p1;
        while(true){
            System.out.println("Enter the Move Of "+currentPlayer.getPlayerColor()+" (eg:e2 e4)");
            String move =sc.nextLine();
            if(move.equals("-1")) break;
            if(board.movePiece(move)==true){
                if(currentPlayer==p1){
                    currentPlayer=p2;
                }else{
                    currentPlayer=p1;
                }
            }
            board.printChessBoard();
        }
        sc.close();
    }
}
