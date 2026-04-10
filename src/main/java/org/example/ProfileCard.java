package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class ProfileCard extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Label name = new Label("Suhrob");
        name.setTextFill(Color.WHITE);
        name.setFont(Font.font("", FontWeight.BOLD, 16));
        HBox hbox = new HBox(name);
        hbox.setPadding(new Insets(12));
        hbox.setStyle( "-fx-background-color: #2C3E50;");
        hbox.setAlignment(Pos.TOP_CENTER);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        grid.add(new Label("Department"), 0, 0);
        grid.add(new Label("Year"), 0, 1);
        grid.add(new Label("GPA"), 0, 2);
        grid.add(new Label("AI & Robotics"), 1, 0);
        grid.add(new Label("2026"), 1, 1);
        grid.add(new Label("2.5"), 1, 2);
        grid.setAlignment(Pos.CENTER);

        Label label = new Label("New UzbekistanUniversity");
        label.setPadding(new Insets(8));
        label.setStyle("-fx-background-color: #ECF0F1; -fx-font-size: 13;");

        BorderPane root = new BorderPane();
        root.setTop(hbox);
        root.setCenter(grid);
        root.setBottom(label);

        stage.setTitle("Profile Card");
        stage.setScene(new Scene(root, 400, 250));
        stage.show();
    }
}
