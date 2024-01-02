package chess.Board;

import chess.Piece.Piece;

public class FreeSquare extends Square {

    public FreeSquare(final int position) {
        super(position);
    }

    @Override
    public boolean isFree() {
        return true;
    }

    @Override
    public Piece getPiece() {
        return null;
    }
    
    
}
