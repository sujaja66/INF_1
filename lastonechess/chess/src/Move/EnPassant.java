package Move;
import Board.Board;
import Piece.Piece;

public class EnPassant extends Move {
    
    private Piece takenPiece;

    public EnPassant(Board board, Piece piece, int finalPosition, Piece takenPiece) {
        super(board, piece, finalPosition);
        this.takenPiece = takenPiece;

    }

}