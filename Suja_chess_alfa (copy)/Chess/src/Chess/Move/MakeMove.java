package Chess.Move;

import Chess.Board.Board;

public class MakeMove {
    final Board newBoard;
    final Move move;
    final MoveStatus status;

    public MakeMove(final Board board, final Move move, final MoveStatus status){
        this.newBoard = board;
        this.move = move;
        this.status = status;
    }

    public MoveStatus getStatus() {
        return this.status;
    }

    public Board getBoard() {
        return this.newBoard;
    }
}
