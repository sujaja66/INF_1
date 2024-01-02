package chess.Player;

import chess.Board.Board;
import chess.Move.Move;

public class MakeMove {
    private final MoveState moveState;
    private final Board newBoard;
    private final Move move;

    MakeMove(final MoveState moveState, final Board newBoard, final Move move) {
        this.moveState = moveState;
        this.newBoard = newBoard;
        this.move = move;
    }

    public MoveState getMove() {
        return this.moveState;
    }

}
