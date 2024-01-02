package Move;
import Board.Board;
import Piece.Piece;

public class PromoteAttackMove extends Move{
    
    private Piece newPiece;
    private Piece takenPiece;

    public PromoteAttackMove(Board board, Piece piece, int finalPosition, Piece newPiece, Piece takenPiece) {
        super(board, piece, finalPosition);
        this.newPiece = newPiece;
        this.takenPiece = takenPiece;
    }
    
}