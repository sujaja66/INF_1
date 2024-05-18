package chess.piece;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import chess.board.Board;
import chess.board.Color;
import chess.board.Square;
import chess.move.Move;

/**
 * Trieda reprezentujúca figúkru Kráľ v šachovej hre.
 */
public class King extends Piece {

    private final boolean hasMoved;

    /**
     * Konštruktor pre vytvorenie Kráľa s danou farbou a pozíciou.
     * 
     * @param color    farba kraľa
     * @param position pozícia kraľa
     */
    public King(final Color color, final int position, final boolean hasMoved) {
        super(PieceType.KING, position, color);
        this.hasMoved = hasMoved;
    }

    /**
     * @param move ťah krala
     * @return nový kráľ po vykonaní ťahu
     */
    @Override
    public Piece movePiece(final Move move) {
        return new King(move.getMovedPiece().getColor(), move.getFinalPosition(), true);
    }

    /**
     * @param board šachová doska
     * @return možné ťahy veže
     */
    @Override
    public Collection<Move> getMoves(final Board board) {
        final List<Move> posibleMove = new ArrayList<>();
        int finalPosition;
        final int x = this.position / 8;
        final int y = this.position % 8;
        final int[] dx = { 1, 1, 1, 0, 0, -1, -1, -1 };
        final int[] dy = { 0, 1, -1, 1, -1, 0, 1, -1 };
        for (int i = 0; i < 8; i++) {
            for (int j = 1; j < 2; j++) {
                final int nextX = x + j * dx[i];
                final int nextY = y + j * dy[i];
                if (nextX >= 0 && nextX < 8 && nextY >= 0 && nextY < 8) {
                    final int v = nextX * 8 + nextY;
                    if (v >= 0 && v < 64) {
                        finalPosition = nextX * 8 + nextY;
                        final Square finalSquare = board.getSquare(finalPosition);
                        final Piece piece = finalSquare.getPiece();
                        if (finalSquare.isFree()) {
                            posibleMove.add(new Move(board, this, finalPosition, null, null));
                        } else if (this.color != piece.getColor()) {
                            posibleMove.add(new Move(board, this, finalPosition, finalSquare.getPiece(), null));
                            j = 2;
                        } else {
                            j = 2;
                        }

                    }
                }
            }
        }
        if (!hasMoved) {
            final List<Square> squaresRight = new ArrayList<>();
            final List<Square> squaresLeft = new ArrayList<>();
            for (int i = 1; i < 3; i++) {
                final var square = board.getSquare(this.position + i);
                if (!square.isFree()) {
                    break;
                }
                squaresRight.add(square);
            }
            for (int i = 1; i < 4; i++) {
                final var square = board.getSquare(this.position - i);
                if (!square.isFree()) {
                    break;
                }
                squaresLeft.add(square);

            }

            if (squaresRight.size() == 2) {
                posibleMove.add(new Move(board, this, this.position + 2, new Rook(this.color, this.position + 1, true),
                        true, (Rook) board.getSquare(this.position + 3).getPiece()));
            }
            if (squaresRight.size() == 3) {
                posibleMove.add(new Move(board, this, this.position - 2, new Rook(this.color, this.position - 1, true),
                        true, (Rook) board.getSquare(this.position - 4).getPiece()));
            }
        }
        return posibleMove;
    }

    /**
     * @return reťazcová reprezentácia figúry Kráľ
     */
    @Override
    public String toString() {
        return this.color.toString() + this.pieceType.toString();
    }

    /**
     * @return skrátená reťazcová reprezentácia figúry Kráľ
     */
    @Override
    public String toStringMini() {
        return this.color.toStringMini() + this.pieceType.toStringMini();
    }
}