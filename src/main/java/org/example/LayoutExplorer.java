package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LayoutExplorer extends Application {
    @Override
    public void start(Stage stage) {
        Button fileButton = new Button("File");
        Button saveButton = new Button("Save");
        Button cancelButton = new Button("Cancel");
        HBox hbox = new HBox(10, fileButton, saveButton, cancelButton);
        hbox.setPadding(new Insets(10));
        hbox.setStyle("-fx-background-color: gold;");
        hbox.setAlignment(Pos.TOP_CENTER);

        Label label1 = new Label("CS101");
        Label label2 = new Label("CS201");
        Label label3 = new Label("CS221");
        Label label4 = new Label("CS301");
        VBox vbox = new VBox(label1, label2, label3, label4);
        vbox.setAlignment(Pos.TOP_LEFT);

        TextField firstName = new TextField("Ortiqov");
        TextField lastName = new TextField("Muhammadyorbek");
        GridPane gridPane = new GridPane(5, 5);
        gridPane.setAlignment(Pos.CENTER);
        gridPane.setPadding(new Insets(10));
        gridPane.add(hbox, 1, 0);
        gridPane.add(lastName, 1, 1);
        gridPane.add(firstName, 1, 2);
        gridPane.add(vbox, 0, 0);

        BorderPane root = new BorderPane(gridPane);
        stage.setTitle("Layout Explorer");
        stage.setScene(new Scene(root));
        stage.show();
    }
}
