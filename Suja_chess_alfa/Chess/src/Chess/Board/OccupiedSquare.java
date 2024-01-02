package Chess.Board;

import Chess.Piece.*;

public class OccupiedSquare extends Square {
    private final Piece piece;
    
    OccupiedSquare(final int position, final Piece piece) {
        super(position);
        this.piece = piece;
    }


    @Override
    public boolean isFree() {
        return false;
    }

    @Override
    public Piece getPiece() {
        return this.piece;
    }
    
}
