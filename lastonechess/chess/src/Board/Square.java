package Board;

import Piece.Piece;

public abstract class Square {
    private int[] position = new int[2];
    private static final Square[] freesquares = freesquares();

    Square(final int x, final int y) {
        this.position[1] = x;
        this.position[2] = y;
    }

    private static Square[] freesquares() {
        Square[] freeSquares = new Square[64];
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                freeSquares[i * 8 + j] = new FreeSquare(i, j);
            }
        }
        return freeSquares;
    }

    public static Square newSquare(final int x, final int y, final Piece piece) {
        if (piece != null)
            return new OccupiedSquare(x, y, piece);
        return new FreeSquare(x, y);

    }

    public abstract boolean isFree();

    public abstract Piece getPiece();
}