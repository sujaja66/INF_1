package Piece;
import java.util.Collection;

import Board.*;
import Move.*;
import Piece.*;

public abstract class Piece {
    protected PieceType piecType;
    protected int[] position;
    protected Color color;

    Piece(PieceType piecType, int positionX, final int positionY, Color color) {
        this.color = color;
        this.position = new int[2];
        this.position[0] = positionX;
        this.position[1] = positionY;
        this.piecType = piecType;
    }

    public int getPositionX() {
        return this.position[0];
    }

    public int getPositionY() {
        return this.position[1];
    }

    public Color getColor() {
        return this.color;
    }

    public PieceType getPiecType() {
        return this.piecType;
    }

    public abstract Collection<Move> moves(final Board board);
    
    public abstract String toString();

    public Piece getMovedPiece(Move move) {
        return null;
    }


}
