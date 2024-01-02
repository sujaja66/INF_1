package Chess.Move;

import Chess.Board.Board;
import Chess.Piece.Piece;

public class PromoteAttack extends Move{
    
    private Piece newPiece;
    private Piece takenPiece;

    public PromoteAttack(Board board, Piece piece, int finalPosition, Piece newPiece, Piece takenPiece) {
        super(board, piece, finalPosition);
        this.newPiece = newPiece;
        this.takenPiece = takenPiece;
    }

    @Override
    public Board execute() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'execute'");
    }
    
}
