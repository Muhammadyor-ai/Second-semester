package com.example.lab;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class MouseCords extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Label currentPositionLabel = new Label("X: 0.0 Y: 0.0");
        currentPositionLabel.setFont(Font.font("Times New Roman", FontWeight.MEDIUM, 15));
        currentPositionLabel.setStyle("-fx-background-color: #FFFFFF");
        currentPositionLabel.setPrefWidth(800);
        currentPositionLabel.setPrefHeight(currentPositionLabel.getHeight() + 10);
        currentPositionLabel.setAlignment(Pos.CENTER);

        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: #87CEEB;");
        root.setOnMouseMoved(event -> {
            currentPositionLabel.setText("X: " + event.getX() + " Y: " + event.getY());
        });
        root.setOnMouseClicked(mouseEvent -> {
            int r = (int)(Math.random()*256);
            int g = (int)(Math.random()*256);
            int b = (int)(Math.random()* 256);
            String background = String.format("-fx-background-color: rgb(%d,%d,%d);", r, g, b);
            root.setStyle(background);
        });
        root.setOnMouseExited(mouseEvent -> {
            currentPositionLabel.setText("Move the mouse over the pane");
        });
        root.getChildren().add(currentPositionLabel);
        StackPane.setAlignment(currentPositionLabel, Pos.BOTTOM_CENTER);

        stage.setTitle("Mouse cords");
        stage.setScene(new Scene(root, 800, 600));
        stage.show();
    }
}
