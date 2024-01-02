package Chess.Move;

import Chess.Board.Board;
import Chess.Piece.Piece;

public class AttackMove extends Move {

    private Piece takenPiece;

    public AttackMove(Board board, Piece piece, int finalPosition, Piece takenPiece) {
        super(board, piece, finalPosition);
        this.takenPiece = takenPiece;

    }

    @Override
    public int hashCode() {
        return this.takenPiece.hashCode() + super.hashCode();
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        } else if (!(other instanceof AttackMove)) {
            return false;
        } else {
            AttackMove otherAttackMove = (AttackMove) other;
            return super.equals(otherAttackMove) && this.getTakenPiece().equals(otherAttackMove.getTakenPiece());
        }
    }


    //TODO: Implement this method
    @Override
    public Board execute() {
        return null;
    }

    @Override
    public boolean isAttack() {
        return true;
    }

    @Override
    public Piece getTakenPiece() {
        return this.takenPiece;
    }
}
