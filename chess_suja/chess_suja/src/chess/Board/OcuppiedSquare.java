package chess.Board;

import chess.Piece.Piece;

public class OcuppiedSquare extends Square{
    private final Piece piece;

    public OcuppiedSquare(final int position, final Piece piece){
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
