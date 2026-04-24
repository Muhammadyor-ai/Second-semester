package org.example.weekthirteen;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.io.*;
import java.util.ArrayList;

public class FlashcardApp extends Application {
    String filename = "cards.txt";
    int currentIndex = 0;
    @Override
    public void start(Stage stage) throws Exception {
        File cards = new File("cards.txt");
        BufferedReader br = new BufferedReader(new FileReader(filename));
        ArrayList<String> questions = new ArrayList<>();
        ArrayList<String> answers = new ArrayList<>();

        Label indexLabel = new Label("");
        Label questionLabel = new Label("");
        questionLabel.setFont(Font.font("", FontWeight.BOLD, 15));
        questionLabel.setAlignment(Pos.CENTER);
        questionLabel.setWrapText(true);
        questionLabel.setMaxWidth(200);
        questionLabel.setStyle("-fx-text-fill: #0202fa");

        Button flipButton = new Button("^| Flip |^");
        Button previousButton = new Button("<-- Previous");
        Button nextButton = new Button("Next -->");

        HBox buttonHbox = new HBox(previousButton, flipButton, nextButton);
        buttonHbox.setSpacing(20);

        VBox root = new VBox(indexLabel, questionLabel, buttonHbox);
        root.setFillWidth(false);
        root.setAlignment(Pos.CENTER);

        boolean isEmpty = true;
            String line;
            while ((line = br.readLine()) != null) {
                isEmpty = false;
                String[] data = line.split("\\|");
                questions.add(data[0]);
                answers.add(data[1]);
            }
            if (isEmpty) questionLabel.setText("No cards found. Add cards to cards.txt and restart.");
            questionLabel.setText(questions.get(currentIndex));
            indexLabel.setText(String.valueOf(currentIndex + 1) + " / " + String.valueOf(questions.size()));

            flipButton.setOnAction(e -> {
                if (questionLabel.getText().equals(questions.get(currentIndex))) {
                    questionLabel.setText(answers.get(currentIndex));
                    questionLabel.setStyle("-fx-text-fill: #00ff00");
                }
                else if (questionLabel.getText().equals(answers.get(currentIndex))) {
                    questionLabel.setText(questions.get(currentIndex));
                    questionLabel.setStyle("-fx-text-fill: #0202fa");
                }
            });
            previousButton.setOnAction(e -> {
                if (!(currentIndex == 0)) {
                    currentIndex--;
                    questionLabel.setText(questions.get(currentIndex));
                    indexLabel.setText(String.valueOf(currentIndex) + " / " + String.valueOf(questions.size()));
                }
            });
            nextButton.setOnAction(e -> {
                if (currentIndex != questions.size() - 1) {
                    currentIndex++;
                    questionLabel.setText(questions.get(currentIndex));
                    indexLabel.setText(String.valueOf(currentIndex + 1) + " / " + String.valueOf(questions.size()));
                }
            });

        Scene scene = new Scene(root, 480, 300);

        stage.setTitle("Flash Cards");
        stage.setScene(scene);
        stage.show();
    }
}
