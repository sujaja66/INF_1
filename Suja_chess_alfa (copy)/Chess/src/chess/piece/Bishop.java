package chess.piece;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import chess.board.Board;
import chess.board.Color;
import chess.board.Square;
import chess.move.Move;

/**
 * Trieda reprezentujúca figúkru strelca v šachovej hre.
 */
public class Bishop extends Piece {
    /**
     * Konštruktor pre vytvorenie strelca s danou farbou a pozíciou.
     *
     * @param color    farba strelca
     * @param position pozícia strelca
     */
    public Bishop(final Color color, final int position) {
        super(PieceType.BISHOP, position, color);
    }

    /**
     * @param board šachová doska
     * @return možné ťahy strelca
     */
    @Override
    public Collection<Move> getMoves(final Board board) {
        final List<Move> posibleMoves = new ArrayList<>();
        int finalPosition;
        final int x = this.position / 8;
        final int y = this.position % 8;
        final int[] dx = { 1, 1, -1, -1 };
        final int[] dy = { 1, -1, -1, 1 };
        for (int i = 0; i < 4; i++) {
            for (int j = 1; j < 8; j++) {
                final int nextX = x + j * dx[i];
                final int nextY = y + j * dy[i];
                if (nextX >= 0 && nextX < 8 && nextY >= 0 && nextY < 8) {
                    final int v = nextX * 8 + nextY;
                    if (v >= 0 && v < 64) {
                        finalPosition = nextX * 8 + nextY;
                        final Square finalSquare = board.getSquare(finalPosition);
                        final Piece figurka = finalSquare.getPiece();
                        if (finalSquare.isFree()) {
                            posibleMoves.add(new Move(board, this, finalPosition, null, null));
                        } else if (this.color != figurka.getColor()) {
                            posibleMoves.add(new Move(board, this, finalPosition, finalSquare.getPiece(), null));
                            j = 8;
                        } else {
                            j = 8;
                        }
                    }
                }
            }
        }
        return posibleMoves;
    }
    
    /**
     * @param move ťah strelca
     * @return nový strelec po vykonaní ťahu
     */
    @Override
    public Piece movePiece(final Move move) {
        return new Bishop(move.getMovedPiece().getColor(), move.getFinalPosition());
    }
    
    /**
     * @return reťazcová reprezentácia figúry
     */
    @Override
    public String toString() {
        return this.color.toString() + this.pieceType.toString();
    }

    /**
     * @return skrátená reťazcová reprezentácia figúry
     */
    @Override
    public String toStringMini() {
        return this.color.toStringMini() + this.pieceType.toStringMini();
    }

}