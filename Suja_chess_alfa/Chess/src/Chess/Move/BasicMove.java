package Chess.Move;

import Chess.Board.Board;
import Chess.Board.Color;
import Chess.Board.Game;
import Chess.Piece.Piece;

public class BasicMove extends Move {

    public BasicMove(Board board, Piece piece, int finalPosition) {
        super(board, piece, finalPosition);
    }

    @Override
    public Board execute() {
        final Game game = new Game();

        for (final Piece piece : this.board.getActivePieces()) {
            if (this.piece.equals(piece)) {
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
