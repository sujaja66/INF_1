package com.chess.engine.pieces;

import com.chess.engine.Farba;
import com.chess.engine.board.Doska;
import com.chess.engine.board.Tah;

import java.util.Collection;

public abstract class Figurka {

    protected final int poloha;
    protected final Farba farba;

    Figurka(final int poloha, final Farba farba) {
        this.farba = farba;
        this.poloha = poloha;
    }

    public int polohaFigurky() {
        return this.poloha;
    }

    public Farba getFarba() {
        return this.farba;
    }

    public abstract Collection<Tah> mozneTahy(final Doska doska);

    public enum typFigurky {

        PESIAK("P"), KON("N"), VEZA("R"),
        STRELEC("B"), KRAL("K"), KRALOVNA("Q");

        private String figurka;

        typFigurky(final String figurka) {
            this.figurka = figurka;
        }
        
        @Override
    public String toString() {
        return this.figurka;
    }
    }

    

}
