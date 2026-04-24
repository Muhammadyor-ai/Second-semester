package org.example.weekthirteen;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.nio.file.Files;

public class ContactBook extends Application {
    Stage stage;

    @Override
    public void start(Stage stage) {
        this.stage = stage;

        ListView<String> contactsList = new ListView<>();
        Label listErrorLabel = new Label("");
        listErrorLabel.setTextFill(Color.RED);

        Button addNewButton = new Button("Add New");
        Button deleteButton = new Button("Delete Selected");
        Button refreshButton = new Button("Refresh");

        HBox listButtons = new HBox(12, addNewButton, deleteButton, refreshButton);
        listButtons.setAlignment(Pos.CENTER);

        VBox root1 = new VBox(16, contactsList, listButtons, listErrorLabel);
        root1.setAlignment(Pos.CENTER);
        root1.setPadding(new Insets(20));

        Scene scene1 = new Scene(root1, 480, 380);

        Label nameLabel = new Label("Name:");
        Label phoneLabel = new Label("Phone:");
        Label emailLabel = new Label("Email:");
        Label addErrorLabel = new Label("");
        addErrorLabel.setTextFill(Color.RED);

        TextField nameField = new TextField();
        TextField phoneField = new TextField();
        TextField emailField = new TextField();

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setAlignment(Pos.CENTER);
        grid.add(nameLabel, 0, 0);
        grid.add(nameField, 1, 0);
        grid.add(phoneLabel, 0, 1);
        grid.add(phoneField, 1, 1);
        grid.add(emailLabel, 0, 2);
        grid.add(emailField, 1, 2);

        Button saveButton = new Button("Save");
        Button cancelButton = new Button("Cancel");

        HBox addButtons = new HBox(12, saveButton, cancelButton);
        addButtons.setAlignment(Pos.CENTER);

        VBox root2 = new VBox(16, grid, addButtons, addErrorLabel);
        root2.setAlignment(Pos.CENTER);
        root2.setPadding(new Insets(20));

        Scene scene2 = new Scene(root2, 480, 380);

        loadContacts(contactsList, listErrorLabel);

        addNewButton.setOnAction(e -> {
            addErrorLabel.setText("");
            nameField.clear();
            phoneField.clear();
            emailField.clear();
            this.stage.setScene(scene2);
        });

        refreshButton.setOnAction(e -> loadContacts(contactsList, listErrorLabel));

        deleteButton.setOnAction(e -> {
            int selectedIndex = contactsList.getSelectionModel().getSelectedIndex();

            if (selectedIndex == -1) {
                listErrorLabel.setText("Select a contact first.");
                return;
            }

            try {
                BufferedReader br = new BufferedReader(new FileReader("contacts.txt"));
                ArrayList<String> lines = new ArrayList<>();
                String line;

                while ((line = br.readLine()) != null) {
                    lines.add(line);
                }
                br.close();

                if (selectedIndex >= lines.size()) {
                    listErrorLabel.setText("Could not delete contact.");
                    return;
                }

                lines.remove(selectedIndex);

                BufferedWriter bw = new BufferedWriter(new FileWriter("contacts.txt"));
                for (int i = 0; i < lines.size(); i++) {
                    bw.write(lines.get(i));
                    if (i < lines.size() - 1) {
                        bw.newLine();
                    }
                }
                bw.close();

                listErrorLabel.setText("");
                loadContacts(contactsList, listErrorLabel);
            } catch (IOException ex) {
                listErrorLabel.setText("Could not delete contact.");
            }
        });

        saveButton.setOnAction(e -> {
            String name = nameField.getText().trim();
            String phone = phoneField.getText().trim();
            String email = emailField.getText().trim();

            if (name.isEmpty() || phone.isEmpty() || email.isEmpty()) {
                addErrorLabel.setText("All fields are required.");
                return;
            }

            try {
                File file = new File("contacts.txt");
                boolean needNewLine = false;
                if (file.exists() && file.length() > 0) {
                    String text = Files.readString(file.toPath());
                    if (!text.endsWith("\n") && !text.endsWith("\r")) {
                        needNewLine = true;
                    }
                }

                BufferedWriter bw = new BufferedWriter(new FileWriter(file, true));
                if (needNewLine) {
                    bw.newLine();
                }
                bw.write(name + "|" + phone + "|" + email);
                bw.newLine();
                bw.close();

                addErrorLabel.setText("");
                loadContacts(contactsList, listErrorLabel);
                this.stage.setScene(scene1);
            } catch (IOException ex) {
                addErrorLabel.setText("Could not save contact.");
            }
        });

        cancelButton.setOnAction(e -> this.stage.setScene(scene1));

        stage.setTitle("Contact Book");
        stage.setScene(scene1);
        stage.show();
    }

    public void loadContacts(ListView<String> contactsList, Label errorLabel) {
        contactsList.getItems().clear();
        errorLabel.setText("");

        try {
            BufferedReader br = new BufferedReader(new FileReader("contacts.txt"));
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split("\\|");
                if (data.length >= 3) {
                    contactsList.getItems().add(data[0] + " --- " + data[1] + " --- " + data[2]);
                }
            }

            br.close();
        } catch (IOException e) {
            errorLabel.setText("Could not read contacts.txt");
        }
    }
}
