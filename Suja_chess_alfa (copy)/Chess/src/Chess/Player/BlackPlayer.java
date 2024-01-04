package Chess.Player;

import java.util.ArrayList;
import java.util.Collection;

import Chess.Board.Board;
import Chess.Board.Color;
import Chess.Board.Square;
import Chess.Move.Move;
import Chess.Piece.Piece;

public class BlackPlayer extends Player {

    public BlackPlayer(final Board board, final Collection<Move> playerMoves, final Collection<Move> oponentMoves) {
        super(board, playerMoves, oponentMoves);
    }

    @Override
    public Collection<Piece> getActivePieces() {

        return this.board.getBlackPieces();
    }

    @Override
    public Color getColor() {
        return Color.BLACK;
    }

    @Override
    public Player getOponent() {
        return this.board.getPlayer(getColor());
    }

}
