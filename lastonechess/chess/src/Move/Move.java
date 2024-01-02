package Move;

import Board.Board;
import Piece.Piece;

public class Move {
    private final Board board;
    private final Piece piece;
    private final int finalPosition;

    Move(final Board board, final Piece piece, final int finalPosition){
        this.board = board;
        this.piece = piece;
        this.finalPosition = finalPosition;
    }

    public int getFinalPosition() {
        return this.finalPosition;
    }

    public Piece getMovedPiece() {
        return this.piece;
    }

    public int getPossOfMovedPiece() {
        return this.piece.getPosition();
    }

    //todo game and makeMove() - probably in board class, but idk
}
