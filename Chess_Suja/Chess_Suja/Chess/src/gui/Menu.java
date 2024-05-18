package gui;

import chess.board.Board;
import chess.player.Player;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/**
 * This class represents the game menu in JavaFX.
 */
public class Menu extends VBox {
    private Label menuHeader;
    private Button newGameButton;
    private Label endGameLabel;
    private Label endGameStatus;
    private Button playAgainButton;
    private Label scoreLabel;
    private int score1;
    private int score2;

    private final ChessGame game; // Reference to the ChessGame for callbacks
    private Button settingsButton;

    /**
     * Constructor for the menu.
     * 
     * @param game The game instance this menu belongs to.
     */
    public Menu(final ChessGame game) {
        this.game = game;
        this.setPrefWidth(200);
        this.setPrefHeight(600);
        this.setTranslateY(50);
        this.setAlignment(Pos.TOP_CENTER);
        this.setSpacing(20);
        this.initComponents();

    }

    public void endGame(final Board board) {
        this.getChildren().clear();
        if (board.getCurrentPlayer().isCheck()) {
            final Player winner = board.getCurrentPlayer().getOponent();
            this.endGameStatus = new Label(winner.getColor().toString() + " player won");
            this.game.setLoser(board.getCurrentPlayer().getKing().getPosition());
            if (winner.getColor() == chess.board.Color.WHITE) {
                this.score1++;
            } else {
                this.score2++;
            }
        } else {
            this.endGameStatus.setText("Draw");
            this.game.setLoser(board.getCurrentPlayer().getKing().getPosition());
            this.game.setLoser(board.getCurrentPlayer().getOponent().getKing().getPosition());
        }
        this.scoreLabel.setText("Score: " + this.score1 + " : " + this.score2);
        this.endGameLabel.setText("Game Over");

        this.getChildren().addAll(this.endGameLabel, this.endGameStatus,
                this.scoreLabel, this.playAgainButton, this.newGameButton);
        this.playAgainButton.setVisible(true);
    }

    public void reset() {
        this.playAgainButton.setVisible(false);
        this.getChildren().setAll(this.menuHeader, this.newGameButton, this.scoreLabel);
    }

    public void resetScore() {
        this.score1 = 0;
        this.score2 = 0;
        this.scoreLabel.setText("Score: " + this.score1 + " : " + this.score2);
    }

    public void timerEnd(final boolean isWhite) {
        this.getChildren().clear();
        this.endGameLabel.setText("Game Over");
        if (!isWhite) {
            this.endGameStatus = new Label("Black player won on time");
            this.score2++;
        } else {
            this.score1++;
            this.endGameStatus = new Label("White player won on time");
        }
        this.scoreLabel.setText("Score: " + this.score1 + " : " + this.score2);
        this.getChildren().addAll(this.endGameLabel, this.endGameStatus, 
                this.scoreLabel, this.playAgainButton, this.newGameButton);
        this.playAgainButton.setVisible(true);
    }

    private void initComponents() {
        this.score1 = 0;
        this.score2 = 0;
        this.endGameStatus = new Label();
        this.scoreLabel = new Label();
        this.endGameLabel = new Label();
        this.menuHeader = new Label("Chess");
        this.menuHeader.setFont(Font.font("Calibri", FontWeight.BOLD, 30));
        this.endGameLabel.setFont(Font.font("Calibri", FontWeight.BOLD, 30));

        this.newGameButton = new Button("New Game");
        this.newGameButton.setOnAction(e -> game.startNewGame());

        this.playAgainButton = new Button("Play Again");
        this.playAgainButton.setOnAction(e -> game.restartGame());

        this.settingsButton = new Button("Settings");
        this.settingsButton.setOnAction(e -> game.settings());

        this.scoreLabel.setText("Score: " + score1 + " : " + score2);
        this.scoreLabel.setFont(Font.font("Calibri", FontWeight.BOLD, 20));

        this.getChildren().addAll(this.menuHeader, this.newGameButton, 
                this.settingsButton, this.scoreLabel, this.playAgainButton);
        this.playAgainButton.setVisible(false);
    }
}
