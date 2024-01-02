package chess.Piece;
import java.util.Collection;

import chess.Board.*;
import chess.Move.*;
import chess.Piece.*;

public abstract class Piece {
    protected PieceType piecType;
    protected int position;
    protected Color color;

    Piece(PieceType piecType, int position, Color color) {
        this.color = color;
        this.position = position;
        this.piecType = piecType;
    }

    public int getPosition() {
        return this.position;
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
