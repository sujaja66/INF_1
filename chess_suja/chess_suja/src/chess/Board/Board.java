package chess.Board;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import chess.Move.Move;
import chess.Piece.Bishop;
import chess.Piece.King;
import chess.Piece.Knight;
import chess.Piece.Pawn;
import chess.Piece.Piece;
import chess.Piece.Queen;
import chess.Piece.Rook;
import chess.Player.BlackPlayer;
import chess.Player.Player;
import chess.Player.WhitePlayer;

public class Board {

    private final WhitePlayer whitePlayer;
    private final BlackPlayer blackPlayer;
    private final Player currentPlayer;
    private final List<Square> board;
    private final Collection<Piece> whitePieces;
    private final Collection<Piece> blackPieces;
    private static final Board STANDARD_BOARD = setPieces();

    public static Board createStandardBoard() {
        return STANDARD_BOARD;
    }

    public Board(final Game game) {

        this.board = newBoard(game);
        this.whitePieces = getPieces(this.board, Color.WHITE);
        this.blackPieces = getPieces(this.board, Color.BLACK);

        this.whitePlayer = new WhitePlayer(this, getPossibleMoves(whitePieces), getPossibleMoves(blackPieces));
        this.blackPlayer = new BlackPlayer(this, getPossibleMoves(whitePieces), getPossibleMoves(blackPieces));
        this.currentPlayer = game.getNextPlayerColor().choosePlayer(this.whitePlayer, this.blackPlayer);

    }

    private List<Square> newBoard(final Game game) {
        final Square[] square = new Square[64];
        for (int i = 0; i < 64; i++) {
            square[i] = Square.newSquare(i, null);
        }
        return List.of(square);
    }

    public Square getSquare(final int position) {
        return board.get(position);
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public Player getWhitePlayer() {
        return this.whitePlayer;
    }

    public Player getBlackPlayer() {
        return this.blackPlayer;
    }

    public static Board setPieces() {
        final Game newGame = new Game();
        newGame.setPiece(new Rook(Color.BLACK, 0));
        newGame.setPiece(new Knight(Color.BLACK, 1));
        newGame.setPiece(new Bishop(Color.BLACK, 2));
        newGame.setPiece(new Queen(Color.BLACK, 3));
        newGame.setPiece(new King(Color.BLACK, 4));
        newGame.setPiece(new Bishop(Color.BLACK, 5));
        newGame.setPiece(new Knight(Color.BLACK, 6));
        newGame.setPiece(new Rook(Color.BLACK, 7));
        for (int i = 0; i < 8; i++) {
            newGame.setPiece(new Pawn(Color.BLACK, 8 + i));
        }

        newGame.setPiece(new Rook(Color.WHITE, 56));
        newGame.setPiece(new Knight(Color.WHITE, 57));
        newGame.setPiece(new Bishop(Color.WHITE, 58));
        newGame.setPiece(new Queen(Color.WHITE, 59));
        newGame.setPiece(new King(Color.WHITE, 60));
        newGame.setPiece(new Bishop(Color.WHITE, 61));
        newGame.setPiece(new Knight(Color.WHITE, 62));
        newGame.setPiece(new Rook(Color.WHITE, 63));
        for (int i = 0; i < 8; i++) {
            newGame.setPiece(new Pawn(Color.WHITE, 48 + i));
        }
        newGame.setNextPlayer(Color.WHITE);
        return newGame.game();
    }

    private Collection<Move> getPossibleMoves(final Collection<Piece> pieces) {
        final List<Move> moves = new ArrayList<>();

        for (final Piece piece : pieces) {
            moves.addAll(piece.moves(this));
        }
        return moves;
    }

    private static Collection<Piece> getPieces(final List<Square> board, final Color color) {
        final List<Piece> activePieces = new ArrayList<>();

        for (final Square square : board) {
            if (!square.isFree()) {
                final Piece figurka = square.getPiece();
                if (figurka.getColor() == color) {
                    activePieces.add(figurka);
                }
            }
        }
        return activePieces;
    }

    public Collection<Move> getAllPossibleMoves() {
        List<Move> allPossibleMoves = new ArrayList<Move>();
        allPossibleMoves.addAll(this.blackPlayer.getPlayerMoves());
        allPossibleMoves.addAll(this.whitePlayer.getPlayerMoves());

        return allPossibleMoves;
    }

    public Collection<Piece> getWhitePieces(){
        return this.whitePieces;
    }

    public Collection<Piece> getBlackPieces(){
        return this.blackPieces;
    }
}
