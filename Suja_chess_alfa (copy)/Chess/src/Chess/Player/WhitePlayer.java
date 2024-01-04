package Chess.Player;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import Chess.Board.*;
import Chess.Move.Move;
import Chess.Piece.Piece;

public class WhitePlayer extends Player {

    public WhitePlayer(final Board board, final Collection<Move> playerMoves, final Collection<Move> oponentMoves) {
        super(board, playerMoves, oponentMoves);
    }

    @Override
    public Collection<Piece> getActivePieces() {

        return this.board.getWhitePieces();
    }

    @Override
    public Color getColor() {
        return Color.WHITE;
    }

    @Override
    public Player getOponent() {
        return this.board.getPlayer(getColor());
    }
}
