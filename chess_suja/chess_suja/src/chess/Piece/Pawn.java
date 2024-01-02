package chess.Piece;

import java.util.*;

import chess.Board.*;
import chess.Move.*;
import chess.Piece.*;

public class Pawn extends Piece {
    public Pawn(Color color, int position) {
        super(PieceType.PAWN, position, color);
    }

    @Override
    public Collection<Move> moves(Board board) {
        List<Move> posibleMove = new ArrayList<>();
        int finalPosition;
        int dx[];
        int dy[];
        int direction = this.getColor().getDirection();
        Square finalAttackSquare1;
        Square finalAttackSquare2;
        int x = this.position / 8;
        int y = this.position % 8;
        if (x == 1 || x == 6) {
            dx = new int[] { 2 };
            dy = new int[] { 0 };
            for (int i = 0; i < 1; i++) {
                for (int j = 1; j < 1; j++) {
                    int nextX = x + j * dx[i] * direction;
                    int nextY = y + j * dy[i];
                    if (nextX >= 0 && nextX < 8 && nextY >= 0 && nextY < 8) {
                        int v = nextX * 8 + nextY;
                        if (v >= 0 && v < 64) {
                            finalPosition = nextX * 8 + nextY;
                            Square finalSquare = board.getSquare(finalPosition);
                            Piece piece = finalSquare.getPiece();
                            if (finalSquare.isFree()) {
                                posibleMove.add(new BasicMove(board, this, finalPosition));
                            }
                            finalAttackSquare1 = board.getSquare(finalPosition + 1);
                            if (!finalAttackSquare1.isFree()) {
                                if (this.color != piece.getColor()) {
                                    posibleMove.add(new AttackMove(board, this, finalPosition, piece));
                                }
                            }
                            finalAttackSquare2 = board.getSquare(finalPosition - 1);
                            if (!finalAttackSquare2.isFree()) {
                                if (this.color != piece.getColor()) {
                                    posibleMove.add(new AttackMove(board, this, finalPosition, piece));
                                }
                            }
                        }
                    }
                }
            }
        }
        dx = new int[] { 1 };
        dy = new int[] { 0 };
        for (int i = 0; i < 1; i++) {
            for (int j = 1; j < 1; j++) {
                int nextX = x + j * dx[i] * direction;
                int nextY = y + j * dy[i];
                if (nextX >= 0 && nextX < 8 && nextY >= 0 && nextY < 8) {
                    int v = nextX * 8 + nextY;
                    if (v >= 0 && v < 64) {
                        finalPosition = nextX * 8 + nextY;
                        Square finalSquare = board.getSquare(finalPosition);
                        Piece piece = finalSquare.getPiece();
                        if (finalSquare.isFree()) {
                            posibleMove.add(new BasicMove(board, this, finalPosition));
                        }
                         finalAttackSquare1 = board.getSquare(finalPosition + 1);
                            if (!finalAttackSquare1.isFree()) {
                                if (this.color != piece.getColor()) {
                                    posibleMove.add(new AttackMove(board, this, finalPosition, piece));
                                }
                            }
                            finalAttackSquare2 = board.getSquare(finalPosition - 1);
                            if (!finalAttackSquare2.isFree()) {
                                if (this.color != piece.getColor()) {
                                    posibleMove.add(new AttackMove(board, this, finalPosition, piece));
                                }
                            }
                    }
                }
            }
        }
        // TODO EnPassant
        return posibleMove;
    }
    
    @Override
    public String toString() {
        return this.color.toString() + this.piecType.toString();
    }
}