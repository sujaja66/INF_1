package Chess.Move;

import Chess.Board.Board;
import Chess.Board.Game;
import Chess.Piece.Piece;

public class Move {
    private final Board board;
    private final Piece movingPiece;
    private final Piece takenPiece;
    private final Piece newPiece;
    private final int finalPosition;

    public Move(final Board board, final Piece movingPiece, final int finalPosition, final Piece takenPiece,
            final Piece newPiece) {
        this.board = board;
        this.movingPiece = movingPiece;
        this.finalPosition = finalPosition;
        this.takenPiece = takenPiece;
        this.newPiece = newPiece;
    }

    public int getFinalPosition() {
        return this.finalPosition;
    }

    public Piece getMovedPiece() {
        return this.movingPiece;
    }

    public int getPossOfMovedPiece() {
        return this.movingPiece.getPosition();
    }

    public Piece getTakenPiece() {
        return takenPiece;
    }

    public Board execute() { // TODO: promote
        final Game game = new Game();
        game.setCurrentPlayer(this.board.getCurrentPlayer().getOponent().getColor());
        if (takenPiece != null) {
            for (final Piece piece : this.board.getActivePieces()) {
                if (this.takenPiece.equals(piece)) {
                    game.removePiece(takenPiece);
                }
            }
        }
        for (final Piece piece : this.board.getActivePieces()) {
            if (this.movingPiece.equals(piece)) {
                game.setPiece(piece.movePiece(this));

                game.setPiece(piece.movePiece(this));
                piece.setMoved();
            } else if (!piece.equals(this.takenPiece)) {
                game.setPiece(piece);
            }
        }

        return game.setGame();

    }

}
