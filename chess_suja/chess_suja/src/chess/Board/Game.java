package chess.Board;

import java.util.HashMap;
import java.util.Map;

import chess.Piece.Piece;

public class Game {

    private Map<Integer, Piece> pieceLayout;
    private Color nextPlayerColor;

    public Game(){
        this.pieceLayout = new HashMap<>();
    }

    public Game setPiece(final Piece piece) {
        this.pieceLayout.put(piece.getPosition(), piece);
        return this;
    }

    public Board game() {
        return new Board(this);
    }

    public Game setNextPlayer(Color nextPlayer) {
        this.nextPlayerColor = nextPlayer;
        return this;
    }
    
    public Color getNextPlayerColor() {
        return nextPlayerColor;
    }
    
}
