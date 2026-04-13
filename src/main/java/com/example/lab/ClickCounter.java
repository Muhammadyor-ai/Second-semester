package com.example.lab;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class ClickCounter extends Application {
    int count = 0;
    @Override
    public void start(Stage stage) throws Exception {
        Label clickDisplay = new Label("Clicks: " + count);
        clickDisplay.setFont(Font.font("Times New Roman", FontWeight.BOLD, 24));

        Button clickButton = new Button("Click me!");
        clickButton.setOnAction(event -> {
            count++;
            updateDisplay(clickDisplay);
        });

        VBox vbox = new VBox(clickDisplay, clickButton);
        vbox.setSpacing(20);
        vbox.setPadding(new Insets(30));
        vbox.setAlignment(Pos.CENTER);

        stage.setTitle("Click Counter");
        stage.setScene(new Scene(vbox, 300, 300));
        stage.show();
    }
    public void updateDisplay(Label label) {
        label.setText("Clicks: " + count);
    }
}
