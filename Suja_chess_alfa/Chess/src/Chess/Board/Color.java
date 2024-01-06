package Chess.Board;

import Chess.Player.*;

public enum Color {
    BLACK {
        @Override
        public int getDirection() {
            return 1;
        }

        @Override
        public String toString() {
            return "black";
        }

        @Override
        public String toStringMini(){
            return "B";
        }

        @Override
        public Player choosePlayer(final WhitePlayer whitePlayer, final  BlackPlayer blackPlayer) {
            return blackPlayer;
        }

        @Override
        public Player getOponent(WhitePlayer whitePlayer, BlackPlayer blackPlayer) {
            return whitePlayer;
        }

        @Override
        public String toStringEndGame(){
            return "Cierny";
        }
    },
    WHITE {
        @Override
        public int getDirection() {
            return -1;
        }

        @Override
        public String toString() {
            return "white";
        }

        @Override
        public String toStringMini(){
            return "W";
        }

        @Override
        public Player choosePlayer(final WhitePlayer whitePlayer, final  BlackPlayer blackPlayer) {
            return whitePlayer;
        }

        @Override
        public Player getOponent(WhitePlayer whitePlayer, BlackPlayer blackPlayer) {
            return blackPlayer;
        }

        @Override
        public String toStringEndGame(){
            return "Biely";
        }
    };

    private int direction;
    private String name;
    private String nameMini;
    private String nameEnd;

    private Color() {
        this.direction = getDirection();
        this.name = toString();
        this.nameMini = toStringMini();
    }

    public int getDirection() {
        return this.direction;
    }

    public String toString() {
        return this.name;
    }

    public String toStringMini(){
        return this.nameMini;
    }

    public String toStringEndGame(){
        return this.nameEnd;
    }

    public abstract Player choosePlayer(final WhitePlayer whitePlayer, final BlackPlayer blackPlayer);
    public abstract Player getOponent(final WhitePlayer whitePlayer, final BlackPlayer blackPlayer);
}
