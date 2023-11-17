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

    public static final class NormalnyTah extends Tah {
        public NormalnyTah(final Doska doska, final Figurka figurka, final int cielovaPoloha) {
            super(doska, figurka, cielovaPoloha);
        }
    }

    public static final class UtocnyTah extends Tah {
        private final Figurka vyhodenaFigurka;

        public UtocnyTah(final Doska doska, final Figurka figurka, final int cielovaPoloha,
                final Figurka vyhodenaFigurka) {
            super(doska, figurka, cielovaPoloha);
            this.vyhodenaFigurka = vyhodenaFigurka;
        }
    }

    public static final class PromoteTah extends Tah {
        private final Figurka novaFigurka;

        public PromoteTah(final Doska doska, final Figurka figurka, final int cielovaPoloha,
                final Figurka novaFigurka) {
            super(doska, figurka, cielovaPoloha);
            this.novaFigurka = novaFigurka;
        }
    }

    public static final class PromoteUtocnyTah extends Tah {
        final Figurka novaFigurka;
        final Figurka vyhodenaFigurka;

        public PromoteUtocnyTah(final Doska doska, final Figurka figurka, final int cielovaPoloha,
                final Figurka novaFigurka, final Figurka vyhodenaFigurka) {
            super(doska, figurka, cielovaPoloha);
            this.novaFigurka = novaFigurka;
            this.vyhodenaFigurka = vyhodenaFigurka;
        }
    }

    public static final class EnPassant extends Tah {
        final Figurka vyhodenaFigurka;

        public EnPassant(final Doska doska, final Figurka figurka, final int cielovaPoloha,
                final Figurka vyhodedenFigurka) {
            super(doska, figurka, cielovaPoloha);
            this.vyhodenaFigurka = vyhodedenFigurka;
        }

    }
}
