package Chess.Board;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import Chess.Piece.*;
import Chess.Player.*;
import Chess.Move.*;

public class Board {

    private final List<Square> board;
    private final Collection<Piece> whitePieces;
    private final Collection<Piece> blackPieces;
    private final WhitePlayer whitePlayer;
    private final BlackPlayer blackPlayer;
    private final Collection<Move> whiteMoves;
    private final Collection<Move> blackMoves;
    private final Player currentPlayer;

    public Board(Game game) {
        this.board = newBoard(game);
        this.whitePieces = getActivePieces(this.board, Color.WHITE);
        this.blackPieces = getActivePieces(this.board, Color.BLACK);
        this.whiteMoves = getMoves(this.whitePieces);
        this.blackMoves = getMoves(this.blackPieces);
        this.whitePlayer = new WhitePlayer(this, whiteMoves, blackMoves);
        this.blackPlayer = new BlackPlayer(this, blackMoves, whiteMoves);
        this.currentPlayer = game.getCurrentPlayer().choosePlayer(this.whitePlayer, this.blackPlayer);
    }

    
    public void piecesToString(Collection<Piece> pieces) {
        for (Piece piece : pieces) {
            System.out.println(piece.toString());
        }
    }

    public MakeMove makeMove(final Move move) {
        if (!this.currentPlayer.getMoves().contains(move)) {
            return new MakeMove(this, move, false);
        }
        final Board newBoard = move.execute();
        if(newBoard.currentPlayer.getOponent().isCheck()){
            return new MakeMove(newBoard, null, false);
        }
        return new MakeMove(newBoard, move, true);
    }

    public List<Square> newBoard(final Game game) {
        final Square[] square = new Square[64];
        for (int i = 0; i < 64; i++) {
            square[i] = new Square(i, game.getPiece().get(i));
        }
        return List.of(square);
    }

    public static Board startingPosition() {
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
            newGame.setPiece(new Pawn(Color.BLACK, (8 + i)));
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
            newGame.setPiece(new Pawn(Color.WHITE, (48 + i)));
        }
        newGame.setCurrentPlayer(Color.WHITE);
        return newGame.setGame();
    }

    private static Collection<Piece> getActivePieces(final List<Square> board, final Color color) {
        final List<Piece> activePieces = new ArrayList<>();

        for (final Square square : board) {
            if (!square.isFree()) {
                final Piece piece = square.getPiece();
                if (piece.getColor() == color) {
                    activePieces.add(piece);
                }
            }
        }
        return activePieces;
    }

    public Collection<Piece> getActivePieces() {
        final List<Piece> activePieces = new ArrayList<>();
        
        activePieces.addAll(this.whitePieces);
        activePieces.addAll(this.blackPieces);
        return activePieces;
    }

    public Collection<Move> getMoves(final Collection<Piece> pieces) {
        final List<Move> moves = new ArrayList<>();
        for (final Piece p : pieces) {
            moves.addAll(p.getMoves(this));
        }
        return moves;
    }

    public Collection<Move> getPieceMoves(final Piece piece) {
        
        return piece.getMoves(this);
    }

    public Collection<Move> getAllMoves() {
        final List<Move> moves = new ArrayList<>();
        moves.addAll(this.whitePlayer.getMoves());
        moves.addAll(this.blackPlayer.getMoves());
        return moves;
    }

    public Square getSquare(final int position) {
        for (final Square square : board) {
            if (square.getPosition() == position) {
                return square;
            }
        }
        return null;
    }

    public Collection<Piece> getWhitePieces() {
        return this.whitePieces;
    }

    public Collection<Piece> getBlackPieces() {
        return this.blackPieces;
    }

    public Player getPlayer(final Color color) {
        if (color == Color.WHITE)
        return this.blackPlayer;
        return this.whitePlayer;
    }

    public Player getCurrentPlayer() {
        return this.currentPlayer;
    }
    
    @Override
    public String toString() {
        for (int i = 0; i < 64; i++) {
            if (!board.get(i).isFree()) {
                System.out.print(board.get(i).getPiece().toStringMini());
            } else {
                System.out.print("[]");
            }
            if ((i + 1) % 8 == 0) {
                System.out.print("\n");
                ;
            }
        }
    
        return "";
    }
}
