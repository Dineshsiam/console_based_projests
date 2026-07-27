package chessGame;
import java.util.*;
public class ChessBoard {
    private Piece chessBoard[][]=new Piece[8][8];
    void resetChessBoard(){
        for(int i=0;i<8;i++){
            Arrays.fill(chessBoard[i],null);
        }
        for(int i=0;i<8;i++){
            chessBoard[1][i]=new Piece(PieceType.PAWN, Color.BLACK) ;
            chessBoard[6][i]=new Piece(PieceType.PAWN, Color.WHITE) ;
        }
        chessBoard[0]=new Piece[]{new Piece(PieceType.ROOK,Color.BLACK),
            new Piece(PieceType.KNIGHT,Color.BLACK),
            new Piece(PieceType.BISHOP,Color.BLACK),
            new Piece(PieceType.QUEEN,Color.BLACK),
            new Piece(PieceType.KING,Color.BLACK),
            new Piece(PieceType.BISHOP,Color.BLACK),
            new Piece(PieceType.KNIGHT,Color.BLACK),
            new Piece(PieceType.ROOK,Color.BLACK)
        };


         chessBoard[7]=new Piece[]{new Piece(PieceType.ROOK,Color.WHITE),
            new Piece(PieceType.KNIGHT,Color.WHITE),
            new Piece(PieceType.BISHOP,Color.WHITE),
            new Piece(PieceType.QUEEN,Color.WHITE),
            new Piece(PieceType.KING,Color.WHITE),
            new Piece(PieceType.BISHOP,Color.WHITE),
            new Piece(PieceType.KNIGHT,Color.WHITE),
            new Piece(PieceType.ROOK,Color.WHITE)
        };
    }

    void printChessBoard(){
        for(int i=0;i<8;i++){
            System.out.print(8-i+" ");
            for(int j=0;j<8;j++){
                if(chessBoard[i][j]==null){
                     System.out.print(". ");
                }else{
                System.out.print(chessBoard[i][j]+" ");
                }
            }
            System.out.print("\n");
        }
        int col=97;
        for(int i=0;i<9;i++){
            if(i==0){
                System.out.printf("  ");
            }else{
                System.out.printf("%c ",col++);
            }
        }
        System.out.println();
    }

    public boolean movePiece(String move){
        String[] arr=move.split(" ");
        int from_row=8-(arr[0].charAt(1)-'0');
        int from_col=arr[0].charAt(0)-'a';
        int to_row=8-(arr[1].charAt(1)-'0');
        int to_col=arr[1].charAt(0)-'a';

        Piece source=chessBoard[from_row][from_col];
        if(source==null){
            System.out.println("No Piece found at the Source");
            return false;
        }
        if(chessBoard[to_row][to_col]!=null && source.color==chessBoard[to_row][to_col].color){
            System.out.println("You can't move to the Target , Same Piece colour is found");
            return false;
        }

        if(!source.canMove(from_row,from_col,to_row,to_col,chessBoard)){
            System.out.println("illegal Move ");
            return false;
        }
        chessBoard[from_row][from_col]=null;
        chessBoard[to_row][to_col]=source;
        return true;
    }
}
