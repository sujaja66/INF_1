package Chess.Piece;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import Chess.Board.*;
import Chess.Move.*;
import Chess.Piece.*;

public class King extends Piece {
    public King(Color color, int position) {
        super(PieceType.KING, position, color);
    }

    @Override
    public Collection<Move> getMoves(Board board) {
        List<Move> posibleMove = new ArrayList<>();
        int finalPosition;
        int x = this.position / 8;
        int y = this.position % 8;
        int[] dx = { 1, 1, 1, 0, 0, -1, -1, -1 };
        int[] dy = { 0, 1, -1, 1, -1, 0, 1, -1 };
        for (int i = 0; i < 8; i++) {
            for (int j = 1; j < 2; j++) {
                int nextX = x + j * dx[i];
                int nextY = y + j * dy[i];
                if (nextX >= 0 && nextX < 8 && nextY >= 0 && nextY < 8) {
                    int v = nextX * 8 + nextY;
                    if (v >= 0 && v < 64) {
                        finalPosition = nextX * 8 + nextY;
                        Square finalSquare = board.getSquare(finalPosition);
                        Piece piece = finalSquare.getPiece();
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
        return posibleMove;
    }

    public void setMoved() {
        this.moved = true;
    }

    public boolean moved() {
        return this.moved;
    }

    @Override
    public Piece movePiece(final Move move) {
        return new King(move.getMovedPiece().getColor(), move.getFinalPosition());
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