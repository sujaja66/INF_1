package Chess.Player;

import java.util.ArrayList;
import java.util.Collection;

import Chess.Board.Board;
import Chess.Board.Color;
import Chess.Board.Square;
import Chess.Move.Castle;
import Chess.Move.Move;
import Chess.Piece.Piece;

public class BlackPlayer extends Player {

    public BlackPlayer(final Board board, final Collection<Move> playerMoves, final Collection<Move> oponentMoves) {
        super(board, playerMoves, oponentMoves);
    }

    @Override
    public Collection<Piece> getActivePieces() {

        return this.board.getBlackPieces();
    }

    @Override
    public Color getColor() {
        return Color.BLACK;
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
            // black king side castle
            if (this.board.getSquare(5).isFree() && this.board.getSquare(6).isFree()) {
                final Square rookSquare = this.board.getSquare(7);
                if (!rookSquare.isFree() && !rookSquare.getPiece().moved()) {
                    if (this.calculateAttacksOnTile(6, oponentLegalMoves).isEmpty()
                            && this.calculateAttacksOnTile(5, oponentLegalMoves).isEmpty()) {
                        kingCastles.add(new Castle(this.board, this.king, 6, rookSquare.getPiece(), 7, 5));
                    }
                }
            }
            // black queen side castle
            if (this.board.getSquare(3).isFree() && this.board.getSquare(2).isFree()
                    && this.board.getSquare(1).isFree()) {
                final Square rookSquare = this.board.getSquare(0);
                if (!rookSquare.isFree() && !rookSquare.getPiece().moved()) {
                    if (this.calculateAttacksOnTile(3, oponentLegalMoves).isEmpty()
                            && this.calculateAttacksOnTile(2, oponentLegalMoves).isEmpty()) {
                        kingCastles.add(new Castle(this.board, this.king, 2, rookSquare.getPiece(), 0, 3));
                    }
                }
            }
        }

        return kingCastles;
    }

}
