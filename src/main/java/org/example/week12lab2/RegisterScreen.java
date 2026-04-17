package org.example.week12lab2;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.*;
import java.util.Scanner;

public class RegisterScreen extends Application {
    LoginScreen loginScreen;
    File database = new File("users.txt");
    @Override
    public void start(Stage stage) throws Exception {

        Label usernameLabel = new Label("Username: ");
        Label passwordLabel = new Label("Password: ");
        Label emailLabel = new Label("Email: ");
        Label confirmLabel = new Label("Confirm: ");
        Label errorLabel = new Label();

        TextField usernameField = new TextField();
        TextField passwordField = new TextField();
        TextField confirmField = new TextField();
        TextField emailField = new TextField();

        VBox labelVbox = new VBox(10, usernameLabel, emailLabel, passwordLabel, confirmLabel);
        labelVbox.setSpacing(15);
        labelVbox.setPadding(new Insets(8, 0, 0, 0));
        VBox fieldVbox = new VBox(10, usernameField, emailField, passwordField, confirmField);

        HBox registerHbox = new HBox(10, labelVbox, fieldVbox);

        Button registerButton = new Button("Register");

        VBox rootVbox = new VBox(10, registerHbox, registerButton, errorLabel);
        rootVbox.setFillWidth(false);
        rootVbox.setAlignment(Pos.CENTER);

        StackPane root = new StackPane(rootVbox);
        root.setAlignment(Pos.CENTER);

        registerButton.setOnAction(e -> {
            if (usernameField.getText().isEmpty()) {
                errorLabel.setText("Enter your username!");
            }else if (passwordField.getText().isEmpty()) {
                errorLabel.setText("Enter your password!");
            }else if (emailField.getText().isEmpty()) {
                errorLabel.setText("Enter your email!");
            }
            else if (confirmField.getText().isEmpty()) {
                errorLabel.setText("Confirm your password!");
                confirmField.clear();
            }else {
                String username = usernameField.getText();
                String password = passwordField.getText();
                String confirm = confirmField.getText();
                String email = emailField.getText();
                if (!confirm.equals(password)) {
                    errorLabel.setText("Confirm your password properly!");
                    return;
                }
                try {
                    if (save(username, password, email)) {
                        loginScreen = new LoginScreen();
                        try {
                            loginScreen.start(stage);
                        } catch (Exception ex) {
                            throw new RuntimeException(ex);
                        }
                    }else {errorLabel.setText("This user is already exists!");}
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });

        stage.setTitle("Registration");
        stage.setScene(new Scene(root, 800, 600));
        stage.show();
    }
    public boolean save(String username, String password, String email) throws IOException {
        boolean usernameCheck = false;
        boolean emailCheck = false;
        FileWriter writer = new FileWriter("users.txt", true);

        Scanner scanner = new Scanner(database);
        try {
            while (scanner.hasNext()) {
                String usernameData = scanner.next();
                if (usernameData.equals(username)) {
                    usernameCheck = true;
                    break;
                }
            }
            while (scanner.hasNext()) {
                String emailData = scanner.next();
                if (emailData.equals(email)) {
                    emailCheck = true;
                    break;
                }
            }
        } catch(Exception e) {
            throw new RuntimeException(e);
        }

        if (!(usernameCheck && emailCheck)){
            writer.write(username + " | " + password + " | " + email);
            writer.close();
            return true;
        } else return false;
    }
}