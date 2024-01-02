package chess.Player;

public enum MoveState {
    DONE{
        @Override
        boolean isDone(){
            return true;
        }
    }
    ,CHECK {
        @Override
        boolean isDone() {
            return false;
        }
    };
    abstract boolean isDone();
}
