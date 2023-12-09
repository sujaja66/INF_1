package gui;

import java.awt.GridLayout;
import java.util.ArrayList;

import javax.swing.JPanel;

public class WindowBoard extends JPanel {
    private final ArrayList<WindowSquare> squares;

    public WindowBoard() {
        super(new GridLayout(8, 8));
        this.squares = new ArrayList<>();

        for (int i = 0; i < 64; i++) {
            final WindowSquare square = new WindowSquare(this, i);
            this.squares.add(square);
            add(square);
        }
        setSize(Window.boardSize);
    }

}
