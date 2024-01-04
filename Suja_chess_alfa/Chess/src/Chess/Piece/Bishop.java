package Chess.Piece;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import Chess.Board.*;
import Chess.Move.*;
import Chess.Piece.*;

public class Bishop extends Piece {
    public Bishop(final Color color, final int position) {
        super(PieceType.BISHOP, position, color);
    }

    @Override
    public Collection<Move> getMoves(final Board board) {
        final List<Move> posibleMoves = new ArrayList<>();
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
    
    @Override
    public void setMoved() {
        this.moved = true;
    }
    
    @Override
    public boolean moved() {
        return this.moved;
    }

    @Override
    public Piece movePiece(final Move move) {
        return new Bishop(move.getMovedPiece().getColor(), move.getFinalPosition());
    }
    
    @Override
    public String toString() {
        return this.color.toString() + this.pieceType.toString();
    }

    @Override
    public String toStringMini() {
        return this.color.toStringMini() + this.pieceType.toStringMini();
    }

}