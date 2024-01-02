package Gui;

import java.awt.*;
import java.awt.Color;
import java.awt.event.*;
import java.awt.image.*;
import java.io.*;
import java.util.*;
import java.util.List;

import javax.imageio.*;
import javax.swing.*;

import Chess.Board.*;
import Chess.Move.*;
import Chess.Piece.*;
import Chess.Player.*;

public class Window {
    private Square sourceSquare;
    private Square destinationSquare;
    private Piece movedPiece;
    private final JFrame game;
    private final WindowBoard board;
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
    private static final String piecePath = "../Assets/";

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

    public void startGame() {
        List<WindowSquare> squares = this.board.getSquares();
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

        WindowSquare(final WindowBoard board, final int id) {
            super(new GridBagLayout());
            this.ID = id;
            setPreferredSize(sizeOfSquare);
            setColor();
            setPiece(chessBoard);
        }

        public void startGame() {
            addMouseListener(new MouseListener() {

                @Override
                public void mouseClicked(final MouseEvent e) {
                    if (e.getButton() == java.awt.event.MouseEvent.BUTTON1) {
                        System.out.println("Left" + ID);

                        if (sourceSquare == null) {
                            sourceSquare = chessBoard.getSquare(ID);
                            movedPiece = sourceSquare.getPiece();
                            if (movedPiece != null) {
                                setColorOfPickedSquare(sourceSquare.getPosition());
                                for (final Move move : chessBoard.getPieceMoves(movedPiece)) {
                                    setColorPossibleMove(move.getFinalPosition());
                                }
                            } else {
                                sourceSquare = null;
                            }
                        } else {
                            destinationSquare = chessBoard.getSquare(ID);
                            final Move newMove = MoveFactory.createMove(chessBoard, sourceSquare.getPosition(),
                                    destinationSquare.getPosition());
                            final MakeMove makeMove = chessBoard.getCurrentPlayer().makeMove(newMove);
                            if (makeMove.getStatus().isDone()) {
                                chessBoard = makeMove.getBoard();
                            }
                            setColorBack(sourceSquare.getPosition());
                            setColorOfPickedSquare(sourceSquare.getPosition());
                            for (final Move move : chessBoard.getPieceMoves(movedPiece)) {
                                setColorBack(move.getFinalPosition());
                            }
                            sourceSquare = null;
                            destinationSquare = null;
                            movedPiece = null;
                        }

                    } else if (e.getButton() == java.awt.event.MouseEvent.BUTTON3) {
                        System.out.println("Right" + ID);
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

                @Override
                public void mouseEntered(final MouseEvent e) {
                }

                @Override
                public void mouseExited(final MouseEvent e) {
                }

                // TODO: implement dragMethod
                @Override
                public void mousePressed(final MouseEvent e) {
                }

                @Override
                public void mouseReleased(final MouseEvent e) {
                }

            });
        }

        public void setColor() {
            int row = this.ID / 8;
            if (this.ID % 2 == 0 && row % 2 == 0 || this.ID % 2 != 0 && row % 2 != 0) {
                setBackground(colorDarkSquare);
            } else {
                setBackground(colorLightSquare);
            }
        }

        public void setColorOfPickedSquare(int id) {
            int row = id / 8;
            if (id % 2 == 0 && row % 2 == 0 || id % 2 != 0 && row % 2 != 0) {
                setBackground(colorDarkPickedSquare);
            } else {
                setBackground(colorLightPickedSquare);
            }
        }

        public void setColorBack(int id) {
            int row = id / 8;
            if (id % 2 == 0 && row % 2 == 0 || id % 2 != 0 && row % 2 != 0) {
                setBackground(colorDarkSquare);
            } else {
                setBackground(colorLightSquare);
            }
        }

        public void setColorPossibleMove(final int id) {
            int row = id / 8;
            if (id % 2 == 0 && row % 2 == 0 || id % 2 != 0 && row % 2 != 0) {
                setBackground(colorDarkPossiblePossition);
            } else {
                setBackground(colorLightPossiblePossition);
            }
        }

        public void setPiece(final Board board) {
            this.removeAll();
            if (!board.getSquare(this.ID).isFree()) {
                try {
                    final BufferedImage pieceIcon = ImageIO.read(new File(piecePath +
                            board.getSquare(this.ID).getPiece().toString() + ".png"));

                    add(new JLabel(new ImageIcon(pieceIcon)));
                } catch (IOException e) {
                    System.out.println("Error: " + e);
                }
            }
        }
    }
}