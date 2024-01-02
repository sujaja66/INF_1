package Board;

import java.util.*;

import Piece.*;

public class Game {

    private Map<Integer[], Piece> pieceLayout;
    private Color nextPlayer;

    public Game() {
        this.pieceLayout = new HashMap<Integer[], Piece>();
    }

    public Game setPiece(final Piece piece) {
        Integer[] positions = new Integer[2];
        positions[0] = piece.getPositionX();
        positions[1] = piece.getPositionY();
        this.pieceLayout.put(positions, piece);
        return this;
    }

    public Board setGame() {
        return new Board(this);
    }

    public Map<Integer[], Piece> getPiece() {
        return this.pieceLayout;
    }

}
