package Chess.Piece;

import java.util.Collection;

import Chess.Board.*;
import Chess.Move.*;
import Chess.Piece.*;

public abstract class Piece {
    protected PieceType pieceType;
    protected int position;
    protected Color color;
    protected boolean moved;
    private final int hashCode;

    Piece(PieceType piecType, int position, Color color) {
        this.color = color;
        this.position = position;
        this.pieceType = piecType;
        this.hashCode = computeHashCode();
    }

    private int computeHashCode() {
        int result = this.pieceType.hashCode();
        result = 31 * result + this.position;
        result = 31 * result + this.color.hashCode();
        return result;
    }

    public int getPosition() {
        return this.position;
    }

    public Color getColor() {
        return this.color;
    }

    public PieceType getPieceType() {
        return this.pieceType;
    }


    //TODO: zbavit sa tychto metod
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Piece)) {
            return false; 
        }
        final Piece otherPiece = (Piece) other;
        return this.position == otherPiece.getPosition() && this.pieceType == otherPiece.getPieceType() && this.color == otherPiece.getColor();
    }

    @Override
    public int hashCode() {
        
        return this.hashCode;
    }

    public abstract Collection<Move> getMoves(final Board board);

    public abstract Piece movePiece(Move move);

    public abstract String toString();

    public abstract String toStringMini();

    public abstract boolean moved();

    public abstract void setMoved();

}
