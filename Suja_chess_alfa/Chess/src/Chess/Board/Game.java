package Chess.Board;

import java.util.*;

import Chess.Piece.*;

public class Game {

    private Map<Integer, Piece> pieceLayout;
    private Color currentPlayer;

    public Game() {
        this.pieceLayout = new HashMap<>();
    }

    public Game setPiece(final Piece piece) {
        this.pieceLayout.put(piece.getPosition(), piece);
        return this;
    }

    public Board setGame() {
        return new Board(this);
    }

    public Game removePiece(final Piece piece) {
        this.pieceLayout.remove(piece.getPosition());
        return this;
    }

    public Map<Integer, Piece> getPiece() {
        return this.pieceLayout;
    }

    public Game setCurrentPlayer(final Color color){
        this.currentPlayer = color;
        return this;
    }

    public Color getCurrentPlayer(){
        return this.currentPlayer;
    }

}
