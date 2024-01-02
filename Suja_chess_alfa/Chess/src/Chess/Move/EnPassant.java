package Chess.Move;

import Chess.Board.Board;
import Chess.Piece.Piece;

public class EnPassant extends Move {
    
    private Piece takenPiece;

    public EnPassant(Board board, Piece piece, int finalPosition, Piece takenPiece) {
        super(board, piece, finalPosition);
        this.takenPiece = takenPiece;

    }

    @Override
    public Board execute() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'execute'");
    }

}