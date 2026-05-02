package quiz.app;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Login {
    
    public void showLoginScreen(Stage primaryStage) {
    	
    	
        // Main Heading
        Label heading = new Label("User Login");
        heading.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        heading.setTextFill(Color.BLACK);
        
        // Username Label and TextField
        Label usernameLabel = new Label("Username:");
        usernameLabel.setFont(Font.font("Arial", 16));
        TextField usernameField = new TextField();
        usernameField.setPromptText("Enter your username");

        usernameField.textProperty().addListener((observable, oldValue, newValue) -> 
        {
        	if(!newValue.matches("[a-zA-Z]*") || newValue.length() > 7)
        	{
        		usernameField.setText(oldValue);
        	}
        });
      
        
        // Registration ID Label and TextField
        Label regIdLabel = new Label("Registration ID:");
        regIdLabel.setFont(Font.font("Arial", 16));
        TextField regIdField = new TextField();
        regIdField.setPromptText("Enter your Registration ID");
        
        // I define condition here if user type reg id greater then 7 then it cant be typeable
        regIdField.textProperty().addListener((observable, oldValue, newValue) -> 
        {
        	if(newValue.length() > 7)
        	{
        		regIdField.setText(oldValue);
        	}
        });
        
        
        // Next Button
        Button nextButton = new Button("Next");
        nextButton.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        nextButton.setStyle(
            "-fx-background-color: #2DD4BF; " +
            "-fx-text-fill: white; " +
            "-fx-padding: 10px 20px; " +
            "-fx-cursor: hand;"
        );
        
        nextButton.setDisable(true); // Initially disabled
        
        // Enable button only when both fields are filled
        usernameField.textProperty().addListener((observable, oldValue, newValue) -> {
            nextButton.setDisable(usernameField.getText().isEmpty() || regIdField.getText().isEmpty());
        });
        
        regIdField.textProperty().addListener((observable, oldValue, newValue) -> {
            nextButton.setDisable(usernameField.getText().isEmpty() || regIdField.getText().isEmpty());
        });
        
        // Button Hover Effect
        nextButton.setOnMouseEntered(e -> nextButton.setStyle(
            "-fx-background-color: #25BFA6; " +
            "-fx-text-fill: white; " +
            "-fx-padding: 10px 20px; " +
            "-fx-cursor: hand;"
        ));
        

        // button go to instruction Page
        nextButton.setOnAction(e -> {
	        if(usernameField.getText().equals("admin") && regIdField.getText().equals("123"))
	        {
	        	TotalStudents totalStudents = new TotalStudents();
	        	totalStudents.showStudents(primaryStage,usernameField.getText());
	        }
	        else
	        {
	        	Instruction instructionPage = new Instruction();
	        	instructionPage.showInstructionPage(primaryStage, usernameField.getText(), regIdField.getText());

	        }
        });
        
 
        // Layout
        VBox root = new VBox(15, heading, usernameLabel, usernameField, regIdLabel, regIdField, nextButton);
        root.setStyle("-fx-background-color: #E3F2FD; -fx-alignment: center; -fx-padding: 30px;");
        
        Scene scene = new Scene(root, 600, 500);
        primaryStage.setTitle("Login Page");
        primaryStage.setScene(scene);
        primaryStage.show();
        
    }
}
