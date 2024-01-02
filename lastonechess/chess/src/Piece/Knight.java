package chess.Piece;

import java.util.*;

import chess.Board.*;
import chess.Move.*;
import chess.Piece.*;

public class Knight extends Piece {
    public Knight(Color color, int position) {
        super(PieceType.KNIGHT, position, color);
    }

    @Override
    public Collection<Move> moves(Board board) {
        List<Move> posibleMove = new ArrayList<>();
        int finalPosition;
        int x = this.position / 8;
        int y = this.position % 8;
        int[] dx = { 2, 1, -1, -2, -2, -1, 1, 2 };
        int[] dy = { 1, 2, 2, 1, -1, -2, -2, -1 };
        for (int i = 0; i < 8; i++) {
            int nextX = x + dx[i];
            int nextY = y + dy[i];
            if (nextX >= 0 && nextX < 8 && nextY >= 0 && nextY < 8) {
                finalPosition = nextX * 8 + nextY;
                Square finalSquare = board.getSquare(finalPosition);
                Piece piece = finalSquare.getPiece();
                if (finalSquare.isFree()) {
                    posibleMove.add(new BasicMove(board, this, finalPosition));
                } else if (this.color != piece.getColor()) {
                    posibleMove.add(new AttackMove(board, this, finalPosition, piece));
                }
            }
        }

        return posibleMove;
    }
    
    @Override
    public String toString() {
        return this.color.toString() + this.piecType.toString();
    }

}
