package Chess.Move;

import Chess.Board.Board;
import Chess.Piece.Piece;

public abstract class Move {
    protected final Board board;
    protected final Piece piece;
    protected final int finalPosition;

    Move(final Board board, final Piece piece, final int finalPosition){
        this.board = board;
        this.piece = piece;
        this.finalPosition = finalPosition;
    }


    //TODO: zbavit sa tychto metod
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + this.piece.getPosition();
        result = prime * result + this.piece.hashCode();
        return result;
    }

    @Override
    public boolean equals(final Object other) {
        if(this == other){
            return true;
        }
        if(!(other instanceof Move)){
            return false;
        }
        final Move otherMove = (Move) other;
        return getFinalPosition() == otherMove.getFinalPosition() && getMovedPiece().equals(otherMove.getMovedPiece());
    }

    public int getFinalPosition() {
        return this.finalPosition;
    }

    public Piece getMovedPiece() {
        return this.piece;
    }

    public int getPossOfMovedPiece() {
        return this.piece.getPosition();
    }

    public boolean isAttack() {
        return false;
    }

    public boolean isCastle() {
        return false;
    }

    public Piece getTakenPiece() {
        return null;
    }

    public abstract Board execute();

      //todo game and makeMove() - probably in board class, but idk
}
