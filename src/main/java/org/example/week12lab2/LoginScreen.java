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

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class LoginScreen extends Application {
    WelcomeScreen welcomeScreen;
    RegisterScreen registerScreen;

    @Override
    public void start(Stage stage) throws Exception {
        File database = new File("users.txt");

        Label usernameLabel = new Label("Username: ");
        Label passwordLabel = new Label("Password: ");
        Label errorLabel = new Label();

        TextField loginField = new TextField();
        TextField passwordField = new TextField();

        VBox labelVbox = new VBox(usernameLabel, passwordLabel);
        labelVbox.setSpacing(14);
        VBox fieldVbox = new VBox(loginField, passwordField);
        fieldVbox.setSpacing(9);

        HBox loginHbox = new HBox(labelVbox, fieldVbox);
        loginHbox.setPadding(new Insets(8));

        Button loginButton = new Button("Log in");
        Button registerButton = new Button("Register");

        HBox buttonHbox = new HBox(loginButton, registerButton);
        buttonHbox.setSpacing(10);

        VBox rootVbox = new VBox(10, loginHbox, buttonHbox, errorLabel);
        rootVbox.setFillWidth(false);
        rootVbox.setPadding(new Insets(10));
        rootVbox.setAlignment(Pos.CENTER);

        StackPane root = new StackPane(rootVbox);
        StackPane.setAlignment(rootVbox, Pos.CENTER);

        loginButton.setOnAction(e -> {
            try {
                if (check(database, loginField.getText(), passwordField.getText()) && !loginField.getText().isEmpty() && !passwordField.getText().isEmpty()) {
                    CurrentData.username = loginField.getText();
                    welcomeScreen = new WelcomeScreen();
                    welcomeScreen.start(stage);
                }
                else {
                    errorLabel.setText("Incorrect username or password!");
                }
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }
        });

        registerButton.setOnAction(e -> {
            registerScreen = new RegisterScreen();
            try {
                registerScreen.start(stage);
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }
        });

        stage.setScene(new Scene(root, 800, 600));
        stage.setTitle("Login");
        stage.show();
    }
    public boolean check(File database, String username, String password) throws FileNotFoundException {
        boolean loginCheck = false;
        boolean passwordCheck = false;
        Scanner scanner = new Scanner(database);
        try {
            while (scanner.hasNext()) {
                String usernameData = scanner.next();
                if (usernameData.equals(username)) {
                    loginCheck = true;
                    break;
                }
            }
            while (scanner.hasNext()) {
                String passwordData = scanner.next();
                if (passwordData.equals(password)) {
                    passwordCheck = true;
                    break;
                }
            }
            return loginCheck && passwordCheck;
        } catch(Exception e) {
            throw new RuntimeException(e);
        }
    }
}