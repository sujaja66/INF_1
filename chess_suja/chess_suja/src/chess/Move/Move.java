package chess.Move;

import chess.Board.Board;
import chess.Board.Game;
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

    public int getFinalPosition() {
        return this.finalPosition;
    }

    public Piece getMovedPiece() {
        return this.piece;
    }

    public int getPossOfMovedPiece() {
        return this.piece.getPosition();
    }

    public Game makeMove() {
        final Game game = new Game();
        for (final Piece piece : this.board.getCurrentPlayer().getAllPieces()) {
            if (this.piece.equals(piece))
                game.setPiece(piece);
        }
        for (final Piece piece : this.board.getCurrentPlayer().getOponent().getAllPieces()) {
            game.setPiece(piece);
        }
        game.setPiece(this.piece.getMovedPiece(this));
        game.setNextPlayer(this.board.getCurrentPlayer().getOponent().getColor());
        return game;
    }

}