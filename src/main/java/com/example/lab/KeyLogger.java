package com.example.lab;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class KeyLogger extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        TextField input = new TextField();

        TextArea logArea = new TextArea();
        logArea.setEditable(false);
        logArea.setPrefRowCount(5);

        Button clearButton = new Button("Clear log!");
        clearButton.setOnAction(event -> {logArea.clear();});

        input.setOnKeyPressed(event -> {
            String log = String.format("PRESSED  | Code: %s | Shift: %b | Ctrl: %b\n", event.getCode(), event.isShiftDown(), event.isControlDown());
            logArea.appendText(log);
        });
        input.setOnKeyReleased(event -> {
            logArea.appendText("RELEASED | Code: " + event.getCode() + "\n");
        });
        input.setOnKeyTyped(event -> {
            logArea.appendText("TYPED | Char: " + event.getCharacter() + "\n");
        });

        VBox root = new VBox(10, input, logArea, clearButton);
        root.setPadding(new Insets(20));

        stage.setTitle("Key Logger");
        stage.setScene(new Scene(root, 800, 600));
        stage.show();
    }
}
