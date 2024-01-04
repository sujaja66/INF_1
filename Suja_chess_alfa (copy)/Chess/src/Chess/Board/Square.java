package Chess.Board;


import java.util.HashMap;
import java.util.Map;

import Chess.Piece.*;

public abstract class Square {
    private int position;
    private static final Map<Integer, FreeSquare> freesquares = freesquares();

    Square(final int position) {
        this.position = position;
    }

    private static Map<Integer, FreeSquare> freesquares() {
        final Map<Integer, FreeSquare> freeSquares = new HashMap<>();
        for (int i = 0; i < 64; i++) {
                freeSquares.put(i, new FreeSquare(i));
        }
        return freeSquares;
    }

    public static Square newSquare(final int position, final Piece piece) {
        if (piece != null)
            return new OccupiedSquare(position, piece);
        return freesquares.get(position);
    }

    public int getPosition(){
        return this.position;
    }

    public abstract boolean isFree();

    public abstract Piece getPiece();
}