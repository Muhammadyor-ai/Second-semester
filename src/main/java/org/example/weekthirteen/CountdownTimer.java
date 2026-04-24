package org.example.weekthirteen;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.util.Duration;

public class CountdownTimer extends Application {
    boolean isRunning = false;
    int remainingSeconds = 0;
    Timeline timeline;
    boolean isReset = false;
    @Override
    public void start(Stage stage) throws Exception {
        TextField minuteField = new TextField();

        Button startButton = new Button("Start");
        Button pauseButton = new Button("Pause/Resume");
        Button resetButton = new Button("Reset");

        Label timeLabel = new Label("00:00");
        timeLabel.setFont(Font.font("Monospaced", FontWeight.BOLD, 52));
        Label errorLabel = new Label("");
        errorLabel.setFont(Font.font("Monospaced", FontWeight.NORMAL, 15));
        errorLabel.setTextFill(Color.RED);

        setupTimeLine(timeLabel);

        HBox buttonHbox = new HBox(startButton, pauseButton, resetButton);
        buttonHbox.setSpacing(20);
        buttonHbox.setAlignment(Pos.CENTER);

        startButton.setOnAction(e -> {
            String minuteS = minuteField.getText().trim();
            timeLabel.setTextFill(Color.BLACK);
            if (checkMinute(minuteS)) {
                int minute = Integer.parseInt(minuteS);
                remainingSeconds = minute * 60;
                timeLabel.setText(String.format("%02d:%02d", minute, 0));
                timeline.playFromStart();
                isRunning = true;
            }
            else {
                errorLabel.setText("Invalid minute!");
            }
        });

        pauseButton.setOnAction(e -> {
            if (isRunning) {
                timeline.pause();
                isRunning = !isRunning;
            }
            else {
                timeline.play();
                isRunning = !isRunning;
            }
        });
        resetButton.setOnAction(e -> {
            isReset = !isReset;
            remainingSeconds = 0;
            timeLabel.setText("00:00");
            timeLabel.setTextFill(Color.BLACK);
        });

        VBox root = new VBox(16, minuteField, errorLabel, timeLabel, buttonHbox);
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root, 340, 260);

        stage.setTitle("Timer");
        stage.setScene(scene);
        stage.show();
    }
    public boolean checkMinute(String minute) {
        if (minute == null) return false;
        try {
            Integer.parseInt(minute);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    public void setupTimeLine(Label timeLabel) {
        timeline = new Timeline(
                new KeyFrame(Duration.seconds(1), e -> {
                    if (remainingSeconds > 0) {
                        remainingSeconds--;
                        int minutes = remainingSeconds / 60;
                        int seconds = remainingSeconds % 60;
                        timeLabel.setText(String.format("%02d:%02d", minutes, seconds));
                    }
                    else if (remainingSeconds == 0 && !isReset) {
                        timeline.stop();
                        timeLabel.setTextFill(Color.RED);
                    }
                })
        );
        timeline.setCycleCount(Timeline.INDEFINITE);
    }
}
