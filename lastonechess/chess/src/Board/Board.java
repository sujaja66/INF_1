package Board;

import java.util.List;

public class Board {

    private final List<Square> board;
    
    public Board(Game game) {
        this.board = newBoard(game);
    }
    
    public List<Square> newBoard(final Game game) {
        final Square[] square = new Square[64];
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
            square[i] = Square.newSquare(i, j, game.getPiece().get(i));
        }}
        return List.of(square);
    }

    public Square getSquare(final int x, final int y) {
        return null;
    }
}
