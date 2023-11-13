package com.chess.engine.board;

import com.chess.engine.pieces.Figurka;

public abstract class Policko {

    protected final int poloha;

    private static final Policko[] VOLNE_POLICKO = vsetkyVolnePolicka();

    private static Policko[] vsetkyVolnePolicka() {
        Policko[] volnePolicko = new Policko[64];
        for (int i = 0; i < 64; i++) {
            volnePolicko[i] = new VolnePolicko(i);
        }
        return volnePolicko;
    }


    public static Policko novePolicko(final int poloha, final Figurka figurka) {
        return figurka != null ? new ObsadenePolicko(poloha, figurka) : VOLNE_POLICKO[poloha];
    }

    private Policko(int poloha) {
        this.poloha = poloha;
    }

    public abstract boolean volne();

    public abstract Figurka getFigurka();

    public static final class VolnePolicko extends Policko {

        private VolnePolicko(final int poloha) {
            super(poloha);
        }

        @Override
        public boolean volne() {
            return true;
        }

        @Override
        public Figurka getFigurka() {
            return null;
        }
    }

    public static final class ObsadenePolicko extends Policko {

        private final Figurka figurka;

        private ObsadenePolicko(int poloha, Figurka figurka) {
            super(poloha);
            this.figurka = figurka;
        }

        @Override
        public boolean volne() {
            return false;
        }

        @Override
        public Figurka getFigurka() {
            return this.figurka;
        }
    }
}
