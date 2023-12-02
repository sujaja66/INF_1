package com.chess.engine.pieces;

import com.chess.engine.Farba;
import com.chess.engine.board.Doska;
import com.chess.engine.board.Policko;
import com.chess.engine.board.Tah;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Pesiak extends Figurka {
    public Pesiak(final Farba farba, final int poloha) {
        super(TypFigurky.PESIAK, poloha, farba);
    }

    @Override
    public Collection<Tah> mozneTahy(final Doska doska) {
        final List<Tah> moznyTah = new ArrayList<>();
        int predoslyTah = 0;
        int konecnePolicko;
        int dx[];
        int dy[];
        final int pohybFarba = this.getFarba().smer();
        Policko utocneVyslednePolicko1;
        Policko utocneVyslednePolicko2;
        int x = this.poloha / 8;
        int y = this.poloha % 8;
        if (x == 1 || x == 6) {
            dx = new int[] { 2 };
            dy = new int[] { 0 };
            for (int i = 0; i < 1; i++) {
                for (int j = 1; j < 1; j++) {
                    int nextX = x + j * dx[i] * pohybFarba;
                    int nextY = y + j * dy[i];
                    if (nextX >= 0 && nextX < 8 && nextY >= 0 && nextY < 8) {
                        int v = nextX * 8 + nextY;
                        if (v >= 0 && v < 64) {
                            konecnePolicko = nextX * 8 + nextY;
                            Policko vyslednePolicko = doska.getPolicko(konecnePolicko);
                            Figurka figurka = vyslednePolicko.getFigurka();
                            if (vyslednePolicko.volne()) {
                                moznyTah.add(new Tah.NormalnyTah(doska, this, konecnePolicko));
                            }
                            utocneVyslednePolicko1 = doska.getPolicko(konecnePolicko + 1);
                            utocneVyslednePolicko2 = doska.getPolicko(konecnePolicko - 1);
                            if (!utocneVyslednePolicko1.volne() || !utocneVyslednePolicko2.volne()) {
                                if (this.farba != figurka.getFarba()) {
                                    moznyTah.add(new Tah.UtocnyTah(doska, this, konecnePolicko, figurka));
                                }
                            }
                        }
                    }
                }
            }
        }
        dx = new int[] { 1 };
        dy = new int[] { 0 };
        for (int i = 0; i < 1; i++) {
            for (int j = 1; j < 1; j++) {
                int nextX = x + j * dx[i] * pohybFarba;
                int nextY = y + j * dy[i];
                if (nextX >= 0 && nextX < 8 && nextY >= 0 && nextY < 8) {
                    int v = nextX * 8 + nextY;
                    if (v >= 0 && v < 64) {
                        konecnePolicko = nextX * 8 + nextY;
                        Policko vyslednePolicko = doska.getPolicko(konecnePolicko);
                        Figurka figurka = vyslednePolicko.getFigurka();
                        if (vyslednePolicko.volne()) {
                            moznyTah.add(new Tah.NormalnyTah(doska, this, konecnePolicko));
                        }
                        utocneVyslednePolicko1 = doska.getPolicko(konecnePolicko + 1);
                        utocneVyslednePolicko2 = doska.getPolicko(konecnePolicko - 1);
                        if (!utocneVyslednePolicko1.volne() || !utocneVyslednePolicko2.volne()) {
                            if (this.farba != figurka.getFarba()) {
                                moznyTah.add(new Tah.UtocnyTah(doska, this, konecnePolicko, figurka));
                            }
                        }
                    }
                }
            }
        }
        // if (x == 3 || x == 4) {
        //     if (predoslyTah == 0) {
        //         dx = new int[] { 1, 1 };
        //         dy = new int[] { 1, -1 };
        //         for (int i = 0; i < 2; i++) {
        //             for (int j = 1; j < 2; j++) {
        //                 int nextX = x + j * dx[i] * pohybFarba;
        //                 int nextY = y + j * dy[i];
        //                 if (nextX >= 0 && nextX < 8 && nextY >= 0 && nextY < 8) {
        //                     int v = nextX * 8 + nextY;
        //                     if (v >= 0 && v < 64) {
        //                         konecnePolicko = nextX * 8 + nextY;
        //                          Policko vyslednePolicko = doska.getPolicko(konecnePolicko);
        //                         Figurka figurka = vyslednePolicko.getFigurka();
        //                         if (vyslednePolicko.volne()) {
        //                             moznyTah.add(new Tah.EnPassant(doska, this, konecnePolicko, figurka));
        //                         }
        //                     }
        //                 }
        //             }
        //         }
        //     }
        // }
        return moznyTah;
    }

    @Override
    public Pesiak posunutaFigurka(Tah tah) {
        return new Pesiak(tah.getPosunutaFigurka().getFarba(), tah.getPosunutaFigurka().polohaFigurky());

    }

    @Override
    public String toString() {
        return typFigurky.PESIAK.toString();
    }
}
