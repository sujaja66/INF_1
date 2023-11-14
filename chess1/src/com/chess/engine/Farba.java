package com.chess.engine;

public enum Farba {
    BIELY {
        @Override
        public int smer() {
            return 1;
        }
    },CIERNY {
        @Override
        public int smer() {
            return -1;
        }
    };

    public abstract int smer();
}
