package chess.Move;
import chess.Board.Board;
import chess.Piece.Piece;

public class Promote extends Move{
    
    private Piece newPiece;

    public Promote(Board board, Piece piece, int finalPosition, Piece newPiece) {
        super(board, piece, finalPosition);
        this.newPiece = newPiece;
    }
    
}
