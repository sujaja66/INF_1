
package gui;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class Window extends JFrame {

    protected final WindowBoard board;
    protected final Menu menu;
    private final static Dimension minimumSize = new Dimension(800, 600);
    protected final static Dimension boardSize = new Dimension(600, 600);
    protected final static Dimension squareSize = new Dimension(75, 75);
    protected final static Dimension menuSize = new Dimension(200, 600);
    protected final static Color squareColor1 = new Color(230, 230, 230);
    protected final static Color squareColor2 = new Color(0, 85, 60);

    public Window() {
        super("Chess");

        this.setLayout(new BorderLayout());
        this.setMinimumSize(minimumSize);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        this.menu = new Menu();
        this.board = new WindowBoard();

        this.add(this.menu, BorderLayout.CENTER);
        this.add(this.board, BorderLayout.WEST);

        this.setVisible(true);
    }

}
