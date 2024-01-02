package chess.Board;

import chess.Piece.Piece;

public abstract class Square {

    protected final int position;
    private static final Square[] freeSquares = freeSquares();

    Square(int position) {
        this.position = position;
    }

    private static Square[] freeSquares() {
        Square[] freeSquares = new Square[64];
        for (int i = 0; i < 64; i++) {
            freeSquares[i] = new FreeSquare(i);
        }

        return freeSquares;
    }

    public static Square newSquare(final int position, final Piece piece) {
        if (piece != null)
            return new OcuppiedSquare(position, piece);
        return new FreeSquare(position);

    }

    public abstract boolean isFree();

    public abstract Piece getPiece();

}