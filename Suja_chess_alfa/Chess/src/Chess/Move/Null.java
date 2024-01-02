package Chess.Move;

import Chess.Board.Board;
import Chess.Piece.Piece;

public class Null extends Move{
    private Piece takenPiece;

    Null() {
        super(null, null, -1);
        
    }

    @Override
    public Board execute() {
        throw new RuntimeException("Cannot execute null move");
    }
    
}
