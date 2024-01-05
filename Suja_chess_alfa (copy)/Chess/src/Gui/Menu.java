package Gui;

import java.awt.Color;
import java.awt.Font;
import java.awt.List;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Menu extends JPanel {
    private JLabel menu;
    private JButton newGame;
    private final Window window;
    private JLabel timer1;
    private JLabel timer2;
    private JLabel player1;
    private JLabel player2;

    Menu(final Window window) {
        this.setLayout(null);
        text();
        button();
        this.setVisible(true);
        this.window = window;;
    }

    public void text() {
        this.menu = new JLabel();
        this.menu.setText("Chess");
        this.menu.setFont(new Font("Calibri", Font.BOLD, 30));
        this.menu.setHorizontalAlignment(JLabel.CENTER);
        this.menu.setVerticalAlignment(JLabel.TOP);
        this.menu.setBackground(Color.BLACK);
        this.menu.setBounds(0, 0, 200, 100);
        this.add(menu);
    }

    private void button() {
        this.newGame = new JButton();
        this.newGame.setText("New Game");
        this.newGame.addActionListener(event -> startGame());
        this.newGame.setBounds(0, 200, 200, 200);
        this.add(newGame);
    }

    public void startGame() {
        this.removeAll();
        revalidate();
        repaint();
        this.window.startGame();
    }
}
