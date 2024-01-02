package Chess.Player;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import Chess.Board.*;
import Chess.Move.Castle;
import Chess.Move.Move;
import Chess.Piece.Piece;

public class WhitePlayer extends Player {

    public WhitePlayer(final Board board, final Collection<Move> playerMoves, final Collection<Move> oponentMoves) {
        super(board, playerMoves, oponentMoves);
    }

    @Override
    public Collection<Piece> getActivePieces() {

        return this.board.getWhitePieces();
    }

    @Override
    public Color getColor() {
        return Color.WHITE;
    }

    @Override
    public Player getOponent() {
        return this.board.getPlayer(getColor());
    }

    // TODO: mozno by som toto spravil v King a pridal ako do kolekcie movov
    // !!!!!!!!!!

    @Override
    protected Collection<Move> calculateKingCastles(Collection<Move> myLegalMoves, Collection<Move> oponentLegalMoves) {
        final Collection<Move> kingCastles = new ArrayList<>();

        if (this.king.moved() && !this.isCheck()) {
            // white king side castle
            if (this.board.getSquare(61).isFree() && this.board.getSquare(62).isFree()) {
                final Square rookSquare = this.board.getSquare(63);
                if (!rookSquare.isFree() && !rookSquare.getPiece().moved()) {
                    if (this.calculateAttacksOnTile(61, oponentLegalMoves).isEmpty()
                            && this.calculateAttacksOnTile(62, oponentLegalMoves).isEmpty()) {
                        kingCastles.add(new Castle(this.board, this.king, 62, rookSquare.getPiece(), 63, 61));
                    }
                }
            }
            // white queen side castle
            if (this.board.getSquare(59).isFree() && this.board.getSquare(58).isFree()
                    && this.board.getSquare(57).isFree()) {
                final Square rookSquare = this.board.getSquare(56);
                if (!rookSquare.isFree() && !rookSquare.getPiece().moved()) {
                    if (this.calculateAttacksOnTile(59, oponentLegalMoves).isEmpty()
                            && this.calculateAttacksOnTile(58, oponentLegalMoves).isEmpty()) {
                        kingCastles.add(new Castle(this.board, this.king, 58, rookSquare.getPiece(), 56, 59));
                    }
                }

            }
        }

        return kingCastles;
    }

}
