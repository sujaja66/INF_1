package gui;

import chess.board.Board;
import chess.board.Square;
import chess.move.MakeMove;
import chess.move.Move;
import chess.piece.Piece;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class ChessGame extends Application {
    private Board chessBoard;
    private Piece movedPiece;
    private Square sourceSquare;
    private Square destinationSquare;
    private GridPane chessBoardPane;
    private Menu menu;
    private BorderPane root;
    private Timer whiteTimer;
    private Timer blackTimer;
    private Settings seting;
    private String lightSquare;
    private String darkSquare;
    private String lightPickedSquare;
    private String darkPickedSquare;
    private String loseColor;
    private Label whitePlayerLabel;
    private Label blackPlayerLabel;
    private Label whiteTimerLabel;
    private Label blackTimerLabel;
    private VBox timerBox;
    private VBox whiteTimerBox;
    private VBox blackTimerBox;

    @Override
    public void start(final Stage primaryStage) {
        primaryStage.setTitle("Chess");

        final Image icon = new Image(getClass().getResourceAsStream("/Assets/icon.png"));
        primaryStage.getIcons().add(icon);

        this.lightSquare = "#ffffff";
        this.darkSquare = "#106040";
        this.lightPickedSquare = "#f0ff80";
        this.darkPickedSquare = "#ff6030";
        this.loseColor = "#ff0000";

        this.chessBoard = Board.startingPosition();
        this.chessBoardPane = new GridPane();

        this.menu = new Menu(this);
        this.seting = new Settings(this);
        this.root = new BorderPane();

        this.root.setCenter(chessBoardPane);
        this.root.setRight(menu);

        this.whitePlayerLabel = new Label("White PLayer");
        this.whitePlayerLabel.setFont(Font.font("Arial", FontWeight.BOLD, 25));

        this.blackPlayerLabel = new Label("Black PLayer");
        this.blackPlayerLabel.setFont(Font.font("Arial", FontWeight.BOLD, 25));

        this.whiteTimerLabel = new Label();
        this.whiteTimerLabel.setFont(Font.font("Arial", 15));

        this.blackTimerLabel = new Label();
        this.blackTimerLabel.setFont(Font.font("Arial", 15));

        this.whiteTimer = new Timer(whiteTimerLabel, () -> endOnTime(false));
        this.blackTimer = new Timer(blackTimerLabel, () -> endOnTime(true));

        this.whiteTimerBox = new VBox(10, whitePlayerLabel, whiteTimer.getTimerLabel());
        this.blackTimerBox = new VBox(10, blackPlayerLabel, blackTimer.getTimerLabel());

        this.whiteTimerBox.setAlignment(Pos.CENTER);
        this.blackTimerBox.setAlignment(Pos.CENTER);

        this.timerBox = new VBox(20, blackTimerBox, whiteTimerBox);
        this.timerBox.setPrefWidth(200);
        this.timerBox.setPrefHeight(600);
        this.timerBox.setAlignment(Pos.CENTER);

        this.drawBoard();

        final Scene scene = new Scene(root, 800, 600);
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();

    }

    private void setActionListener() {
        int id = 0;
        for (final Node square : this.chessBoardPane.getChildren()) {
            this.setPiece((StackPane) square, id);
            square.setOnMouseClicked(e -> {
                if (e.getButton() == MouseButton.PRIMARY) {
                    this.processClick(this.chessBoardPane.getChildren().indexOf(square));
                }
            });
            id++;
        }
    }

    private void processClick(final int squareId) {
        if (this.sourceSquare == null) {
            this.sourceSquare = this.chessBoard.getSquare(squareId);
            this.movedPiece = this.sourceSquare.getPiece();
            if (this.movedPiece == null || this.movedPiece.getColor() != this.chessBoard.getCurrentPlayer().getColor()) {
                this.sourceSquare = null;
                this.movedPiece = null;
            } else {
                StackPane square = (StackPane) this.chessBoardPane.getChildren().get(squareId);
                for (final Move move : this.movedPiece.getMoves(this.chessBoard)) {
                    square = (StackPane) this.chessBoardPane.getChildren().get(move.getFinalPosition());
                    if (!move.execute().getCurrentPlayer().getOponent().isCheck()) {
                        this.setColorMovingPiece(square, move.getFinalPosition());
                    }
                }
            }
        } else {
            this.destinationSquare = this.chessBoard.getSquare(squareId);
            final Move newMove = MakeMove.createMove(
                    this.chessBoard, 
                    this.sourceSquare.getPosition(),
                    this.destinationSquare.getPosition());
            final MakeMove makeMove = this.chessBoard.makeMove(newMove);
            if (makeMove.getIfIsLegal()) {
                this.chessBoard = makeMove.getBoard();
            }
            this.sourceSquare = null;
            this.destinationSquare = null;
            this.movedPiece = null;
            this.switchTimers();
            this.redrawBoard();
        }
    }

    private void switchTimers() {
        if (this.chessBoard.getCurrentPlayer().getColor() == chess.board.Color.WHITE) {
            this.blackTimer.stopTimer();
            this.whiteTimer.startTimer();
        } else {
            this.whiteTimer.stopTimer();
            this.blackTimer.startTimer();
        }
    }

    private void redrawBoard() {
        for (int i = 0; i < 64; i++) {
            final StackPane square = (StackPane) this.chessBoardPane.getChildren().get(i);
            this.setColor(square, i);
            this.setPiece(square, i);
        }
        if (this.chessBoard.getCurrentPlayer().isChesckMate()) {
            this.endGame(this.chessBoard);
            for (final Node square : this.chessBoardPane.getChildren()) {
                square.setOnMouseClicked(null);
            }
        } else if (this.chessBoard.getCurrentPlayer().isStaleMate()) {
            this.endGame(this.chessBoard);
            for (final Node square : this.chessBoardPane.getChildren()) {
                square.setOnMouseClicked(null);
            }
        }
    }

    private void drawBoard() {
        this.chessBoardPane.getChildren().clear();
        for (int i = 0; i < 64; i++) {
            final StackPane square = new StackPane();
            square.setPrefSize(75, 75);
            this.setColor(square, i);
            this.chessBoardPane.add(square, i % 8, i / 8);
        }
        this.setActionListener();
    }

    private void setColor(final StackPane square, final int id) {
        final int row = id / 8;
        if (id % 2 == row % 2) {
            square.setStyle("-fx-background-color: " + this.lightSquare + ";");
        } else {
            square.setStyle("-fx-background-color: " + this.darkSquare + ";");
        }
    }

    private void setColorMovingPiece(final StackPane square, final int id) {
        final int row = id / 8;
        if (id % 2 == row % 2) {
            square.setStyle("-fx-background-color: " + this.lightPickedSquare + ";");
        } else {
            square.setStyle("-fx-background-color: " + this.darkPickedSquare + ";");
        }
    }

    public void setLoser(final int id) {
        final StackPane square = (StackPane) this.chessBoardPane.getChildren().get(id);
        square.setStyle("-fx-background-color: " + this.loseColor + ";");
    }

    private void setPiece(final StackPane square, final int id) {
        square.getChildren().clear();
        if (!this.chessBoard.getSquare(id).isFree()) {
            try {
                final Image pieceImage = new Image(
                        "file:Assets/" + this.chessBoard.getSquare(id).getPiece().toString() + ".png");
                final ImageView pieceImageView = new ImageView(pieceImage);
                square.getChildren().add(pieceImageView);
            } catch (final Exception e) {
                System.out.println("Error loading piece image: " + e.getMessage());
            }
        }
    }

    public void startNewGame() {
        this.menu.resetScore();
        this.restartGame();
    }

    public void restartGame() {
        this.chessBoard = Board.startingPosition();
        this.root.setRight(timerBox);
        this.setActionListener();
        this.whiteTimer.resetTimer();
        this.blackTimer.resetTimer();
        this.whiteTimer.startTimer();
    }

    public void endGame(final Board board) {
        this.menu.endGame(board);
        this.root.setRight(this.menu);
        this.whiteTimer.stopTimer();
        this.blackTimer.stopTimer();
    }

    public void endOnTime(final boolean isWhite) {
        this.menu.timerEnd(isWhite);
        this.root.setRight(this.menu);
    }

    public void menu() {
        this.root.setRight(this.menu);
    }

    public void settings() {
        this.root.setRight(this.seting);
    }

    public void setLightSquareColor(final Color value) {
        this.lightSquare = toHexString(value);
        this.redrawBoard();
    }

    public void setDarkSquareColor(final Color value) {
        this.darkSquare = toHexString(value);
        this.redrawBoard();
    }

    public void setLightPickedSquareColor(final Color value) {
        this.lightPickedSquare = toHexString(value);
        this.redrawBoard();
    }

    public void setDarkPickedSquareColor(final Color value) {
        this.darkPickedSquare = toHexString(value);
        this.redrawBoard();
    }

    private String toHexString(final Color color) {
        return String.format("#%02X%02X%02X",
                (int) (color.getRed() * 255),
                (int) (color.getGreen() * 255),
                (int) (color.getBlue() * 255));
    }

    public void changeTimer(final int time) {
        this.whiteTimer.setMinutes(time);
        this.blackTimer.setMinutes(time);
        this.menu();
    }

    public static void main(final String[] args) {
        launch(args);
    }
}
