package com.chess.engine.pieces;

import com.chess.engine.Farba;
import com.chess.engine.board.Doska;
import com.chess.engine.board.Policko;
import com.chess.engine.board.Tah;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Strelec extends Figurka {
    Strelec(int poloha, Farba farba) {
        super(poloha, farba);
    }

    private static boolean moznaPozicia(int x, int y) {
        return x >= 0 && x < 8 && y >= 0 && y < 8;
    }

    @Override
    public Collection<Tah> mozneTahy(final Doska doska) {
        final List<Tah> moznyTah = new ArrayList<>();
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
                        if (moznaPozicia(nextX, nextY)) {
                            int konecnePolicko = nextX * 8 + nextY;
                            Policko vyslednePolicko = doska.getPolicko(konecnePolicko);
                            Figurka figurka = vyslednePolicko.getFigurka();
                            if (vyslednePolicko.volne()) {
                                moznyTah.add(new Tah.NormalnyTah(doska, this, konecnePolicko));
                            } else if (this.farba != figurka.getFarba()) {
                                moznyTah.add(new Tah.UtocnyTah(doska, this, konecnePolicko, figurka));
                            }
                        }
                    }
                }
            }
        }
        return moznyTah;
    }
}
