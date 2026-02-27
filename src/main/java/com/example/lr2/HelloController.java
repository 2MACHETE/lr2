package com.example.lr2;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;

import java.sql.Time;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

public class HelloController {
    public Circle ball;
    public Pane gamePane;
    public Button play;
    public Label score;
    int scoreint = 0;
    public Boolean gamestarted = false;
    private Timer timer;

    public void buttonClick() {
        gamestarted = !gamestarted;
        ball.setVisible(true);
        ball.centerXProperty().bind(gamePane.layoutXProperty().divide(2));
        ball.centerYProperty().bind(gamePane.layoutYProperty().divide(2));
        score.setVisible(true);

        if (timer != null) {
            timer.cancel();
            timer.purge();
        }

        timer = new Timer("GameTimer", true);
        TimerTask task = new TimerTask() {
            @Override
            public void run() {
                if (gamestarted) {
                    Platform.runLater(() -> {
                        moveBallToRandomPosition();
                    });
                } else {
                    this.cancel();
                    timer.cancel();
                }
            }
        };
        timer.schedule(task, 0, 500);
    }

    public void moveBallToRandomPosition() {
        ball.centerXProperty().unbind();
        ball.centerYProperty().unbind();
        double newX, newY;
        Random random = new Random();
        boolean TF = random.nextBoolean();
        if (TF) {
            newX = -15 + ball.getRadius() +
                    random.nextDouble() * (gamePane.getScaleX() - 7 * ball.getRadius());
            newY = -15 + ball.getRadius() +
                    random.nextDouble() * (gamePane.getScaleY() - 7 * ball.getRadius());
        }
        else {
            newX = 15 + ball.getRadius() -
                    random.nextDouble() * (gamePane.getScaleX() - 7 * ball.getRadius());
            newY = 15 + ball.getRadius() -
                    random.nextDouble() * (gamePane.getScaleY() - 7 * ball.getRadius());
        }
        ball.setCenterX(newX);
        ball.setCenterY(newY);
        scoreint++;
        score.setText(String.valueOf(scoreint));
    }
}