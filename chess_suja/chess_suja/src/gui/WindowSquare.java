package gui;

import java.awt.*;
import java.awt.image.BufferedImage;

import javax.imageio.ImageIO;
import javax.swing.JPanel;

import chess.Board.Board;

public class WindowSquare extends JPanel {
    private final int squareID;

    WindowSquare(WindowBoard board, final int ID) {
        super(new GridLayout());
        this.squareID = ID;
        setPreferredSize(Window.squareSize);
        setColor();
        setPiece(null);
    }

    private void setColor() {
        int row = squareID / 8;
        if ((squareID + row) % 2 == 0) {
            setBackground(Window.squareColor1);
        } else {
            setBackground(Window.squareColor2);
        }
    }

    private void setPiece(final Board board){
        this.removeAll();
        if(!board.getSquare(squareID).isFree()){
            final BufferedImage pieceImage = board.getSquare(squareID).getPiece().toString();
        }
    }

}
