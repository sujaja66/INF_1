package com.chess.engine.board;

import com.chess.engine.pieces.Figurka;

public abstract class Tah {

     final Doska doska;
     final Figurka figurka;
     final int cielovaPoloha;

    public Tah(final Doska doska, final Figurka figurka, final int cielovaPoloha) {
        this.doska = doska;
        this.cielovaPoloha = cielovaPoloha;
        this.figurka = figurka;
    }

    public int vyslednepolicko() {
        return this.cielovaPoloha;
    }

    public abstract Doska spravTah();

    public Figurka getPosunutaFigurka(){
        return this.figurka;
    }

    public static final class NormalnyTah extends Tah {
        public NormalnyTah(final Doska doska, final Figurka figurka, final int cielovaPoloha) {
            super(doska, figurka, cielovaPoloha);
        }

        @Override
        public Doska spravTah() {
            final Doska.Hra hra = new Doska.Hra();
            for(final Figurka figurka: this.doska.hracNaTahu().aktivneFigurky()){
                if(!this.figurka.equals(figurka)){
                    hra.nastavFigurky(figurka);
                }
            }
            for(final Figurka figurka : this.doska.hracNaTahu().getOponent().aktivneFigurky()){
                hra.nastavFigurky(figurka);
            }
            hra.nastavFigurky(this.figurka.posunutaFigurka(this));
            hra.setNasledujuciTah(this.doska.hracNaTahu().getOponent().getFarba());
            return hra.hra();
        }
    }

    public static final class UtocnyTah extends Tah {
        private final Figurka vyhodenaFigurka;

        public UtocnyTah(final Doska doska, final Figurka figurka, final int cielovaPoloha,
                final Figurka vyhodenaFigurka) {
            super(doska, figurka, cielovaPoloha);
            this.vyhodenaFigurka = vyhodenaFigurka;
        }

        @Override
        public Doska spravTah() {
            return null;
        }
    }

    public static final class PromoteTah extends Tah {
        private final Figurka novaFigurka;

        public PromoteTah(final Doska doska, final Figurka figurka, final int cielovaPoloha,
                final Figurka novaFigurka) {
            super(doska, figurka, cielovaPoloha);
            this.novaFigurka = novaFigurka;
        }

        @Override
        public Doska spravTah() {
            return null;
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

        @Override
        public Doska spravTah() {
            return null;
        }
    }

    public static final class EnPassant extends Tah {
        final Figurka vyhodenaFigurka;

        public EnPassant(final Doska doska, final Figurka figurka, final int cielovaPoloha,
                final Figurka vyhodedenFigurka) {
            super(doska, figurka, cielovaPoloha);
            this.vyhodenaFigurka = vyhodedenFigurka;
        }

        @Override
        public Doska spravTah() {
            return null;
        }
    }
}
