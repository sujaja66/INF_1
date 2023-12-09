package gui;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Menu extends JPanel {
    private JLabel menu;
    private JButton newGame;

    Menu() {
        this.setLayout(null);
        text();
        button();
        this.setVisible(true);
    }

    public void text() {
        this.menu = new JLabel();
        this.menu.setText("Chess2");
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
        this.newGame.addActionListener(event -> newGame());
        this.newGame.setBounds(0, 200, 200, 200);
        this.add(newGame);
    }

    private void newGame() {

    }

}
