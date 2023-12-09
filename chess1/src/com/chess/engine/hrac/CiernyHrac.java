package com.chess.engine.hrac;

import com.chess.engine.Farba;
import com.chess.engine.board.Doska;
import com.chess.engine.board.Tah;
import com.chess.engine.pieces.Figurka;

import java.util.Collection;
import java.util.List;

public class CiernyHrac extends Hrac {
    public CiernyHrac(Doska doska, Collection<Tah> bieleMozneTahy, Collection<Tah> cierneMozneTahy) {
        super(doska, cierneMozneTahy, bieleMozneTahy);

    }

    @Override
    public Collection<Figurka> aktivneFigurky() {
        return this.doska.getCierneFigurky();
    }

    @Override
    public Farba getFarba() {
        return Farba.CIERNY;
    }

    @Override
    public Hrac getOponent() {
        return this.doska.bielyHrac();
    }

    public Collection<Tah> mozneTahy() {
        return List.copyOf(mozneTahy);
    }
}
