package com.chess.engine.pieces;

import com.chess.engine.Farba;
import com.chess.engine.board.Doska;
import com.chess.engine.board.Policko;
import com.chess.engine.board.Tah;
import com.chess.engine.board.Tah.NormalnyTah;
import com.chess.engine.board.Tah.UtocnyTah;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import static com.chess.engine.board.Tah.*;

public class Kon extends Figurka {
    public Kon(final Farba farba,final int poloha) {
        super(TypFigurky.KON, poloha, farba);
    }

    private static boolean moznaPozicia(int x, int y) {
        return x >= 0 && x < 8 && y >= 0 && y < 8;
    }

    @Override
    public Collection<Tah> mozneTahy(final Doska doska) {
        final List<Tah> moznyTah = new ArrayList<>();
        int konecnePolicko;
        final int x = this.poloha / 8;
        final int y = this.poloha % 8;
        final int[] dx = { 2, 1, -1, -2, -2, -1, 1, 2 };
        final int[] dy = { 1, 2, 2, 1, -1, -2, -2, -1 };
        for (int i = 0; i < 8; i++) {
            int nextX = x + dx[i];
            int nextY = y + dy[i];
            if (moznaPozicia(nextX, nextY)) {
                konecnePolicko = nextX * 8 + nextY;
                Policko vyslednePolicko = doska.getPolicko(konecnePolicko);
                Figurka figurka = vyslednePolicko.getFigurka();
                if (vyslednePolicko.volne()) {
                    moznyTah.add(new NormalnyTah(doska, this, konecnePolicko));
                }
                else if (this.farba != figurka.getFarba()) {
                    moznyTah.add(new UtocnyTah(doska, this, konecnePolicko, figurka));
                }
            }
        }


        return moznyTah;
    }

    @Override
    public Kon posunutaFigurka(Tah tah) {
        return new Kon(tah.getPosunutaFigurka().getFarba(), tah.getPosunutaFigurka().polohaFigurky());

    }

    @Override
    public String toString() {
        return typFigurky.KON.toString();
    }

}
