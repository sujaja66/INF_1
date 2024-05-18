package gui;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.util.Duration;

public class Timer extends VBox {
    private final Timeline timeline;
    private int minutes;
    private int seconds;
    private int defaultMinutes;
    private int defaultSeconds;
    private Label timerLabel;
    private Runnable onTimeOut;

    public Timer(Label timerLabel, Runnable onTimeOut) {
        this.onTimeOut = onTimeOut;
        this.minutes = 10;
        this.defaultMinutes = 10;
        this.seconds = 0;
        this.defaultSeconds = 0;
        this.timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> updateTimer()));
        this.timeline.setCycleCount(Animation.INDEFINITE);
        this.timerLabel = timerLabel;
        this.timerLabel.setFont(Font.font("Arial", 15));
        this.updateDisplay();
    }

    public void startTimer() {
        this.timeline.play();
    }

    public void stopTimer() {
        this.timeline.stop();
    }

    public void resetTimer() {
        this.minutes = this.defaultMinutes;
        this.seconds = this.defaultSeconds;
        this.updateDisplay();
    }

    public void setMinutes(final int minutes) {
        this.minutes = minutes;
        this.defaultMinutes = minutes;
        this.updateDisplay();
    }

    private void updateTimer() {
        if (this.minutes == 0 && this.seconds == 0) {
            stopTimer();
            this.onTimeOut.run();
        } else {
            if (this.seconds == 0) {
                this.minutes--;
                this.seconds = 59;
            } else {
                this.seconds--;
            }
            this.updateDisplay();
        }
    }

    private void updateDisplay() {
        this.timerLabel.setText(String.format("%02d:%02d", this.minutes, this.seconds));
    }

    public Label getTimerLabel() {
        return this.timerLabel;
    }

}
