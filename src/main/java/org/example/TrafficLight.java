package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class TrafficLight extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Circle circle1 = new Circle(30);
        Circle circle2 = new Circle(30);
        Circle circle3 = new Circle(30);
        circle1.setFill(Color.RED);
        circle2.setFill(Color.YELLOW);
        circle3.setFill(Color.GREEN);
        circle1.setOpacity(1.0);
        circle2.setOpacity(0.3);
        circle3.setOpacity(0.3);
        circle1.setStroke(Color.DARKGRAY);
        circle2.setStroke(Color.DARKGRAY);
        circle3.setStroke(Color.DARKGRAY);
        circle1.setStrokeWidth(2);
        circle2.setStrokeWidth(2);
        circle3.setStrokeWidth(2);

        Text stop = new Text("Stop");
        stop.setFont(new Font(18));

        VBox vbox = new VBox(circle1, stop, circle2, circle3);
        vbox.setSpacing(5);
        vbox.setPadding(new Insets(20));
        vbox.setAlignment(Pos.CENTER);

        Scene scene = new Scene(vbox,800, 600);
        scene.setFill(Color.DARKGRAY);
        stage.setTitle("Traffic Light");
        stage.setScene(scene);
        stage.show();
    }
}
