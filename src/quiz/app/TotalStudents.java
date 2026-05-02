package quiz.app;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

public class TotalStudents {

    public void showStudents(Stage primaryStage, String username) {
        // Welcome Text
        Text welcomeText = new Text("Hello: " + username + "!");
        welcomeText.setFont(Font.font("Arial", FontWeight.BOLD, 30));
        welcomeText.setFill(Color.BLACK);

        // TableView to Display Student Data
        TableView<Object[]> tableView = new TableView<>();
        ObservableList<Object[]> studentData = FXCollections.observableArrayList();

        // Define Table Columns
        TableColumn<Object[], Integer> indexCol = new TableColumn<>("Index");
        indexCol.setCellValueFactory(data -> new SimpleIntegerProperty((Integer) data.getValue()[0]).asObject());
        
        TableColumn<Object[], Integer> userIdCol = new TableColumn<>("User ID");
        userIdCol.setCellValueFactory(data -> new SimpleIntegerProperty((Integer) data.getValue()[1]).asObject());
        
        TableColumn<Object[], String> usernameCol = new TableColumn<>("Username");
        usernameCol.setCellValueFactory(data -> new SimpleStringProperty((String) data.getValue()[2]));
        
        TableColumn<Object[], Integer> scoreCol = new TableColumn<>("Score");
        scoreCol.setCellValueFactory(data -> new SimpleIntegerProperty((Integer) data.getValue()[3]).asObject());
        
        TableColumn<Object[], String> quizDateCol = new TableColumn<>("Quiz Date");
        quizDateCol.setCellValueFactory(data -> new SimpleStringProperty((String) data.getValue()[4]));

        // Add Columns to TableView
        tableView.getColumns().addAll(indexCol, userIdCol, usernameCol, scoreCol, quizDateCol);

        // Fetch Data from Database
        try {
            Connection connection = DBConnection.getConnection();
            if (connection != null) {
                Statement statement = connection.createStatement();
                String query = "SELECT user_id, username, score, quiz_date FROM quiz_results";
                ResultSet resultSet = statement.executeQuery(query);

                int index = 1; 
                while (resultSet.next()) {
                    try {
                        
                        int userId = resultSet.getInt("user_id");
                        int score = resultSet.getInt("score");

                        String name = resultSet.getString("username");
                        String quizDate = resultSet.getString("quiz_date");

                        // Add data to the table
                        studentData.add(new Object[]{index, userId, name, score, quizDate});
                        index++;
                    } catch (Exception e) {
                        System.out.println("Invalid data encountered: " + e.getMessage());
                    }
                }

                tableView.setItems(studentData);
                resultSet.close();
                statement.close();
                connection.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Layout
        VBox root = new VBox(15, welcomeText, tableView);
        root.setStyle("-fx-background-color: #E3F2FD; -fx-alignment: center; -fx-padding: 30px;");

        Scene scene = new Scene(root, 600, 500);
        primaryStage.setTitle("All Students");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
