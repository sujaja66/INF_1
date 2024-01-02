  package chess.Player;

import java.util.Collection;
import java.util.List;

import chess.Board.Board;
import chess.Board.Color;
import chess.Move.Move;
import chess.Piece.Piece;

public class WhitePlayer extends Player {

    public WhitePlayer(final Board board, final Collection<Move> whitePlayerMoves, final Collection<Move> blackPlayerMoves) {
        super(board, whitePlayerMoves, blackPlayerMoves);
    }

    public Collection<Move> getPlayerMoves() {
        return List.copyOf(possibleMoves);
    }

    @Override
    public Collection<Piece> getAllPieces() {
        return this.board.getWhitePieces();
    }

    @Override
    public Player getOponent() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getOponent'");
    }

    @Override
    public Color getColor() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getColor'");
    }

}
