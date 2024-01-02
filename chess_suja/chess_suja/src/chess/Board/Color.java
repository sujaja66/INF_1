package chess.Board;

import chess.Player.BlackPlayer;
import chess.Player.Player;
import chess.Player.WhitePlayer;

public enum Color {
    BLACK {
        @Override
        public int getDirection() {
            return -1;
        }
        @Override
        public String toString() {
            return "black";
        }
        @Override
        public Player choosePlayer(WhitePlayer whitePlayer, BlackPlayer blackPlayer) {
            return blackPlayer;
        }
    },
    WHITE {
        @Override
        public int getDirection() {
            return 1;
        }
         @Override
        public String toString() {
            return "white";
        }
        @Override
        public Player choosePlayer(WhitePlayer whitePlayer, BlackPlayer blackPlayer) {
            return whitePlayer;
        }
    };

    private int direction;
    private String name;

    private Color(){
        this.direction = getDirection();
        this.name = toString();
    }

    public int getDirection(){
        return this.direction;
    }

    public String toString(){
        return this.name;
    }

    public abstract Player choosePlayer(final WhitePlayer whitePlayer, final BlackPlayer blackPlayer);
}
