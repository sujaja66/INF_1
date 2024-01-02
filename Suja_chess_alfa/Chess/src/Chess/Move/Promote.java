package Chess.Move;

import Chess.Board.Board;
import Chess.Piece.Piece;

public class Promote extends Move{
    
    private Piece newPiece;

    public Promote(Board board, Piece piece, int finalPosition, Piece newPiece) {
        super(board, piece, finalPosition);
        this.newPiece = newPiece;
    }

    @Override
    public Board execute() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'execute'");
    }
    
}
