package com.chess.engine.hrac;

import com.chess.engine.board.Doska;
import com.chess.engine.board.Tah;

import java.util.concurrent.Future;

public class SpravTah {
    private final Doska novaDoska;
    private final Tah tah;
    private final StavTahu stavTahu;

    public SpravTah(final Doska novaDoska, final Tah tah, final StavTahu stavTahu){
        this.novaDoska = novaDoska;
        this.tah = tah;
        this.stavTahu = stavTahu;
    }

    public StavTahu getTah() {
        return this.stavTahu;
    }
}
