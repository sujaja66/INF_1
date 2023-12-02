package com.chess.engine.pieces;

import com.chess.engine.Farba;
import com.chess.engine.board.Doska;
import com.chess.engine.board.Policko;
import com.chess.engine.board.Tah;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Strelec extends Figurka {
    public Strelec(final Farba farba, final int poloha) {
        super(TypFigurky.STRELEC, poloha, farba);
    }

    @Override
    public Collection<Tah> mozneTahy(final Doska doska) {
        final List<Tah> moznyTah = new ArrayList<>();
        int konecnePolicko;
        int x = this.poloha / 8;
        int y = this.poloha % 8;
        int[] dx = { 1, 1, -1, -1 };
        int[] dy = { 1, -1, -1, 1 };
        for (int i = 0; i < 4; i++) {
            for (int j = 1; j < 8; j++) {
                int nextX = x + j * dx[i];
                int nextY = y + j * dy[i];
                if (nextX >= 0 && nextX < 8 && nextY >= 0 && nextY < 8) {
                    int v = nextX * 8 + nextY;
                    if (v >= 0 && v < 64) {
                        konecnePolicko = nextX * 8 + nextY;
                        Policko vyslednePolicko = doska.getPolicko(konecnePolicko);
                        Figurka figurka = vyslednePolicko.getFigurka();
                        if (vyslednePolicko.volne()) {
                            moznyTah.add(new Tah.NormalnyTah(doska, this, konecnePolicko));
                        } else if (this.farba != figurka.getFarba()) {
                            moznyTah.add(new Tah.UtocnyTah(doska, this, konecnePolicko, figurka));
                            j = 8;
                        }
                        else {
                            j = 8;
                        }
                    }
                }
            }
        }
        return moznyTah;
    }

    @Override
    public Strelec posunutaFigurka(final Tah tah) {
        return new Strelec(tah.getPosunutaFigurka().getFarba(), tah.getPosunutaFigurka().polohaFigurky());
    }

    @Override
    public String toString() {
        return typFigurky.STRELEC.toString();
    }
}
