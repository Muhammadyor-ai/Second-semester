package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AuthorsManager extends Application {

    final TableView<Author> tableView = new TableView<>();
    final TextField firstNameField = new TextField();
    final TextField lastNameField = new TextField();

    @Override
    public void start(Stage stage) {
        TableColumn<Author, Integer> idColumn = new TableColumn<>("AuthorID");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("authorID"));

        TableColumn<Author, String> firstNameColumn = new TableColumn<>("FirstName");
        firstNameColumn.setCellValueFactory(new PropertyValueFactory<>("firstName"));

        TableColumn<Author, String> lastNameColumn = new TableColumn<>("LastName");
        lastNameColumn.setCellValueFactory(new PropertyValueFactory<>("lastName"));

        tableView.getColumns().addAll(idColumn, firstNameColumn, lastNameColumn);

        firstNameField.setPromptText("FirstName");
        lastNameField.setPromptText("LastName");

        Button addButton = new Button("Add");
        Button updateButton = new Button("Update");
        Button deleteButton = new Button("Delete");

        addButton.setOnAction(e -> addAuthor());
        updateButton.setOnAction(e -> updateAuthor());
        deleteButton.setOnAction(e -> deleteAuthor());

        tableView.getSelectionModel().selectedItemProperty().addListener((obs, oldAuthor, author) -> {
            if (author != null) {
                firstNameField.setText(author.getFirstName());
                lastNameField.setText(author.getLastName());
            }
        });

        HBox controls = new HBox(10, firstNameField, lastNameField, addButton, updateButton, deleteButton);
        VBox root = new VBox(10, tableView, controls);
        root.setPadding(new Insets(15));

        loadAuthors();

        stage.setTitle("Authors Manager");
        stage.setScene(new Scene(root, 550, 400));
        stage.show();
    }
    public void loadAuthors() {
        List<Author> list = new ArrayList<>();
        String sql = "SELECT * FROM Authors";

        try (Connection connection = DatabaseUtil.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                list.add(new Author(
                        resultSet.getInt("AuthorID"),
                        resultSet.getString("FirstName"),
                        resultSet.getString("LastName")
                ));
            }

            tableView.getItems().setAll(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public  void addAuthor() {
        String sql = "INSERT INTO Authors (FirstName, LastName) VALUES (?, ?)";

        try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, firstNameField.getText());
            statement.setString(2, lastNameField.getText());
            statement.executeUpdate();

            clearFields();
            loadAuthors();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public  void updateAuthor() {
        Author author = tableView.getSelectionModel().getSelectedItem();
        if (author == null) return;

        String sql = "UPDATE Authors SET FirstName=?, LastName=? WHERE AuthorID=?";

        try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, firstNameField.getText());
            statement.setString(2, lastNameField.getText());
            statement.setInt(3, author.getAuthorID());
            statement.executeUpdate();

            clearFields();
            loadAuthors();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteAuthor() {
        Author author = tableView.getSelectionModel().getSelectedItem();
        if (author == null) return;

        String sql = "DELETE FROM Authors WHERE AuthorID=?";

        try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, author.getAuthorID());
            statement.executeUpdate();

            clearFields();
            loadAuthors();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void clearFields() {
        firstNameField.clear();
        lastNameField.clear();
        tableView.getSelectionModel().clearSelection();
    }
}