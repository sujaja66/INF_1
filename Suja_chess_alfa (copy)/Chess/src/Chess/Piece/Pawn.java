package Chess.Piece;

import java.util.*;

import Chess.Board.*;
import Chess.Move.*;
import Chess.Piece.*;

public class Pawn extends Piece {
    public Pawn(Color color, int position) {
        super(PieceType.PAWN, position, color);
    }

    //TODO: chyba mi promote tah
    //TODO: enpassant
    @Override
    public Collection<Move> getMoves(Board board) {
        final List<Move> posibleMove = new ArrayList<>();
        int finalPosition;
        int dy;
        int nextX;
        int nextY;
        Square finalSquare;
        Square finalAttackSquare1;
        Square finalAttackSquare2;
        final int dx = 0;
        int direction = this.getColor().getDirection();
        final int x = position % 8;
        final int y = position / 8;
        if ((y == 1 || y == 6) && board.getSquare(position + 8 * direction).isFree()) {
            dy = 2;
            nextY = y + dy * direction;
            if (nextY >= 0 && nextY < 8) {
                finalPosition = nextY * 8 + x;
                finalSquare = board.getSquare(finalPosition);
                if (finalPosition >= 0 && finalPosition < 64) {
                    if (finalSquare.isFree()) {
                        posibleMove.add(new Move(board, this, finalPosition, null, null));
                    }
                }
            }
        }
        dy = 1;
        nextY = y + dy * direction;
        if (nextY >= 0 && nextY < 8) {
            finalPosition = nextY * 8 + x;
            finalSquare = board.getSquare(finalPosition);
            if (finalPosition >= 0 && finalPosition < 64) {
                if (finalSquare.isFree()) {
                    posibleMove.add(new Move(board, this, finalPosition, null, null));
                }
                if (x + 1 < 8) {
                    finalAttackSquare1 = board.getSquare(finalPosition + 1);
                    if (!finalAttackSquare1.isFree()) {
                        if (this.color != finalAttackSquare1.getPiece().getColor()) {
                            posibleMove.add(new Move(board, this, finalAttackSquare1.getPosition(), finalAttackSquare1.getPiece(), null));
                        }
                    }
                } 
                if (x - 1 >= 0) {
                    finalAttackSquare2 = board.getSquare(finalPosition - 1);
                    if (!finalAttackSquare2.isFree()) {
                        if (this.color != finalAttackSquare2.getPiece().getColor()) {
                            posibleMove.add(new Move(board, this, finalAttackSquare2.getPosition(), finalAttackSquare2.getPiece(), null));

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

    @Override
    public boolean moved() {
        return this.moved;
    }

    @Override
    public Piece movePiece(final Move move) {
        return new Pawn(move.getMovedPiece().getColor(), move.getFinalPosition());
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