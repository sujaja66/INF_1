package Chess.Board;


import java.util.HashMap;
import java.util.Map;

import Chess.Piece.*;

public class Square {
    private int position;
    private Piece piece;

    public Square(final int position, final Piece piece) {
        this.position = position;
        this.piece = piece;
    }

    public void setPiece(final Piece piece) {
        this.piece = piece;
    }


    public int getPosition(){
        return this.position;
    }

    public boolean isFree(){
        return this.piece == null;
    };

    public Piece getPiece()
    {
        return this.piece;
    }
}