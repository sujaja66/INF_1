package Chess.Move;

import Chess.Board.Board;
import Chess.Board.Game;
import Chess.Piece.Piece;

public class Castle extends Move {
    private final Piece rook;
    private final int rookPosition;
    private final int rookMove;

    public Castle(final Board board, final Piece piece, final int finalPosition, final Piece rook, final int rookPosition,
            final int rookMove) {
        super(board, piece, finalPosition);
        this.rook = rook;
        this.rookPosition = rookPosition;
        this.rookMove = rookMove;
    }

    public Piece getRook() {
        return this.rook;
    }

    @Override
    public boolean isCastle() {
        return true;
    }

    @Override
    public Board execute() {
        final Game game = new Game();
        for (final Piece piece : this.board.getActivePieces()) {
            if (this.piece.equals(piece) || this.rook.equals(piece)) {
                game.setPiece(piece.movePiece(this));
                piece.setMoved();
            } else {
                game.setPiece(piece);
            }
        }
        game.setCurrentPlayer(this.board.getCurrentPlayer().getOponent().getColor());

        return game.setGame();
    }

}
