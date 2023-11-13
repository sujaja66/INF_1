package com.chess.engine.board;

import com.chess.engine.pieces.Figurka;

public abstract class Tah {

    private final Doska doska;
    private final Figurka figurka;
    private final int cielovaPoloha;

    public Tah(final Doska doska, final Figurka figurka, final int cielovaPoloha) {
        this.doska = doska;
        this.cielovaPoloha = cielovaPoloha;
        this.figurka = figurka;
    }

    public static final class NormalnyTah  extends Tah {
        public NormalnyTah(final Doska doska, final Figurka figurka, final int cielovaPoloha){
            super(doska, figurka, cielovaPoloha);
        }
    }

    public static final class UtocnyTah extends Tah {
        final Figurka vyhodenaFigurka;
         public UtocnyTah(final Doska doska, final Figurka figurka, final int cielovaPoloha, final Figurka vyhodenaFigurka){
            super(doska, figurka, cielovaPoloha);
            this.vyhodenaFigurka = vyhodenaFigurka;
        }
    }

}
