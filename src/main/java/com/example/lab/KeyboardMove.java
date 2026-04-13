package com.example.lab;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class KeyboardMove extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        Rectangle rectangle = new Rectangle(60, 40);
        rectangle.setStroke(Color.BLACK);
        rectangle.setFill(Color.BLUE);
        rectangle.setX(250);
        rectangle.setY(200);

        TextField currentPosition = new TextField("X: 220 Y: 180");
        currentPosition.setEditable(false);
        currentPosition.setFocusTraversable(false);
        currentPosition.setAlignment(Pos.BOTTOM_CENTER);

        Pane root = new Pane();
        root.setPrefWidth(500);
        root.setPrefHeight(400);
        root.getChildren().add(rectangle);
        root.getChildren().add(currentPosition);

        Scene scene = new Scene(root, 500, 400);
        scene.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.UP) {
                rectangle.setY(Math.max(0, rectangle.getY() - 10));
            }
            else if (e.getCode() == KeyCode.DOWN) {
                rectangle.setY(Math.min(400 - 40, rectangle.getY() + 10));
            }
            else if (e.getCode() == KeyCode.LEFT) {
                rectangle.setX(Math.max(0, rectangle.getX() - 10));
            }
            else if (e.getCode() == KeyCode.RIGHT) {
                rectangle.setX(Math.min(500 - 60, rectangle.getX() + 10));
            }

            currentPosition.setText("X: " + rectangle.getX() + " Y: " + rectangle.getY());
        });

        stage.setTitle("Keyboard Move");
        stage.setScene(scene);
        stage.show();

        root.requestFocus();
    }
}
