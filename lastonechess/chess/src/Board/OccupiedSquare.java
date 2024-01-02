package Board;

import Piece.Piece;

public class OccupiedSquare extends Square {
    private final Piece piece;
    
    OccupiedSquare(final int x, final int y, final Piece piece) {
        super(x,y);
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
