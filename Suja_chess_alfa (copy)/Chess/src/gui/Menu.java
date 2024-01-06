package gui;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import chess.board.Board;
import chess.player.Player;

/**
 * Táto trieda predstavuje menu hry.
 */
public class Menu extends JPanel {
    private JLabel menuHeader;
    private JButton newGame;
    private final Window window;
    private JLabel endGame;
    private JLabel endGameStatus;
    private JButton playAgainButton;
    private JLabel score;
    private int score1;
    private int score2;

    // TODO: timer
    private JLabel timer1;
    private JLabel timer2;
    private JLabel player1;
    private JLabel player2;

    /**
     * @param window okno, v ktorom je menu zobrazené.
     */
    Menu(final Window window) {
        this.setLayout(null);
        this.text();
        this.button();
        this.setVisible(true);
        this.window = window;
        this.score1 = 0;
        this.score2 = 0;
    }

    /**
     * Metóda pre ukončenie hry, vypise vyhercu a zapise skore.
     * 
     * @param board hracia doska
     */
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
        if (board.getCurrentPlayer().isChesckMate()) {
            final Player winer = board.getCurrentPlayer().getOponent();
            this.endGameStatus.setText(winer.getColor().toStringEndGame() + " Hrac vyhral");
            if (winer.getColor() == chess.board.Color.WHITE) {
                this.score1++;
            } else {
                this.score2++;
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

        this.score = new JLabel();
        this.score.setText(this.score1 + " : " + this.score2);
        this.score.setFont(new Font("Calibri", Font.BOLD, 20));
        this.score.setHorizontalAlignment(JLabel.CENTER);
        this.score.setVerticalAlignment(JLabel.TOP);
        this.score.setBackground(Color.BLACK);
        this.score.setBounds(75, 40, 50, 70);

        this.playAgainButton = new JButton();
        this.playAgainButton.setText("Play Again");
        this.playAgainButton.addActionListener(event -> this.newGame());
        this.playAgainButton.setBounds(50, 275, 100, 50);

        this.add(this.playAgainButton);
        this.add(this.score);
        this.add(this.menuHeader);
        this.add(this.endGameStatus);
        this.add(this.endGame);
        this.revalidate();
        this.repaint();
    }

    /**
     * Metóda pre vytvorenie nadpisu v menu.
     */
    private void text() {
        this.menuHeader = new JLabel();
        this.menuHeader.setText("Chess");
        this.menuHeader.setFont(new Font("Calibri", Font.BOLD, 30));
        this.menuHeader.setHorizontalAlignment(JLabel.CENTER);
        this.menuHeader.setVerticalAlignment(JLabel.TOP);
        this.menuHeader.setBackground(Color.BLACK);
        this.menuHeader.setBounds(0, 0, 200, 100);
        this.add(this.menuHeader);
    }

    /**
     * Metóda pre vytvorenie tlačidla "New Game" v menu po odohrani.
     */
    private void button() {
        this.newGame = new JButton();
        this.newGame.setText("New Game");
        this.newGame.addActionListener(event -> this.startGame());
        this.newGame.setBounds(50, 275, 100, 50);
        this.add(this.newGame);
    }

    /**
     * Metóda pre spustenie novej hry.
     */
    private void startGame() {
        this.removeAll();
        this.add(this.menuHeader);
        this.revalidate();
        this.repaint();
        this.window.startGame();
    }

    /**
     * Metóda pre začatie novej hry po uz odohratej partii.
     */
    private void newGame() {
        this.removeAll();
        this.add(this.menuHeader);
        this.revalidate();
        this.repaint();
        this.window.newGame();
    }

}
