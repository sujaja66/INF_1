package Move;
import Board.Board;
import Piece.Piece;

public class AttackMove extends Move {
    
    private Piece takenPiece;

    public AttackMove(Board board, Piece piece, int finalPosition, Piece takenPiece) {
        super(board, piece, finalPosition);
        this.takenPiece = takenPiece;

    }

}
