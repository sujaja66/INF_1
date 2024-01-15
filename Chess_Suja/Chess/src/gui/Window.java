package gui;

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

import chess.board.Board;
import chess.board.Square;
import chess.move.MakeMove;
import chess.move.Move;
import chess.piece.Piece;

//v tejto triede som sa inspriroval pomocou tohto projektu https://github.com/amir650/BlackWidow-Chess
// od tohoto projektu som prevzal len hrubu strukturu projektu a postup pri vytvarani sachovnice, zvysok je moj vlastny kod

/**
 * reperzentuje hlavne okno hry
 */
public class Window {
    private Board chessBoard;
    private Square sourceSquare;
    private Square destinationSquare;
    private Piece movedPiece;
    private WindowBoard board;
    private final JFrame game;
    private final Menu menu;
    private static final Color colorLightSquare = new Color(230, 240, 240);
    private static final Color colorDarkSquare = new Color(10, 100, 45);
    private static final Color colorLightPickedSquare = new Color(255, 255, 0);
    private static final Color colorDarkPickedSquare = new Color(0, 255, 0);
    private static final Color colorLightPossiblePossition = new Color(230, 230, 0);
    private static final Color colorDarkPossiblePossition = new Color(0, 230, 0);
    private static final Dimension sizeOfWindow = new Dimension(800, 600);
    private static final Dimension sizeOfBoard = new Dimension(600, 600);
    private static final Dimension sizeOfSquare = new Dimension(75, 75);
    private static final String piecePath = "Chess/src/Assets/";
    private int mouseReleasedid;

    /**
     * Vyvorenie celeho okna jeho komponentov a dosky
     */
    public Window() {
        this.game = new JFrame("Chess");
        this.game.setSize(sizeOfWindow);
        this.game.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.game.setVisible(true);
        this.game.setResizable(false);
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

    /**
     * vytvorenie novej hry po ukonceni starej
     */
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

    /**
     * prvotne vytvorenie hry
     */
    public void startGame() {
        final List<WindowSquare> squares = this.board.getSquares();
        for (final WindowSquare square : squares) {
            square.startGame();
        }
    }

    /**
     * reprezentuje sachovnicu
     */
    private class WindowBoard extends JPanel {
        private final List<WindowSquare> squares;

        /**
         * Vytvorenie sachovnice
         */
        WindowBoard() {
            super(new GridLayout(8, 8));
            this.squares = new ArrayList<WindowSquare>();
            for (int i = 0; i < 64; i++) {
                final WindowSquare square = new WindowSquare(i);
                this.squares.add(square);
                add(square);
            }
            setPreferredSize(sizeOfBoard);
        }

        /**
         * metoda vykreslujuca sachovnicu po kazdom tahu
         * zaroven kontroluje ci je koniec hry
         * 
         * @param board The current state of the chess board.
         */
        private void draw(final Board board) {
            removeAll();
            if (board.getCurrentPlayer().isChesckMate()) {
                Window.this.menu.endGame(board);
                for (final WindowSquare square : this.squares) {
                    square.setColor();
                    square.setPiece(board);
                    add(square);
                    square.removeMouseListener();
                }
            } else if (board.getCurrentPlayer().isStaleMate()) {
                Window.this.menu.endGame(board);
                for (final WindowSquare square : this.squares) {
                    square.setColor();
                    square.setPiece(board);
                    add(square);
                    square.removeMouseListener();
                }
            }
            for (final WindowSquare square : this.squares) {
                square.setColor();
                square.setPiece(board);
                this.add(square);
            }
            this.validate();
            this.repaint();
        }

        /**
         * @return list vsetkych policok "squares"
         */
        private List<WindowSquare> getSquares() {
            return this.squares;
        }
    }

    /**
     * reprezentuje jedno policko na sachovnici
     */
    private class WindowSquare extends JPanel {
        private final int id;
        private final MouseListener mListener;

        /**
         * vytvorenie policka, priradenie farby a cisla a nastavenie figurky
         * a zaroven pridanie mouse listenera
         * 
         * @param id    id kazdeho policka
         */
        WindowSquare( final int id) {
            super(new GridBagLayout());
            this.id = id;
            this.setPreferredSize(sizeOfSquare);
            this.setColor();
            //TODO: pridat sachove suradnice
            // if (this.id % 8 == 0) {
            //     setNumberCoordinates();
            // } else if (this.id / 8 == 7) {
            //     setCharCoordinates();
            // }
            this.setPiece(Window.this.chessBoard);
            this.mListener = new MouseListener() {

                @Override
                public void mouseClicked(final MouseEvent e) {
                    if (e.getButton() == java.awt.event.MouseEvent.BUTTON1) {
                        if (Window.this.sourceSquare == null) {
                            Window.this.sourceSquare = Window.this.chessBoard.getSquare(WindowSquare.this.id);
                            Window.this.movedPiece = Window.this.sourceSquare.getPiece();
                            if (Window.this.movedPiece == null
                                    || Window.this.movedPiece.getColor() != Window.this.chessBoard.getCurrentPlayer().getColor()) {
                                Window.this.sourceSquare = null;
                                Window.this.movedPiece = null;
                            }
                        } else {
                            Window.this.destinationSquare = Window.this.chessBoard.getSquare(WindowSquare.this.id);
                            final Move newMove = MakeMove.createMove(Window.this.chessBoard, Window.this.sourceSquare.getPosition(),
                                    Window.this.destinationSquare.getPosition());
                            final MakeMove makeMove = Window.this.chessBoard.makeMove(newMove);
                            if (makeMove.getIfIsLegal()) {
                                Window.this.chessBoard = makeMove.getBoard();
                            }
                            Window.this.sourceSquare = null;
                            Window.this.destinationSquare = null;
                            Window.this.movedPiece = null;
                        }
                    }
                    SwingUtilities.invokeLater(new Runnable() {
                        @Override
                        public void run() {
                            Window.this.board.draw(Window.this.chessBoard);
                        }
                    });
                }

                @Override
                public void mouseEntered(final MouseEvent e) {
                    Window.this.mouseReleasedid = id;
                }

                @Override
                public void mouseExited(final MouseEvent e) {
                }

                @Override
                public void mousePressed(final MouseEvent e) {
                    if (e.getButton() == java.awt.event.MouseEvent.BUTTON1) {
                        if (Window.this.sourceSquare == null) {
                            Window.this.sourceSquare = Window.this.chessBoard.getSquare(WindowSquare.this.id);
                            Window.this.movedPiece = Window.this.sourceSquare.getPiece();
                            if (Window.this.movedPiece == null
                                    || Window.this.movedPiece.getColor() != Window.this.chessBoard.getCurrentPlayer().getColor()) {
                                Window.this.sourceSquare = null;
                                Window.this.movedPiece = null;
                            }
                        }
                    }
                    SwingUtilities.invokeLater(new Runnable() {
                        @Override
                        public void run() {
                            Window.this.board.draw(Window.this.chessBoard);
                        }
                    });
                }

                @Override
                public void mouseReleased(final MouseEvent e) {
                    if ((Window.this.sourceSquare != null)) {
                        Window.this.destinationSquare = Window.this.chessBoard.getSquare(Window.this.mouseReleasedid);
                        final Move newMove = MakeMove.createMove(Window.this.chessBoard, Window.this.sourceSquare.getPosition(),
                                Window.this.destinationSquare.getPosition());
                        final MakeMove makeMove = Window.this.chessBoard.makeMove(newMove);
                        if (makeMove.getIfIsLegal()) {
                            Window.this.chessBoard = makeMove.getBoard();
                        }
                        Window.this.sourceSquare = null;
                        Window.this.destinationSquare = null;
                        Window.this.movedPiece = null;
                    }
                    SwingUtilities.invokeLater(new Runnable() {
                        @Override
                        public void run() {
                            Window.this.board.draw(Window.this.chessBoard);
                        }
                    });
                }

            };

        }

        /**
         * po zacati hry sa pre kazde policko prida mouse listener
         */
        private void startGame() {
            this.addMouseListener(this.mListener);
        }

        /**
         * po ukonceni hry sa pre kazde policko odstrani mouse listener
         */
        private void removeMouseListener() {
            for (final MouseListener mouseListener : this.getMouseListeners()) {
                this.removeMouseListener(mouseListener);
            }
        }

        /**
         * pridanie farby pre kazde policko podla jeho id
         * a zaroven pridanie farby pre policka na ktore sa da figurka premiestnit
         * a zaroven pridanie farby pre policko na ktore sme prave klikli
         */
        private void setColor() {
            final int row = this.id / 8;
            if (this.id % 2 == 0 && row % 2 == 0 || this.id % 2 != 0 && row % 2 != 0) {
                this.setBackground(colorLightSquare);
            } else {
                this.setBackground(colorDarkSquare);
            }
            if (Window.this.movedPiece != null) {
                if (this.id == Window.this.movedPiece.getPosition()) {
                    if (this.id % 2 == 0 && row % 2 == 0 || this.id % 2 != 0 && row % 2 != 0) {
                        this.setBackground(colorLightPickedSquare);
                    } else {
                        this.setBackground(colorDarkPickedSquare);
                    }
                }
                for (final Move move : Window.this.chessBoard.getPieceMoves(Window.this.movedPiece)) {
                    if (move.getFinalPosition() == this.id) {
                        if (!move.execute().getCurrentPlayer().getOponent().isCheck()) {
                            if (this.id % 2 == 0 && row % 2 == 0 || this.id % 2 != 0 && row % 2 != 0) {
                                this.setBackground(colorLightPossiblePossition);
                            } else {
                                this.setBackground(colorDarkPossiblePossition);
                            }
                        }
                    }
                }
            }
        }

        /**
         * pridanie sachovych suradnic
         */
        private void setNumberCoordinates() {
            final JLabel numberLabel = new JLabel();
            numberLabel.setText(""  + (this.id / 8 + 1));
            numberLabel.setFont(new Font("Calibri", Font.BOLD, 20));
            numberLabel.setBackground(Color.BLACK);
            numberLabel.setBounds(50, 50, 200, 100);
            this.add(numberLabel);
        }

        /**
         * pridanie sachovych suradnic
         */
        private void setCharCoordinates() {
            final char[] letters = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H'};
            final JLabel charLabel = new JLabel();
            charLabel.setText(""  + letters[this.id % 8]);
            charLabel.setFont(new Font("Calibri", Font.BOLD, 20));
            charLabel.setBackground(Color.BLACK);
            charLabel.setBounds(50, 50, 200, 100);
            this.add(charLabel);
        }



        /**
         * pridanie figurky na policko
         * 
         * @param board doska s aktualnou poziciou figuriek
         */
        private void setPiece(final Board board) {
            this.removeAll();
            final JLayeredPane layeredPane = new JLayeredPane();
            layeredPane.setBounds(0, 0, 200, 100);

            if (board.getSquare(this.id) != null) {
                if (!board.getSquare(this.id).isFree()) {
                    try {
                        final BufferedImage pieceIcon = ImageIO.read(new File(piecePath +
                                board.getSquare(this.id).getPiece().toString() + ".png"));
                        add(new JLabel(new ImageIcon(pieceIcon)));
                    } catch (final IOException e) {
                        System.out.println("Error: " + e);
                    }
                }
            }
        }
    }
}