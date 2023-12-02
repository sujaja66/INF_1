package com.chess.engine.hrac;

import com.chess.engine.Farba;
import com.chess.engine.board.Doska;
import com.chess.engine.board.Tah;
import com.chess.engine.pieces.Figurka;
import com.chess.engine.pieces.Kral;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public abstract class Hrac {

    protected final Doska doska;
    protected final Kral kral;
    protected  final Collection<Tah> mozneTahy;
    private final boolean check;

    Hrac(final Doska doska, final Collection<Tah> mozneTahy,final Collection<Tah> mozneTahyOponenta ){
        this.doska = doska;
        this.kral = getKral();
        this.mozneTahy = mozneTahy;
        this.check = !Hrac.tahyNaPolicko(this.getKral().polohaFigurky(), mozneTahyOponenta).isEmpty();
    }

    private static Collection<Tah> tahyNaPolicko(int polohaFigurky, Collection<Tah> tahy) {
        final List<Tah> utocneTahy  = new ArrayList<>();
        for(final Tah tah : tahy){
            if(polohaFigurky == tah.vyslednepolicko()){
                 utocneTahy.add(tah);
            }
        }
        return List.copyOf(utocneTahy);
    }

    private Collection<Tah> MozneTahy() {
        return List.copyOf(mozneTahy);
    }

    private Kral getKral() {
        for(final Figurka figurka : aktivneFigurky()){
            if(figurka.getTypFigurky().kral()){
                return (Kral) figurka;
            }
        }
        throw new RuntimeException("WTF!!!!!!!!!");
    }

    public boolean moznyTah(final Tah tah) {
        return this.mozneTahy.contains(tah);
    }

    public boolean check(){
         return this.check;
    }

    public boolean checkMate(){
        return this.check && this.unikovyTah();
    }

    protected boolean unikovyTah() {
        for(final Tah tah : this.mozneTahy)
        {
            final SpravTah pohyb = spravTah(tah);
            if(pohyb.getTah().isDone()){
                return true;
            }
        }
        return false;
    }

    public boolean staleMate(){
        return !this.check && !unikovyTah();
    }

    public boolean castle(){
        return false;
    }

    public SpravTah spravTah(final Tah tah){
        if(!moznyTah(tah)){
            return new SpravTah(this.doska, tah, StavTahu.nespravny_tah);
        }
        final Doska  novaDoska = tah.spravTah();

        final Collection<Tah> utokyNaKrala = Hrac.tahyNaPolicko(novaDoska.hracNaTahu().getOponent().getKral().polohaFigurky(),
                novaDoska.hracNaTahu().MozneTahy());

        if(!utokyNaKrala.isEmpty()){
            return new SpravTah(this.doska, tah, StavTahu.CHECK);
        }

        return new SpravTah(novaDoska, tah, StavTahu.DONE);
    }



    public abstract Collection<Figurka> aktivneFigurky();
    public abstract Farba getFarba();
    public abstract Hrac getOponent();
}
