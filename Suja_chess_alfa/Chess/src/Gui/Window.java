package Gui;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.List;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import Chess.Board.Board;
import Chess.Board.Square;
import Chess.Move.Move;
import Chess.Piece.Piece;

public class Window {
    private Square sourceSquare;
    private Square destinationSquare;
    private Piece movedPiece;
    private final JFrame game;
    private final WindowBoard board;
    private final Board chessBoard;
    private final Menu menu;
    private final Color colorLightSquare = new Color(240, 240, 240);
    private final Color colorDarkSquare = new Color(10, 100, 45);
    private static final Dimension sizeOfWindow = new Dimension(800, 600);
    private static final Dimension sizeOfBoard = new Dimension(600, 600);
    private static final Dimension sizeOfSquare = new Dimension(75, 75);
    private static final String piecePath = "Assets/";

    public Window() {
        this.game = new JFrame("Chess");
        this.game.setSize(sizeOfWindow);
        this.game.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.game.setVisible(true);
        this.game.setLocationRelativeTo(null);
        this.game.setLayout(new BorderLayout());

        this.chessBoard = Board.startingPosition();
        this.chessBoard.toString();

        this.board = new WindowBoard();
        this.menu = new Menu();
        this.game.add(this.board, BorderLayout.WEST);
        this.game.add(this.menu, BorderLayout.CENTER);
    }

    private class WindowBoard extends JPanel {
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
            revalidate();
            repaint();
        }

    }

    private class WindowSquare extends JPanel {
        private final int ID;

        WindowSquare(final WindowBoard board, final int id) {
            super(new GridBagLayout());
            this.ID = id;
            setPreferredSize(sizeOfSquare);
            setColor();
            // setPiece(chessBoard);
            revalidate();
            repaint();
            // addMouseListener(new MouseListener() {

            // @Override
            // public void mouseClicked(final MouseEvent arg0) {
            // if(isLeftClick(event)){
            // if(sourceSquare == null){
            // sourceSquare = chessBoard.getSquare(ID);
            // movedPiece = sourceSquare.getPiece();
            // if(movedPiece == null){
            // sourceSquare = null;
            // }
            // } else {
            // destinationSquare = chessBoard.getSquare(ID);
            // final Move move = null;
            // final MakeMove move = chessBoard.getCurrentPlayer();
            // }

            // } else if(isRightClick(event)) {
            // }

            // }

            // @Override
            // public void mouseEntered(final MouseEvent arg0) {}
            // @Override
            // public void mouseExited(final MouseEvent arg0) {}
            // @Override
            // public void mousePressed(final MouseEvent arg0) {}
            // @Override
            // public void mouseReleased(final MouseEvent arg0) {}

            // });
        }

        public void setColor() {
            int row = this.ID / 8;
            if (ID % 2 == 0 && row % 2 == 0 || ID % 2 != 0 && row % 2 != 0) {
                setBackground(colorDarkSquare);
            } else {
                setBackground(colorLightSquare);
            }
        }

        public void setPiece(final Board board) {
            // this.removeAll();
            if (!board.getSquare(this.ID).isFree()) {
                try {
                    final BufferedImage pieceIcon = ImageIO.read(new File(piecePath +
                            board.getSquare(this.ID).getPiece().toString() + ".png"));

                    add(new JLabel(new ImageIcon(pieceIcon)));
                } catch (IOException e) {
                    System.out.println("Error: " + e);
                }
                System.out.println(piecePath + board.getSquare(this.ID).getPiece().toString() + ".png");
                File image = new File(piecePath + board.getSquare(this.ID).getPiece().toString() + ".png");
                if (image.exists()) {
                    System.out.println("File exists");
                } else {
                    System.out.println("File does not exist");
                }
            }
        }
    }
}