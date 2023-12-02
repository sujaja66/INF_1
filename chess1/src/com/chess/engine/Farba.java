package com.chess.engine;

import com.chess.engine.hrac.BielyHrac;
import com.chess.engine.hrac.CiernyHrac;
import com.chess.engine.hrac.Hrac;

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

        @Override
        public Hrac vyberHraca(final BielyHrac bielyHrac, final CiernyHrac ciernyHrac) {
            return bielyHrac;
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

        @Override
        public Hrac vyberHraca(final BielyHrac bielyHrac, final CiernyHrac ciernyHrac) {
            return ciernyHrac;
        }
    };

    public abstract int smer();
    public abstract boolean biely();

    public abstract Hrac vyberHraca(final BielyHrac bielyHrac, final CiernyHrac ciernyHrac);
}
