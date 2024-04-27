package chess.piece;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import chess.board.Board;
import chess.board.Color;
import chess.board.Square;
import chess.move.Move;

/**
 * Trieda reprezentujúca figúru kráľovnej v šachovacej hre.
 */
public class Queen extends Piece {
    /**
     * Konštruktor pre vytvorenie kráľovnej s danou farbou a pozíciou.
     *
     * @param color    farba kráľovnej
     * @param position pozícia kráľovnej
     */
    public Queen(final Color color, final int position) {
        super(PieceType.QUEEN, position, color);
    }

    /**
     * @param board šachová doska
     * @return možné ťahy Kráľovnej
     */
    @Override
    public Collection<Move> getMoves(final Board board) {
        final List<Move> possibleMove = new ArrayList<>();
        int finalPosition;
        final int x = this.position / 8;
        final int y = this.position % 8;
        final int[] dx = { 1, -1, 0, 0, 1, 1, -1, -1 };
        final int[] dy = { 0, 0, 1, -1, 1, -1, -1, 1 };
        for (int i = 0; i < 8; i++) {
            for (int j = 1; j < 8; j++) {
                final int nextX = x + j * dx[i];
                final int nextY = y + j * dy[i];
                if (nextX >= 0 && nextX < 8 && nextY >= 0 && nextY < 8) {
                    final int v = nextX * 8 + nextY;
                    if (v >= 0 && v < 64) {
                        finalPosition = nextX * 8 + nextY;
                        final Square finalSquare = board.getSquare(finalPosition);
                        final Piece piece = finalSquare.getPiece();
                        if (finalSquare.isFree()) {
                            possibleMove.add(new Move(board, this, finalPosition, null, null));
                        } else if (this.color != piece.getColor()) {
                            possibleMove.add(new Move(board, this, finalPosition, finalSquare.getPiece(), null));
                            j = 8;
                        } else {
                            j = 8;
                        }

                    }
                }
            }
        }
        return possibleMove;
    }
    
    /**
     * @param move ťah kráľovnej
     * @return nová kráľovná po vykonaní ťahu
     */
    @Override
    public Piece movePiece(final Move move) {
        return new Queen(move.getMovedPiece().getColor(), move.getFinalPosition());
    }

    /**
     * @return reťazcová reprezentácia kráľovnej
     */
    @Override
    public String toString() {
        return this.color.toString() + this.pieceType.toString();
    }

    /**
     * @return skrátená reťazcová reprezentácia kráľovnej
     */
    @Override
    public String toStringMini() {
        return this.color.toStringMini() + this.pieceType.toStringMini();
    }
}