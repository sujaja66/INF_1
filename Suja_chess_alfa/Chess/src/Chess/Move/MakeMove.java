package Chess.Move;

import Chess.Board.Board;

public class MakeMove {
    final Board newBoard;
    final Move move;
    final boolean legalMove;

    public MakeMove(final Board board, final Move move, final boolean legalMove){
        this.newBoard = board;
        this.move = move;
        this.legalMove = legalMove;
    }

    public boolean getIfIsLegal() {
        return this.legalMove;
    }

    public Board getBoard() {
        return this.newBoard;
    }

    public Move getMove() {
        return this.move;
    }

    public static Move createMove(final Board board, final int currentPosition, final int finalPosition) {
        for (final Move move : board.getAllMoves()) {
            if (move.getPossOfMovedPiece() == currentPosition && move.getFinalPosition() == finalPosition) {
                return move;
            }
        }
        return new Move(null, null, 0, null, null) {
        };
    }

}
