package quiz.app;

import javafx.scene.control.RadioButton; // For creating multiple-choice options
import javafx.scene.control.ToggleGroup; // Group radio buttons to allow single selection
import javafx.scene.text.Font; // Set font style for text
import javafx.scene.text.FontWeight; // Set font weight (bold, normal)
import javafx.stage.Stage; // Represent window stage

public class OOPQuiz extends Quiz {
    // Array of questions with options and correct answer index
    private final String[][] questions = {
        {"What is Encapsulation?", "Hiding data", "Inheritance", "Polymorphism", "Abstraction", "1"},
        {"What is Inheritance?", "Using parent class", "Hiding data", "Polymorphism", "None", "1"},
        {"What is Polymorphism?", "Hiding data", "Many forms", "One form", "Abstraction", "2"},
        {"What is Abstraction?", "Details hidden", "Inheritance", "One form", "Polymorphism", "1"},
        {"What is OOP?", "Programming style", "Framework", "Pattern", "None", "1"}
    };

    @Override
    protected void loadQuestion() {
        // Check if there are more questions to display
        if (questionIndex < questions.length) {
            // Display the current question with its index
            questionLabel.setText((questionIndex + 1) + ". " + questions[questionIndex][0]);

            // Clear previous question options from the UI
            optionsBox.getChildren().clear();
            
            // Group radio buttons to ensure only one option can be selected at a time
            ToggleGroup group = new ToggleGroup();
            nextButton.setDisable(true); // Disable Next button until an option is selected

            // Loop through the options and display them as RadioButtons
            for (int i = 1; i <= 4; i++) {
                RadioButton option = new RadioButton(questions[questionIndex][i]); // Create a radio button for each option
                option.setToggleGroup(group); // Add option to ToggleGroup
                option.setFont(Font.font("Arial", FontWeight.NORMAL, 16)); // Set font style and size
                option.setOnAction(e -> nextButton.setDisable(false)); // Enable Next button on selection
                optionsBox.getChildren().add(option); // Add option to the UI container
            }

            // Handle Next button click event
            nextButton.setOnAction(e -> {
                RadioButton selected = (RadioButton) group.getSelectedToggle(); // Get selected option
                if (selected != null && selected.getText().equals(questions[questionIndex][Integer.parseInt(questions[questionIndex][5])])) {
                    score++; // Increase score if the selected answer is correct
                }
                loadNextQuestion((Stage) nextButton.getScene().getWindow()); // Load the next question
            });

            // Handle Submit button click event
            submitButton.setOnAction(e -> {
                RadioButton selected = (RadioButton) group.getSelectedToggle(); // Get selected option
                if (selected != null && selected.getText().equals(questions[questionIndex][Integer.parseInt(questions[questionIndex][5])])) {
                    score++; // Increase score if the selected answer is correct
                }
                showResults((Stage) submitButton.getScene().getWindow()); // Display the final results
            });
        }
    }
}
