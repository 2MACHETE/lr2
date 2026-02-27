package com.example.lr2;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;

import java.util.Random;

public class HelloController {
    public Circle ball;
    public Pane gamePane;
    public Button play;
    public Label score;
    int scoreint = 0;

    public void buttonClick() {
    ball.setVisible(true);
        ball.centerXProperty().bind(gamePane.layoutXProperty().divide(2));
        ball.centerYProperty().bind(gamePane.layoutYProperty().divide(2));
        score.setVisible(true);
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