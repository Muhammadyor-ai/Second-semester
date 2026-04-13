package com.example.lab;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class SimpleCalc extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Label errorLabel = new Label("");
        errorLabel.setFont(Font.font("Times New Roman", FontWeight.MEDIUM, 15));

        TextField number1 = new TextField("Number 1");
        TextField number2 = new TextField("Number 2");
        TextField result = new TextField("");
        number1.setFont(Font.font("Times New Roman", FontWeight.MEDIUM, 15));
        number2.setFont(Font.font("Times New Roman", FontWeight.MEDIUM, 15));
        result.setFont(Font.font("Times New Roman", FontWeight.MEDIUM, 15));
        result.setEditable(false);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        grid.setAlignment(Pos.CENTER);

        grid.add(number1, 0, 0);
        grid.add(number2, 0, 1);

        Button calculateButton = new Button("Calculate ");
        calculateButton.setFont(Font.font("Times New Roman", FontWeight.MEDIUM, 15));
        calculateButton.setOnAction(event -> {
            double number1D = 0.0, number2D = 0.0;
            try {
                number1D = Double.parseDouble(number1.getText());
                number2D = Double.parseDouble(number2.getText());
            } catch (Exception e) {
                errorLabel.setText("Invalid Input");
                return;
            }
            double resultD = number1D + number2D;
            result.setText(String.format("%.2f", resultD));
        });

        grid.add(result, 0, 2);
        grid.add(calculateButton, 0, 3);

        Button clearButton = new Button("Clear");
        clearButton.setFont(Font.font("Times New Roman", FontWeight.MEDIUM, 15));
        clearButton.setOnAction(event -> {
            number1.clear();
            number2.clear();
            result.clear();
            errorLabel.setText("");
        });

        grid.add(clearButton, 0, 4);
        grid.add(errorLabel, 0, 5);

        stage.setTitle("Simple Calculator");
        stage.setScene(new Scene(grid, 300, 300));
        stage.show();
    }
}
