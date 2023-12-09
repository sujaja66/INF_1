package chess.Move;
import chess.Board.Board;
import chess.Piece.Piece;

public class AttackMove extends Move {
    
    private Piece takenPiece;

    public AttackMove(Board board, Piece piece, int finalPosition, Piece takenPiece) {
        super(board, piece, finalPosition);
        this.takenPiece = takenPiece;

    }

}
