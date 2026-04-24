package org.example.weekthirteen;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.io.*;

public class ExpenseTracker extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Label categoryLabel = new Label("Category: ");
        Label amountLabel = new Label("Amount: ");
        Label noteLabel = new Label("Note");
        Label errorLabel = new Label("");
        errorLabel.setTextFill(Color.RED);

        TextField categoryField = new TextField();
        TextField amountField = new TextField();
        TextField noteField = new TextField();

        Button addButton = new Button("Add Expense");

        GridPane grid = new GridPane(10, 12);
        grid.add(categoryLabel, 0, 0);
        grid.add(amountLabel, 1, 0);
        grid.add(noteLabel, 2, 0);
        grid.add(categoryField, 0, 1);
        grid.add(amountField, 1, 1);
        grid.add(noteField, 2, 1);
        grid.add(addButton, 1, 2);
        grid.add(errorLabel, 1, 3);
        grid.setAlignment(Pos.CENTER);
        grid.setPadding(new Insets(20));

        TextArea table = new TextArea();
        table.setEditable(false);
        table.setMaxWidth(300);
        table.setMaxHeight(250);

        addButton.setOnAction(event -> {
            boolean hasError = true;
            if (categoryField.getText().trim().isEmpty()) {errorLabel.setText("Write the category!");}
            else if (amountField.getText().trim().isEmpty()) {errorLabel.setText("Write the amount!");}
            else {
                //data -> database
                String category = categoryField.getText().trim();
                String amount = amountField.getText().trim();
                String note = noteField.getText().trim();
                if (!checkAmount(amount)) {
                    errorLabel.setText("Invalid amount!");
                    return;
                }
                else if (!checkCategory(category)) {
                    errorLabel.setText("Invalid category!");
                    return;
                }
                try {
                    BufferedWriter bw = new BufferedWriter(new FileWriter("expenses.txt", true));
                    String data = category + "|" + amount + "|" + note;
                    bw.write(data);
                    bw.newLine();
                    bw.close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                //database -> textArea
                try {
                    BufferedReader br = new BufferedReader(new FileReader("expenses.txt"));
                    String line;
                    int i = 0;
                    while ((line = br.readLine()) != null) {
                        String [] data = line.split("\\|");
                        if (table.getText().isEmpty()) table.setText(data[0] + " --- $" + data[1] + " " + data[2]);
                        else table.setText(table.getText() + "\n" + data[0] + " --- $" + data[1] + " " + data[2]);
                        i++;
                    }
                    br.close();
                    table.setText(table.getText() + "\n" + "Total: $" + getTotalAmount());
                    hasError = false;
                    errorLabel.setText("Saved!");
                    errorLabel.setTextFill(Color.GREEN);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                categoryField.clear();
                amountField.clear();
                noteField.clear();
                if (hasError) errorLabel.setText("");
            }

        });

        VBox root = new VBox(grid, table);
        root.setAlignment(Pos.CENTER);
        root.setSpacing(12);
        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 460, 420);
        stage.setTitle("Expense Tracker");
        stage.setScene(scene);
        stage.show();
    }
    public boolean checkCategory(String category) {
        try {
            Integer.parseInt(category);
            Double.parseDouble(category);
            return false;
        } catch (Exception e) {
            return true;
        }
    }
    public boolean checkAmount(String amount) {
        try {
            Integer.parseInt(amount);
            return true;
        } catch (Exception _) {}
        try {
            Double.parseDouble(amount);
            return true;
        } catch (Exception exc) {
            return false;
        }
    }
    public double getTotalAmount() throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("expenses.txt"));
        String line;
        double i = 0;
        while ((line = br.readLine()) != null) {
            String [] data = line.split("\\|");
            i += Double.parseDouble(data[1]);
        }
        br.close();
        return i;
    }
}
