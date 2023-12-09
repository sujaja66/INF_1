package com.chess.engine.board;

import com.chess.engine.pieces.Figurka;

public abstract class Tah {

    final Doska doska;
    final Figurka figurka;
    final int cielovaPoloha;

    public static Tah ZIADNY_TAH = new ZiadnyTah();

    public Tah(final Doska doska, final Figurka figurka, final int cielovaPoloha) {
        this.doska = doska;
        this.cielovaPoloha = cielovaPoloha;
        this.figurka = figurka;
    }

    @Override
    public int hashCode(){
        final int prime = 31;
        int result = 1;

        result = prime * result + this.cielovaPoloha;
        result = prime * result + this.figurka.hashCode();

        return result;
    }

    @Override
    public boolean equals(final Object other){
        if (this == other)
            return true;
        if (!(other instanceof Tah))
            return true;
        final Tah otherTah = (Tah) other;
        return vyslednepolicko() == otherTah.vyslednepolicko() &&
                getPosunutaFigurka().equals(otherTah.getPosunutaFigurka());
    }

    public int vyslednepolicko() {
        return this.cielovaPoloha;
    }

    public int getPoloha() {
        return this.getPosunutaFigurka().polohaFigurky();
    }

    public Doska spravTah() {
        final Doska.Hra hra = new Doska.Hra();
        for (final Figurka figurka : this.doska.hracNaTahu().aktivneFigurky()) {
            if (!this.figurka.equals(figurka)) {
                hra.nastavFigurky(figurka);
            }
        }
        for (final Figurka figurka : this.doska.hracNaTahu().getOponent().aktivneFigurky()) {
            hra.nastavFigurky(figurka);
        }
        hra.nastavFigurky(this.figurka.posunutaFigurka(this));
        hra.setNasledujuciTah(this.doska.hracNaTahu().getOponent().getFarba());
        return hra.hra();
    }

    public Figurka getPosunutaFigurka() {
        return this.figurka;
    }

    public boolean utok(){
        return false;
    }

    public boolean castling(){
        return false;
    }
    public Figurka getFigurkaZautocena(){
        return null;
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

    public abstract class Castling extends Tah {

        public Castling(Doska doska, Figurka figurka, int cielovaPoloha) {
            super(doska, figurka, cielovaPoloha);
        }
    }

    public static final class ZiadnyTah extends Tah {

        public ZiadnyTah() {
            super(null, null, -1);
        }

        @Override
        public Doska spravTah() {
            throw new RuntimeException("tah je null");
        }
    }

    public static class NovyTah {
        private NovyTah() {
            throw new RuntimeException("not smth");
        }

        public static Tah novyTah(final Doska doska, final int poloha, final int cielovaPoloha) {

            for (final Tah tah : doska.getTahy()) {
                if (tah.getPoloha() == poloha && tah.vyslednepolicko() == cielovaPoloha) {
                    return tah;
                }
            }
            return ZIADNY_TAH;
        }
    }
}
