package org.example;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.scene.text.Text;
public class HelloJavaFx extends Application{
    @Override
    public void start(Stage primaryStage) {
        Text fullName = new Text("Ortiqov Muhammadyorbek");
        fullName.setFont(Font.font("Times New Roman", FontWeight.BOLD, FontPosture.ITALIC, 20));

        Text studentID = new Text("ID: 250147");
        studentID.setFill(Color.RED);

        VBox vbox = new VBox(10, fullName, studentID);
        vbox.setAlignment(Pos.CENTER);

        StackPane root = new StackPane(vbox);
        primaryStage.setTitle("Student ID");
        primaryStage.setScene(new Scene(root, 300.0, 150.0));
        primaryStage.show();
    }
}