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
import java.util.ArrayList;
import java.util.List;

public class TitlesBrowser extends Application {

    private final TableView<AuthorBook> tableView = new TableView<>();
    private final TextField searchField = new TextField();

    @Override
    public void start(Stage stage) {
        TableColumn<AuthorBook, String> firstNameColumn = new TableColumn<>("First Name");
        firstNameColumn.setCellValueFactory(new PropertyValueFactory<>("firstName"));

        TableColumn<AuthorBook, String> lastNameColumn = new TableColumn<>("Last Name");
        lastNameColumn.setCellValueFactory(new PropertyValueFactory<>("lastName"));

        TableColumn<AuthorBook, String> isbnColumn = new TableColumn<>("ISBN");
        isbnColumn.setCellValueFactory(new PropertyValueFactory<>("isbn"));

        TableColumn<AuthorBook, String> titleColumn = new TableColumn<>("Title");
        titleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));
        titleColumn.setPrefWidth(230);

        tableView.getColumns().addAll(firstNameColumn, lastNameColumn, isbnColumn, titleColumn);

        searchField.setPromptText("Last-name prefix");

        Button searchButton = new Button("Search");
        searchButton.setOnAction(e -> {
            String prefix = searchField.getText().trim();
            if (prefix.isEmpty()) {
                loadData("%");
            } else {
                loadData(prefix + "%");
            }
        });

        HBox controls = new HBox(10, searchField, searchButton);
        VBox root = new VBox(10, controls, tableView);
        root.setPadding(new Insets(15));

        loadData("%");

        stage.setTitle("Titles Browser");
        stage.setScene(new Scene(root, 640, 400));
        stage.show();
    }

    private void loadData(String pattern) {
        String sql = """
                SELECT a.FirstName, a.LastName, t.ISBN, t.Title
                FROM Authors a
                INNER JOIN AuthorISBN ai
                ON a.AuthorID = ai.AuthorID
                INNER JOIN Titles t
                ON ai.ISBN = t.ISBN
                WHERE a.LastName LIKE ?
                ORDER BY a.LastName, a.FirstName
                """;

        List<AuthorBook> list = new ArrayList<>();

        try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, pattern);

            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    list.add(new AuthorBook(
                            resultSet.getString("FirstName"),
                            resultSet.getString("LastName"),
                            resultSet.getString("ISBN"),
                            resultSet.getString("Title")
                    ));
                }
            }

            tableView.getItems().setAll(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}