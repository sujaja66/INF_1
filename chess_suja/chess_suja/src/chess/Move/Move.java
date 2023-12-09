package chess.Move;

import chess.Board.Board;
import chess.Piece.Piece;

public abstract class Move {

    protected Board board;
    protected Piece piece;
    protected int finalPosition;

    public Move(Board board, Piece piece, int finalPosition) {
        this.board = board;
        this.finalPosition = finalPosition;
        this.piece = piece;
    }

}
