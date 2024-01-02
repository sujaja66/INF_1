package com.chess.engine.board;

import com.chess.engine.Farba;
import com.chess.engine.hrac.BielyHrac;
import com.chess.engine.hrac.CiernyHrac;
import com.chess.engine.hrac.Hrac;
import com.chess.engine.pieces.*;

import java.util.*;

public class Doska {

    private final List<Policko> doska;
    private final Collection<Figurka> bieleFigurky;
    private final Collection<Figurka> cierneFigurky;

    private final BielyHrac bielyHrac;
    private final CiernyHrac ciernyHrac;
    private final Hrac hracNaTahu;


    private Doska(Hra hra){
        this.doska = vytvorDosku(hra);
        this.bieleFigurky = getFigurky(this.doska, Farba.BIELY);
        this.cierneFigurky = getFigurky(this.doska, Farba.CIERNY);

        final Collection<Tah> tahBiely = mozneTahy(this.bieleFigurky);
        final Collection<Tah> tahCierny = mozneTahy(this.cierneFigurky);

        this.bielyHrac = new BielyHrac(this, mozneTahy(bieleFigurky), mozneTahy(cierneFigurky));
        this.ciernyHrac = new CiernyHrac(this, mozneTahy(bieleFigurky), mozneTahy(cierneFigurky));
        this.hracNaTahu = hra.nasledujuciTah.vyberHraca(this.bielyHrac, this.ciernyHrac);
    }
    //done
    public Hrac bielyHrac(){
        return this.bielyHrac;
    }
    
    public Hrac ciernyHrac(){
        return this.ciernyHrac; 
    }

    public Hrac hracNaTahu(){
        return this.hracNaTahu;
    }

    private static List<Policko> vytvorDosku(final Hra hra) {
        final Policko[] policko = new Policko[64];
        for (int i = 0; i < 64; i++) {
            policko[i] = Policko.novePolicko(i, hra.rozlozenieDosky.get(i));
        }
        return List.of(policko);
    }

    public static Doska setFigurky(){
        final Hra hra = new Hra();
        hra.nastavFigurky(new Veza(Farba.BIELY, 56));
        hra.nastavFigurky(new Kon(Farba.BIELY, 57));
        hra.nastavFigurky(new Strelec(Farba.BIELY, 58));
        hra.nastavFigurky(new Kral(Farba.BIELY, 59));
        hra.nastavFigurky(new Kralovna(Farba.BIELY, 60));
        hra.nastavFigurky(new Strelec(Farba.BIELY, 61));
        hra.nastavFigurky(new Kon(Farba.BIELY, 62));
        hra.nastavFigurky(new Veza(Farba.BIELY, 63));
        for(int i = 0; i < 8; i++){
            hra.nastavFigurky(new Pesiak(Farba.BIELY, 48 + i));
        }

        hra.nastavFigurky(new Veza(Farba.CIERNY, 0));
        hra.nastavFigurky(new Kon(Farba.CIERNY, 1));
        hra.nastavFigurky(new Strelec(Farba.CIERNY, 2));
        hra.nastavFigurky(new Kral(Farba.CIERNY, 3));
        hra.nastavFigurky(new Kralovna(Farba.CIERNY, 4));
        hra.nastavFigurky(new Strelec(Farba.CIERNY, 5));
        hra.nastavFigurky(new Kon(Farba.CIERNY, 6));
        hra.nastavFigurky(new Veza(Farba.CIERNY, 7));
        for(int i = 0; i < 8; i++){
            hra.nastavFigurky(new Pesiak(Farba.CIERNY, i + 8));
        }
        hra.setNasledujuciTah(Farba.BIELY);
        return hra.hra();
    }

    @Override
    public String toString(){
        final StringBuilder builder = new StringBuilder();
        for(int i = 0; i < 64; i++){
            final String tileText = this.doska.get(i).toString();
            builder.append(String.format("%3s", tileText));
            if ((i + 1) % 8 == 0)
                builder.append(String.format("\n"));
        }
        return builder.toString();
    }


    private Collection<Tah> mozneTahy(final Collection<Figurka> figurky) {
        final List<Tah> moznyTah = new ArrayList<>();

        for(final Figurka figurka : figurky)
        {
            moznyTah.addAll(figurka.mozneTahy(this));
        }
        return moznyTah;
    }

    private static Collection<Figurka> getFigurky(final List<Policko> doska, final Farba farba) {
        final List<Figurka> aktivneFigurky = new ArrayList<>();

        for(final Policko policko : doska){
            if(!policko.volne()){
                final Figurka figurka = policko.getFigurka();
                if(figurka.getFarba() == farba){
                    aktivneFigurky.add(figurka);
                }
            }
        }
        return aktivneFigurky;
    }

    public Policko getPolicko(final int poloha){
        return doska.get(poloha);
    }

    public Collection<Figurka> getCierneFigurky() {
        return this.cierneFigurky;
    }

    public Collection<Figurka> getBieleFigurky() {
        return this.bieleFigurky;
    }

    public Collection<Tah> getTahy()  {

        List<Tah> tahy = new ArrayList<>();
        tahy.addAll(this.bielyHrac.mozneTahy());
        tahy.addAll(this.ciernyHrac.mozneTahy());

        return Collections.unmodifiableCollection(tahy);
    }

    public static class Hra {

        Map<Integer, Figurka> rozlozenieDosky;
        Farba nasledujuciTah;

        public Hra(){
            this.rozlozenieDosky = new HashMap<>();
        }

        public Hra nastavFigurky(final Figurka figurka){
            this.rozlozenieDosky.put(figurka.polohaFigurky(), figurka);
            return this;
        }

        public Hra setNasledujuciTah(final Farba nasledujuciTah){
            this.nasledujuciTah = nasledujuciTah;
            return this;
        }

         public Doska hra(){
             return new Doska(this);
         }
    }
}
