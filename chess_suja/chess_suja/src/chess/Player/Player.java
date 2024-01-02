package chess.Player;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import chess.Board.Board;
import chess.Board.Color;
import chess.Move.Move;
import chess.Piece.King;
import chess.Piece.Piece;
import chess.Piece.PieceType;

public abstract class Player {

    protected final Board board;
    protected final King king;
    protected final Collection<Move> possibleMoves;
    private final boolean check;

    public Player(final Board board, final Collection<Move> possibleMoves,
            final Collection<Move> opponentPossibleMoves) {
        this.board = board;
        this.king = getKing();
        this.possibleMoves = possibleMoves;
        this.check = isCheck(this.king.getPosition(), opponentPossibleMoves);
    }

    private King getKing() {
        for (final Piece kingPiece : getAllPieces()) {
            if (kingPiece.getPiecType() == PieceType.KING)
                return (King) kingPiece;
        }

        throw new RuntimeException("There is NO kikng");
    }

    public boolean isPossibleMove(final Move move) {
        return this.getPossibleMoves().contains(move);
    }

    public boolean getCheck() {
        return this.check;
    }

    public boolean isCheckMate() {
        return this.check && this.run();
    }

    private boolean run() {

        for (final Move runningMove : this.possibleMoves) {
            final MakeMove move = makeMove(runningMove);
            if (move.getMove().isDone()) {
                return true;
            }
        }
        return false;
    }

    private boolean isCheck(final int positionOfKing, final Collection<Move> opponentMoves) {
        final List<Move> moves = new ArrayList<>();
        for (final Move move : opponentMoves) {
            if (positionOfKing == move.getFinalPosition())
                moves.add(move);
        }

        return !moves.isEmpty();
    }

    public Collection<Move> getPossibleMoves() {
        return List.copyOf(possibleMoves);
    }

    
    private MakeMove makeMove(Move runningMove) {
        if (!isPossibleMove(runningMove)) {
            return new makeMove(this.board, runningMove, MoveState.);
        }
        final Doska novaDoska = move.spravTah();

        final Collection<Tah> utokyNaKrala = Hrac.tahyNaPolicko(
                novaDoska.hracNaTahu().getOponent().getKral().polohaFigurky(),
                novaDoska.hracNaTahu().MozneTahy());

        if (!utokyNaKrala.isEmpty()) {
            return new makeMove(this.board, move, StavTahu.CHECK);
        }

        return new makeMove(novaDoska, move, StavTahu.DONE);
    }
    
    public abstract Collection<Piece> getAllPieces();
    
    public abstract Player getOponent();

    public abstract Color getColor();

}
