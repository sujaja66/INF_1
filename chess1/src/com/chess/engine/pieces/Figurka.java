package com.chess.engine.pieces;

import com.chess.engine.Farba;
import com.chess.engine.board.Doska;
import com.chess.engine.board.Tah;

import java.util.Collection;

public abstract class Figurka {
    protected final TypFigurky typFigurky;
    protected final int poloha;
    protected final Farba farba;

    Figurka(final TypFigurky typFigurky, final int poloha, final Farba farba) {
        this.farba = farba;
        this.poloha = poloha;
        this.typFigurky = typFigurky;
    }
    public int polohaFigurky() {
        return this.poloha;
    }

    public Farba getFarba() {
        return this.farba;
    }

    public TypFigurky getTypFigurky(){
        return this.typFigurky;
    }

    public abstract Collection<Tah> mozneTahy(final Doska doska);

    public abstract Figurka posunutaFigurka(Tah tah); 

    public enum TypFigurky {

        PESIAK("P") {
            @Override
            public boolean kral(){
                return false;
            }
        }
        , KON("N") {
            @Override
            public boolean kral() {
                return false;
            }
        }, VEZA("R") {
            @Override
            public boolean kral() {
                return false;
            }
        },
        STRELEC("B") {
            @Override
            public boolean kral() {
                return false;
            }
        }, KRAL("K") {
            @Override
            public boolean kral() {
                return true;
            }
        }, KRALOVNA("Q") {
            @Override
            public boolean kral() {
                return false;
            }
        };

        private String figurka;

        TypFigurky(final String figurka) {
            this.figurka = figurka;
        }
        
        @Override
    public String toString() {
        return this.figurka;
    }
        public abstract boolean kral();
    }


}
