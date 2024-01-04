package Gui;

import java.util.Timer;
import java.util.TimerTask;

public class ChessClock {
    private int min;
    private int sec;
    private final Timer timer;
    private final TimerTask task;

    public ChessClock(final int minutes) {
        this.min = minutes;
        this.sec = 0;
        this.timer = new Timer();
        this.task = new TimerTask() {
            @Override
            public void run() {
                if (min == 0 && sec == 0) {
                    timer.cancel();
                } else {
                    if (sec == 0) {
                        min--;
                        sec = 59;
                    } else {
                        sec--;
                    }
                }
            }
        };
    }

    public void setTimer(){
        timer.scheduleAtFixedRate(task, 0, 1000);
    }
    
    public void stopTimer(){ //TODO: timer
        // timer.stop();
    }

    public void startTimer(){
        timer.scheduleAtFixedRate(task, 0, 1000);
    }

    public String getText(){
        return this.min + ":" + this.sec;
    }
}