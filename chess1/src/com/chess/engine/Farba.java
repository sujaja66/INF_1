package com.chess.engine;

public enum Farba {
    BIELY {
        @Override
        public int smer() {
            return 1;
        }

        @Override
        public boolean biely() {
            return false;
        }
    },CIERNY {
        @Override
        public int smer() {
            return -1;
        }

        @Override
        public boolean biely() {
            return true;
        }
    };

    public abstract int smer();
    public abstract boolean biely();
}
