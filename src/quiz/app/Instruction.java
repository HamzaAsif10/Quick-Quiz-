package quiz.app;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Instruction {
    public void showInstructionPage(Stage primaryStage, String username, String regIdField) {
    	
        try {
        	
            Text welcomeText = new Text("Hello: " + username + "!");
            welcomeText.setFont(Font.font("Arial", FontWeight.BOLD, 30));
            welcomeText.setFill(Color.BLACK);
            
            Text instText = new Text(
                "Instructions:\n\n" +
                "1. Timer is 5 minutes.\n" +
                "2. Select an option to proceed.\n" +
                "3. 4 options per question.\n" +
                "4. Score is shown at the end."
            );
            instText.setFont(Font.font("Arial", 20));
            instText.setFill(Color.DARKBLUE);
            instText.setWrappingWidth(500);
            
            Button startQuiz = new Button("Start Quiz");
            startQuiz.setFont(Font.font("Arial", FontWeight.BOLD, 20));
            startQuiz.setStyle(
                "-fx-background-color: #2DD4BF; " +
                "-fx-text-fill: white; " +
                "-fx-padding: 10px 20px; " +
                "-fx-cursor: hand;"
            );
            
            startQuiz.setOnAction(e -> {
                OOPQuiz quiz = new OOPQuiz();
                quiz.showQuiz(primaryStage, username,regIdField);
            });
        
            
            // Layout
            VBox root = new VBox(18, welcomeText, instText, startQuiz);
            root.setStyle("-fx-background-color: #E3F2FD; -fx-alignment: center; -fx-padding: 30px;");
            
            Scene scene = new Scene(root, 600, 500);
            primaryStage.setTitle("Instructions");
            primaryStage.setScene(scene);
            primaryStage.show();
            
        } catch (Exception e) {
        	
            System.out.println("Error loading instruction page: " + e.getMessage());
        }
    }
}
