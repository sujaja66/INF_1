package Chess.Board;

import Chess.Piece.*;

public class FreeSquare extends Square{

    FreeSquare(final int position){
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
