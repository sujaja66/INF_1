package Gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import Chess.Board.Board;
import Chess.Board.Square;
import Chess.Move.MakeMove;
import Chess.Move.Move;
import Chess.Piece.Piece;

public class Window {
    private Square sourceSquare;
    private Square destinationSquare;
    private Piece movedPiece;
    private final JFrame game;
    private WindowBoard board;
    private Board chessBoard;
    private final Menu menu;
    private final Color colorLightSquare = new Color(230, 240, 240);
    private final Color colorDarkSquare = new Color(10, 100, 45);
    private final Color colorLightPickedSquare = new Color(255, 255, 0);
    private final Color colorDarkPickedSquare = new Color(0, 255, 0);
    private final Color colorLightPossiblePossition = new Color(230, 230, 0);
    private final Color colorDarkPossiblePossition = new Color(0, 230, 0);
    private static final Dimension sizeOfWindow = new Dimension(800, 600);
    private static final Dimension sizeOfBoard = new Dimension(600, 600);
    private static final Dimension sizeOfSquare = new Dimension(75, 75);
    private static final String piecePath = "Assets/";
    private int mouseReleasedID;

    public Window() {
        this.game = new JFrame("Chess");
        this.game.setSize(sizeOfWindow);
        this.game.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.game.setVisible(true);
        this.game.setLocationRelativeTo(null);
        this.game.setLayout(new BorderLayout());

        this.chessBoard = Board.startingPosition();

        this.board = new WindowBoard();
        this.menu = new Menu(this);
        this.game.add(this.board, BorderLayout.WEST);
        this.game.add(this.menu, BorderLayout.CENTER);
        this.game.revalidate();
        this.game.repaint();
    }

    public void newGame() {
        this.chessBoard = Board.startingPosition();
        this.board = new WindowBoard();
        this.game.add(this.board, BorderLayout.WEST);
        final List<WindowSquare> squares = this.board.getSquares();
        for (final WindowSquare square : squares) {
            square.startGame();
        }
        this.game.revalidate();
        this.game.repaint();
    }

    public void startGame() {
        final List<WindowSquare> squares = this.board.getSquares();
        for (final WindowSquare square : squares) {
            square.startGame();
        }
    }

    public class WindowBoard extends JPanel {
        private final List<WindowSquare> squares;

        WindowBoard() {
            super(new GridLayout(8, 8));
            this.squares = new ArrayList<WindowSquare>();
            for (int i = 0; i < 64; i++) {
                final WindowSquare square = new WindowSquare(this, i);
                this.squares.add(square);
                add(square);
            }
            setPreferredSize(sizeOfBoard);
        }

        public void draw(final Board board) {
            removeAll();
            if (board.getCurrentPlayer().isChesckMate()) {
                menu.endGame(board);
                for (final WindowSquare square : squares) {
                    square.setColor();
                    square.setPiece(board);
                    add(square);
                    square.removeMouseListener();
                }
            } else if (board.getCurrentPlayer().isStaleMate()) {
                menu.endGame(board);
                for (final WindowSquare square : squares) {
                    square.setColor();
                    square.setPiece(board);
                    add(square);
                    square.removeMouseListener();
                }
            }
            for (final WindowSquare square : squares) {
                square.setColor();
                square.setPiece(board);
                add(square);
            }
            validate();
            repaint();

        }

        public List<WindowSquare> getSquares() {
            return this.squares;
        }

    }

    public class WindowSquare extends JPanel {
        private final int ID;
        private final MouseListener mListener;

        WindowSquare(final WindowBoard board, final int id) {
            super(new GridBagLayout());
            this.ID = id;
            setPreferredSize(sizeOfSquare);
            setColor();
            if (this.ID % 8 == 0) {
                setNumberCoordinates();
            } else if (this.ID / 8 == 7) {
                setCharCoordinates();
            }
            setPiece(chessBoard);
            mListener = new MouseListener() {

                @Override
                public void mouseClicked(final MouseEvent e) {
                    if (e.getButton() == java.awt.event.MouseEvent.BUTTON1) {
                        if (sourceSquare == null) {
                            sourceSquare = chessBoard.getSquare(ID);
                            movedPiece = sourceSquare.getPiece();
                            if (movedPiece == null
                                    || movedPiece.getColor() != chessBoard.getCurrentPlayer().getColor()) {
                                sourceSquare = null;
                                movedPiece = null;
                            }
                        } else {
                            destinationSquare = chessBoard.getSquare(ID);
                            final Move newMove = MakeMove.createMove(chessBoard, sourceSquare.getPosition(),
                                    destinationSquare.getPosition());
                            final MakeMove makeMove = chessBoard.makeMove(newMove);
                            if (makeMove.getIfIsLegal()) {
                                chessBoard = makeMove.getBoard();
                            }
                            sourceSquare = null;
                            destinationSquare = null;
                            movedPiece = null;
                        }
                    }
                    SwingUtilities.invokeLater(new Runnable() {
                        @Override
                        public void run() {
                            board.draw(chessBoard);
                        }
                    });
                }

                @Override
                public void mouseEntered(final MouseEvent e) {
                    mouseReleasedID = ID;
                }

                @Override
                public void mouseExited(final MouseEvent e) {
                }

                @Override
                public void mousePressed(final MouseEvent e) {
                    if (e.getButton() == java.awt.event.MouseEvent.BUTTON1) {
                        if (sourceSquare == null) {
                            sourceSquare = chessBoard.getSquare(ID);
                            movedPiece = sourceSquare.getPiece();
                            if (movedPiece == null
                                    || movedPiece.getColor() != chessBoard.getCurrentPlayer().getColor()) {
                                sourceSquare = null;
                                movedPiece = null;
                            }
                        }
                    }
                    SwingUtilities.invokeLater(new Runnable() {
                        @Override
                        public void run() {
                            board.draw(chessBoard);
                        }
                    });
                }

                @Override
                public void mouseReleased(final MouseEvent e) {
                    if ((sourceSquare != null)) {
                        destinationSquare = chessBoard.getSquare(mouseReleasedID);
                        final Move newMove = MakeMove.createMove(chessBoard, sourceSquare.getPosition(),
                                destinationSquare.getPosition());
                        final MakeMove makeMove = chessBoard.makeMove(newMove);
                        if (makeMove.getIfIsLegal()) {
                            chessBoard = makeMove.getBoard();
                        }
                        sourceSquare = null;
                        destinationSquare = null;
                        movedPiece = null;
                    }
                    SwingUtilities.invokeLater(new Runnable() {
                        @Override
                        public void run() {
                            board.draw(chessBoard);
                        }
                    });
                }

            };

        }

        public void startGame() {
            this.addMouseListener(mListener);
        }

        public void removeMouseListener() {
            for (final MouseListener mouseListener : getMouseListeners()) {
                removeMouseListener(mouseListener);
            }
        }

        public void setColor() {

            final int row = this.ID / 8;
            if (this.ID % 2 == 0 && row % 2 == 0 || this.ID % 2 != 0 && row % 2 != 0) {
                setBackground(colorLightSquare);
            } else {
                setBackground(colorDarkSquare);
            }
            if (movedPiece != null) {
                if (this.ID == movedPiece.getPosition()) {
                    if (this.ID % 2 == 0 && row % 2 == 0 || this.ID % 2 != 0 && row % 2 != 0) {
                        setBackground(colorLightPickedSquare);
                    } else {
                        setBackground(colorDarkPickedSquare);
                    }
                }
                for (final Move move : chessBoard.getPieceMoves(movedPiece)) {
                    if (move.getFinalPosition() == this.ID) {
                        if (!move.execute().getCurrentPlayer().getOponent().isCheck()) {
                            if (this.ID % 2 == 0 && row % 2 == 0 || this.ID % 2 != 0 && row % 2 != 0) {
                                setBackground(colorLightPossiblePossition);
                            } else {
                                setBackground(colorDarkPossiblePossition);
                            }
                        }
                    }
                }
            }
        }

        public void setNumberCoordinates() {
            final JLabel numberLabel = new JLabel();
            numberLabel.setText(""  + (this.ID / 8 + 1));
            numberLabel.setFont(new Font("Calibri", Font.BOLD, 20));
            numberLabel.setBackground(Color.BLACK);
            numberLabel.setBounds(50, 50, 200, 100);
            add(numberLabel);
        }

        public void setCharCoordinates() {
            final char[] letters = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H'};
            final JLabel charLabel = new JLabel();
            charLabel.setText(""  + letters[this.ID % 8]);
            charLabel.setFont(new Font("Calibri", Font.BOLD, 20));
            charLabel.setBackground(Color.BLACK);
            charLabel.setBounds(50, 50, 200, 100);
            add(charLabel);
        }



        public void setPiece(final Board board) {
            this.removeAll();
            final JLayeredPane layeredPane = new JLayeredPane();
            layeredPane.setBounds(0, 0, 200, 100);

            if (board.getSquare(ID) != null) {
                if (!board.getSquare(this.ID).isFree()) {
                    try {
                        final BufferedImage pieceIcon = ImageIO.read(new File(piecePath +
                                board.getSquare(this.ID).getPiece().toString() + ".png"));
                        add(new JLabel(new ImageIcon(pieceIcon)));
                    } catch (final IOException e) {
                        System.out.println("Error: " + e);
                    }
                }
            }
        }
    }
}