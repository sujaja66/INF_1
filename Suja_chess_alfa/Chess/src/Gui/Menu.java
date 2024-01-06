package Gui;

import java.awt.Color;
import java.awt.Font;
import java.awt.List;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import Chess.Board.Board;
import Chess.Player.Player;

public class Menu extends JPanel {
    private JLabel menuText;
    private JButton newGame;
    private final Window window;
    private JLabel endGame;
    private JLabel endGameStatus;
    private JButton playAgainButton;
    private JLabel score;
    private int score1;
    private int score2;

    //TODO: timer
    //TODO: new game Button
    private JLabel timer1;
    private JLabel timer2;
    private JLabel player1;
    private JLabel player2;

    Menu(final Window window) {
        this.setLayout(null);
        text();
        button();
        score();
        this.setVisible(true);
        this.window = window;
        this.score1 = 0;
        this.score2 = 0;
    }

    public void text() {
        this.menuText = new JLabel();
        this.menuText.setText("Chess");
        this.menuText.setFont(new Font("Calibri", Font.BOLD, 30));
        this.menuText.setHorizontalAlignment(JLabel.CENTER);
        this.menuText.setVerticalAlignment(JLabel.TOP);
        this.menuText.setBackground(Color.BLACK);
        this.menuText.setBounds(0, 0, 200, 100);
        this.add(menuText);
    }

    private void button() {
        this.newGame = new JButton();
        this.newGame.setText("New Game");
        this.newGame.addActionListener(event -> startGame());
        this.newGame.setBounds(50, 275, 100, 50);
        this.add(newGame);
    }

    public void startGame() {
        this.removeAll();
        this.add(menuText);
        revalidate();
        repaint();
        this.window.startGame();
    }

    public void newGame() {
        this.removeAll();
        this.add(menuText);
        score();
        revalidate();
        repaint();
        this.window.newGame();
    }

    public void endGame(final Board board) {
        this.removeAll();
        this.endGame = new JLabel();
        this.endGame.setText("Koniec hry");
        this.endGame.setFont(new Font("Calibri", Font.BOLD, 30));
        this.endGame.setHorizontalAlignment(JLabel.CENTER);
        this.endGame.setVerticalAlignment(JLabel.TOP);
        this.endGame.setBackground(Color.BLACK);
        this.endGame.setBounds(0, 200, 200, 100);

        this.endGameStatus = new JLabel();
        if(board.getCurrentPlayer().isChesckMate()) {
            Player winer = board.getCurrentPlayer().getOponent();
            this.endGameStatus.setText(winer.getColor().toStringEndGame() + " Hrac vyhral");
            if (winer.getColor() == Chess.Board.Color.WHITE) {
                score1++;
            } else {
                score2++;
            }
            this.endGameStatus.setBounds(0, 250, 200, 100);
        } else {
            this.endGameStatus.setText("Remiza");
            this.endGameStatus.setBounds(50, 250, 200, 100);
        }
        this.endGameStatus.setFont(new Font("Calibri", Font.BOLD, 20));
        this.endGameStatus.setHorizontalAlignment(JLabel.CENTER);
        this.endGameStatus.setVerticalAlignment(JLabel.TOP);
        this.endGameStatus.setBackground(Color.BLACK);

        this.playAgainButton = new JButton();
        this.playAgainButton.setText("Play Again");
        this.playAgainButton.addActionListener(event -> newGame());
        this.playAgainButton.setBounds(50, 275, 100, 50);

        this.add(playAgainButton);
        this.add(menuText);
        this.add(endGameStatus);
        this.add(endGame);
        revalidate();
        repaint();
    }

    public void score(){
        this.score = new JLabel();
        this.score.setText(score1 + " : " + score2);
        this.score.setFont(new Font("Calibri", Font.BOLD, 20));
        this.score.setHorizontalAlignment(JLabel.CENTER);
        this.score.setVerticalAlignment(JLabel.TOP);
        this.score.setBackground(Color.BLACK);
        this.score.setBounds(75, 40, 50, 70);
        this.add(score);
    }
}
