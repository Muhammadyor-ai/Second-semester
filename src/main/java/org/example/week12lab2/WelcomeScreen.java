package org.example.week12lab2;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.Duration;

public class WelcomeScreen extends Application {
    LoginScreen loginScreen;
    Color backgroundColor = Color.color(Math.random(), Math.random(), Math.random());
    @Override
    public void start(Stage stage) throws Exception {
        Label welcoming = new Label("Welcome user: " + CurrentData.username);

        Button logOutButton = new Button("Log out");
        logOutButton.setOnAction(e -> {
            CurrentData.clearName();
            loginScreen = new LoginScreen();
            try {
                loginScreen.start(stage);
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }
        });

        VBox rootVbox = new VBox(welcoming, logOutButton);
        rootVbox.setSpacing(10);
        rootVbox.setFillWidth(false);
        rootVbox.setAlignment(Pos.CENTER);

        StackPane root = new StackPane(rootVbox);
        StackPane.setAlignment(rootVbox, Pos.CENTER);
        root.setBackground(new Background(new BackgroundFill(backgroundColor, CornerRadii.EMPTY, Insets.EMPTY)));


        Timeline timeline = new Timeline(
                new KeyFrame(Duration.millis(0), e ->
                        randomBackText(root, welcoming)
                ),
                new KeyFrame(Duration.millis(750), e ->
                        randomBackText(root, welcoming)
                ),
                new KeyFrame(Duration.millis(1250), e ->
                        randomBackText(root, welcoming)
                )
        );
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        stage.setTitle("Welcoming");
        stage.setScene(new Scene(root, 800, 600));
        stage.show();
    }
    public void randomBackText(StackPane root, Label label) {
        double r = Math.random();
        double g = Math.random();
        double b = Math.random();
        double l = r*0.299 + g*0.587 + b*0.114;
        root.setBackground(new Background(new BackgroundFill(Color.color(r, g, b), CornerRadii.EMPTY, Insets.EMPTY)));
        if (l > 0.5) label.setTextFill(Color.color(r * 0.2, g * 0.2, b * 0.2));
        else label.setTextFill(Color.color(1 - (1 - r) * 0.2, 1 - (1 - g) * 0.2, 1 - (1 - b) * 0.2));
    }
}