package com.chess.engine.board;

public class BoardUtils {

    private BoardUtils(){
        throw new RuntimeException("You cannot instantiate me");
    }
    public static boolean spravnaPoloha(int poloha) {
        return poloha >= 0 && poloha < 64;
    }
}
