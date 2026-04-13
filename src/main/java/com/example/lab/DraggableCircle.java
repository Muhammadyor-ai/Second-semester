package com.example.lab;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class DraggableCircle extends Application {
    double offsetX, offsetY;
    @Override
    public void start(Stage stage) throws Exception {
        Circle circle = new Circle(40);
        circle.setStroke(Color.BLACK);
        circle.setFill(Color.CORAL);
        circle.setCenterY(200);
        circle.setCenterX(250);

        Pane root = new Pane(circle);
        root.setPrefHeight(400);
        root.setPrefWidth(500);

        root.setOnMousePressed(event -> {
            offsetX = event.getSceneX() - circle.getCenterX();
            offsetY = event.getSceneY() - circle.getCenterY();
        });
        root.setOnMouseDragged(event -> {
            circle.setCenterX(event.getSceneX() - offsetX);
            circle.setCenterY(event.getSceneY() - offsetY);
            circle.setFill(Color.TOMATO);
        });
        root.setOnMouseReleased(event -> {
            circle.setFill(Color.BLUE);
        });

        stage.setTitle("Draggable Circle");
        stage.setScene(new Scene(root, 500, 400));
        stage.show();

    }
}
