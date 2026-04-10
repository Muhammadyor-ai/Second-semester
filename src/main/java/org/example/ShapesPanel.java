package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class ShapesPanel extends Application {
    @Override
    public void start(Stage stage) {
        Rectangle rectangle = new Rectangle(80, 60);
        rectangle.setFill(Color.RED);
        rectangle.setArcHeight(20);
        rectangle.setArcWidth(20);
        rectangle.setStroke(Color.BLACK);
        rectangle.setStrokeWidth(2);

        Circle circle = new Circle(40);
        circle.setFill(Color.BLUE);
        circle.setStroke(Color.BLACK);
        circle.setStrokeWidth(2);

        Ellipse ellipse = new Ellipse(50, 30);
        ellipse.setStroke(Color.RED);
        ellipse.setStrokeWidth(2);

        HBox vbox = new HBox(20, rectangle, circle, ellipse);
        vbox.setPadding(new Insets(20));
        vbox.setAlignment(Pos.CENTER);

        StackPane root = new StackPane(vbox);
        stage.setTitle("Shape");
        stage.setScene(new Scene(root, 400, 200));
        stage.show();
    }
}
