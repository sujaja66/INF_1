package Chess.Player;

import java.util.*;

import Chess.Board.*;
import Chess.Move.*;
import Chess.Piece.*;

public abstract class Player {

    protected final Board board;
    protected final King king;
    protected final Collection<Move> moves = new ArrayList<>();
    private final boolean isInCheck;
    private boolean isCheckMate;
    private boolean isStaleMate;

    Player(Board board, Collection<Move> moves, Collection<Move> oponentMoves) {
        this.board = board;
        this.king = getKing();
        this.moves.addAll(moves);
        this.isInCheck = !Player.calculateAttacksOnTile(this.king.getPosition(), oponentMoves).isEmpty();
    }

    private King getKing() {
        for (final Piece piece : getActivePieces()) {
            if (piece.getPieceType() == PieceType.KING)
                return (King) piece;
        }
        throw new RuntimeException("how did u do that???!!!!");
    }

    protected static Collection<Move> calculateAttacksOnTile(int position, Collection<Move> oponentMoves) {
        final List<Move> moves = new ArrayList<Move>();
        for (final Move move : oponentMoves) {
            if (position == move.getFinalPosition())
                moves.add(move);
        }
        return moves;
    }

    public boolean isCheck() {
        return this.isInCheck;
    }

    public boolean isChesckMate() {
        return this.isInCheck && !hasMoves();
    }

    public boolean isStaleMate() {
        return !this.isInCheck && !hasMoves();
    }

    private boolean hasMoves() {
        for (final Move move : this.moves) {
            if (!move.execute().getCurrentPlayer().getOponent().isCheck()) {
                return true;
            }
        }
        return false;
    }

    public Collection<Move> getMoves() {
        return this.moves;
    }

    public abstract Collection<Piece> getActivePieces();

    public abstract Color getColor();

    public abstract Player getOponent();

}
