package chess.Piece;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import chess.Board.*;
import chess.Move.*;
import chess.Piece.*;

public class Bishop extends Piece {
    public Bishop(final Color color, final int position) {
        super(PieceType.BISHOP, position, color);
    }

    @Override
    public Collection<Move> moves(final Board board) {
        final List<Move> moznyTah = new ArrayList<>();
        int finalPosition;
        int x = this.position / 8;
        int y = this.position % 8;
        int[] dx = { 1, 1, -1, -1 };
        int[] dy = { 1, -1, -1, 1 };
        for (int i = 0; i < 4; i++) {
            for (int j = 1; j < 8; j++) {
                int nextX = x + j * dx[i];
                int nextY = y + j * dy[i];
                if (nextX >= 0 && nextX < 8 && nextY >= 0 && nextY < 8) {
                    int v = nextX * 8 + nextY;
                    if (v >= 0 && v < 64) {
                        finalPosition = nextX * 8 + nextY;
                        Square finalSquare = board.getSquare(finalPosition);
                        Piece figurka = finalSquare.getPiece();
                        if (finalSquare.isFree()) {
                            moznyTah.add(new BasicMove(board, this, finalPosition));
                        } else if (this.color != figurka.getColor()) {
                            moznyTah.add(new AttackMove(board, this, finalPosition, figurka));
                            j = 8;
                        } else {
                            j = 8;
                        }
                    }
                }
            }
        }
        return moznyTah;
    }

    @Override
    public String toString() {
        return this.color.toString() + this.piecType.toString();
    }
}