package com.chess.engine.hrac;

import com.chess.engine.Farba;
import com.chess.engine.board.Doska;
import com.chess.engine.board.Tah;
import com.chess.engine.pieces.Figurka;

import java.util.Collection;
import java.util.List;

public class BielyHrac extends Hrac {
    public BielyHrac(Doska doska, Collection<Tah> bieleMozneTahy, Collection<Tah> ciernemozneTahy) {
        super(doska, bieleMozneTahy, ciernemozneTahy);

    }

    @Override
    public Collection<Figurka> aktivneFigurky() {
        return this.doska.getBieleFigurky();
    }

    @Override
    public Farba getFarba() {
        return Farba.BIELY;
    }

    @Override
    public Hrac getOponent() {
        return this.doska.ciernyHrac();
    }

    public Collection<Tah> mozneTahy() {
        return List.copyOf(mozneTahy);
    }
}
