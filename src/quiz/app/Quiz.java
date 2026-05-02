package quiz.app;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.*;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public abstract class Quiz {
	
	
    protected Label timerLabel;
    protected Label questionLabel;
    protected VBox optionsBox;
    protected Button nextButton;
    protected Button submitButton;
    protected int questionIndex = 0;
    protected int score = 0;
    protected int timeLeft = 300; // 5 minutes timer
    private Timeline timeline;
    protected String username; 
    protected String regIdField; 

    // Database Method - Save Quiz Results
    protected void saveResultsToDatabase(String userId, String username, int score) {
        try (Connection connection = DBConnection.getConnection()) {
            String query = "INSERT INTO quiz_results (user_id, username, score) VALUES (?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, userId);
            preparedStatement.setString(2, username);
            preparedStatement.setInt(3, score);

            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Results saved successfully!");
            } else {
                System.out.println("Failed to save results.");
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    // Show Quiz Method
    public void showQuiz(Stage primaryStage, String username, String regIdField) {
        this.username = username;
        this.regIdField = regIdField;

        timerLabel = new Label("Time Left: 5:00");
        timerLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));

        questionLabel = new Label();
        questionLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));

        optionsBox = new VBox(10);

        nextButton = new Button("Next Question");
        nextButton.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        nextButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        nextButton.setOnAction(e -> loadNextQuestion(primaryStage));

        submitButton = new Button("Submit");
        submitButton.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        submitButton.setStyle("-fx-background-color: #f44336; -fx-text-fill: white;");
        submitButton.setVisible(false);
        submitButton.setOnAction(e -> {
            timeline.stop();
            showResults(primaryStage);
        });

        VBox root = new VBox(20, timerLabel, questionLabel, optionsBox, nextButton, submitButton);
        root.setStyle("-fx-padding: 20px; -fx-alignment: center;");

        Scene scene = new Scene(root, 600, 500);
        primaryStage.setScene(scene);
        primaryStage.show();

        startTimer(primaryStage);
        loadQuestion();
    }

    // Timer Logic
    private void startTimer(Stage primaryStage) {
        timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            timeLeft--;
            int minutes = timeLeft / 60;
            int seconds = timeLeft % 60;
            timerLabel.setText(String.format("Time Left: %02d:%02d", minutes, seconds));

            if (timeLeft <= 0) {
                timeline.stop();
                showResults(primaryStage);
            }
        }));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }

    // Abstract Method for Loading Questions
    protected abstract void loadQuestion();

    // Load Next Question Logic
    protected void loadNextQuestion(Stage primaryStage) {
        questionIndex++;
        if (questionIndex >= 4) { // Last question
            nextButton.setVisible(false);
            submitButton.setVisible(true);
        }
        loadQuestion();
    }

    // Show Results
    protected void showResults(Stage primaryStage) {
        saveResultsToDatabase(regIdField, username, score);

        String message;
        if (score == 5) {
            message = "Excellent! You got all questions correct.";
        } else if (score >= 3) {
            message = "Good job! You passed with a good score.";
        } else {
            message = "Better luck next time. Keep practicing!";
        }

        Label resultLabel = new Label(
            "Quiz Completed!\n" +
            "Username: " + username + "\n" +
            "Your Score: " + score + "/5\n" +
            message
        );
        resultLabel.setFont(Font.font("Arial", 20));

        VBox resultRoot = new VBox(20, resultLabel);
        resultRoot.setStyle("-fx-alignment: center; -fx-padding: 50px;");

        Scene resultScene = new Scene(resultRoot, 600, 500);
        primaryStage.setScene(resultScene);
    }
}
