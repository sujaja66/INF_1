package Chess.Player;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import Chess.Board.Board;
import Chess.Board.Color;
import Chess.Move.MakeMove;
import Chess.Move.Move;
import Chess.Move.MoveStatus;
import Chess.Piece.King;
import Chess.Piece.Piece;
import Chess.Piece.PieceType;

public abstract class Player {

    protected final Board board;
    protected final King king;
    protected final Collection<Move> moves;
    private final boolean isInCheck;

    Player(Board board, Collection<Move> moves, Collection<Move> oponentMoves) {
        this.board = board;
        this.king = getKing();
        this.moves = new ArrayList<>(); //TODO: toto budem asi prerabat ak budem prerabat castlemove
        this.moves.addAll(moves);
        this.moves.addAll(calculateKingCastles(moves, oponentMoves));
        this.isInCheck = !Player.calculateAttacksOnTile(this.king.getPosition(), oponentMoves).isEmpty();
    }

    private King getKing() {
        for (final Piece piece : getActivePieces()) {
            if (piece.getPieceType() == PieceType.KING)
                return (King) piece;
        }
        throw new RuntimeException("how did u do that???!!!!");
    }

    public boolean legalMove(final Move move) {
        return this.moves.contains(move);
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
            final MakeMove newMove = makeMove(move);
            if (newMove.getStatus().isDone())
                return true;

        }

        return false;
    }

    public boolean getCastle() {
        // TODO castle
        return false;
    }

    public Collection<Move> getMoves() {
        return this.moves;
    }

    // TODO make move
    // TODO nechcem mat tuto jebnutu classu takze to budem musiet asi presunut dade
    // ale tf nepaci sa mi to ako to ten typek robi
    public MakeMove makeMove(final Move move) {
        if (!legalMove(move)) {
            return new MakeMove(this.board, move, MoveStatus.ILLEGAL_MOVE);
        }
        final Board newBoard = move.execute();
        final Collection<Move> kingAttacks = Player.calculateAttacksOnTile(
                newBoard.getCurrentPlayer().getOponent().getKing().getPosition(),
                newBoard.getCurrentPlayer().getMoves());

        if (!kingAttacks.isEmpty()) {
            return new MakeMove(this.board, move, MoveStatus.LEAVES_PLAYER_IN_CHECK);
        }

        return new MakeMove(newBoard, move, MoveStatus.DONE);
    }

    public abstract Collection<Piece> getActivePieces();

    public abstract Color getColor();

    public abstract Player getOponent();

    protected abstract Collection<Move> calculateKingCastles(final Collection<Move> myLegalMoves, final Collection<Move> oponentLegalMoves);
}
