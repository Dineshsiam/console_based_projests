package chessGame;

public class Piece {
    PieceType type;
    Color color;
    Piece(PieceType type,Color color){
        this.type=type;
        this.color=color;
    }
    public String toString(){
        char c = switch(type){
            case PAWN -> 'P';
            case ROOK -> 'R';
            case KNIGHT -> 'N';
            case BISHOP -> 'B';
            case QUEEN -> 'Q';
            case KING -> 'K';
        };
        return (color==Color.WHITE) ?  String.valueOf(c): String.valueOf(Character.toLowerCase(c));
    }
    public boolean canMove(int sr,int sc,int dr,int dc, Piece[][]chessBoard){
        switch(type){
            case PAWN : return pawnMove(sr,sc,dr,dc,chessBoard);
            case ROOK : return rookMove(sr,sc,dr,dc,chessBoard);
            case KNIGHT : return knightMove(sr,sc,dr,dc,chessBoard);
            case BISHOP : return bishopMove(sr,sc,dr,dc,chessBoard);
            case QUEEN : return queenMove(sr,sc,dr,dc,chessBoard);
            case KING : return kingMove(sr,sc,dr,dc,chessBoard);
        }
        return false;
    }

    private boolean pawnMove(int sr,int sc,int dr,int dc, Piece[][]chessBoard){
        int dir=(Color.WHITE==this.color)?-1:1;
        if(sc==dc){
            if(dr==sr+dir && chessBoard[dr][dc]==null){
                return true;
            }
            if((sr==6 && color==Color.WHITE)||( sr==1 && color==Color.BLACK) ){
                if(dr==sr+dir*2 && chessBoard[sr+dir][sc]==null && chessBoard[dr][dc]==null){
                return true;
                }
            }
        }
        if(Math.abs(sc-dc)==1 && dr==sr+dir){
            if(chessBoard[dr][dc]!=null && chessBoard[dr][dc].color!=this.color){
                return true;
            }
        }
        return false;
    }

    private boolean rookMove(int sr,int sc,int dr,int dc,Piece[][] chessBoard){
        if(sr!=dr && sc!=dc) return false;
        int rStep = Integer.compare(dr, sr);
        int cStep = Integer.compare(dc, sc);
        int r=sr+rStep,c=sc+cStep;
        while(dr!=r || dc!=c){
            if(chessBoard[r][c]!=null) return false;
            r+=rStep;
            c+=cStep;
        }
        return true;
    }

    private boolean knightMove(int sr,int sc,int dr,int dc,Piece[][] chessBoard){
       int row=Math.abs(sr-dr);
       int col=Math.abs(sc-dc);
        return (row==2 && col==1)||(row==1 && col==2);
    }

    private boolean bishopMove(int sr,int sc,int dr,int dc,Piece[][] chessBoard){
        if (Math.abs(sr - dr) != Math.abs(sc - dc)) return false;
        int rStep = Integer.compare(dr, sr);
        int cStep = Integer.compare(dc, sc);
        int r=sr+rStep,c=sc+cStep;
        while(dr!=r || dc!=c){
            if(chessBoard[r][c]!=null) return false;
            r+=rStep;
            c+=cStep;
        }
        return true;
    }

    private boolean queenMove(int sr,int sc,int dr,int dc,Piece[][] chessBoard){
        
        return rookMove(sr,sc,dr,dc,chessBoard)||bishopMove(sr,sc,dr,dc,chessBoard);
    }


    private boolean kingMove(int sr,int sc,int dr,int dc,Piece[][] chessBoard){
        int row=Math.abs(sr-dr);
        int col=Math.abs(sc-dc);
        if((row==1||row==0) &&(col==1||col==0)){
            return true;
        }
        return false;
    }
}
