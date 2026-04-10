package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class RotatingEllipse extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        EllipsePane customPane = new EllipsePane();
        stage.setTitle("Rotating Ellipse");
        stage.setScene(new Scene(customPane, 500, 500));
        stage.show();
    }
}
