package Chess.Move;

import Chess.Board.Board;

public class MoveFactory {
    
    private MoveFactory(){
        throw new RuntimeException("Not instantiable");
    }
    
    public static Move createMove(final Board board, final int currentPosition, final int finalPosition){
        for(final Move move : board.getAllMoves()){
            if(move.getPossOfMovedPiece() == currentPosition && move.getFinalPosition() == finalPosition){
                return move;
            }
        }
        return new Move(null, null, 0, null, null){}; //TODO:
    }
    
}
