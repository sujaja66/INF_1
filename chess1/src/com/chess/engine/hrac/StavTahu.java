package com.chess.engine.hrac;

public enum StavTahu {
    DONE{
        @Override
        boolean isDone(){
            return true;
        }
    },
    nespravny_tah {
        @Override
        boolean isDone() {
            return false;
        }
    },CHECK {
        @Override
        boolean isDone() {
            return false;
        }
    };
    abstract boolean isDone();
}
