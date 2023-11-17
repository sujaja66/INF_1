package com.chess.engine;

import com.chess.engine.board.Doska;

public class Jchess {
    public static void main(String[] args){
         Doska doska = Doska.setFigurky();
         System.out.print(doska);
    }
}
