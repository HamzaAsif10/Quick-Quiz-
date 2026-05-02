package quiz.app;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Welcome_screen extends Application {
	
	@Override
	public void start(Stage primaryStage) {
		
		// for Logo Image
		ImageView logo = new ImageView(new Image(getClass().getResource("logo.png").toExternalForm()));
		logo.setFitWidth(200); 
		logo.setPreserveRatio(true);
		
		// for Welcome Text
		Text welcomeText = new Text("Welcome to Quick Quiz");
		welcomeText.setFont(Font.font("Arial", FontWeight.BOLD, 36));
		welcomeText.setUnderline(true);
		welcomeText.setFill(Color.BLACK);
		welcomeText.setTextAlignment(TextAlignment.CENTER);
		
		// for Short Description
		Text description = new Text("Test your knowledge and challenge yourself!");
		description.setFont(Font.font("Arial", 18));
		description.setFill(Color.BLACK);
		description.setTextAlignment(TextAlignment.CENTER);
		
		// Login Button
		Button loginBtn = new Button("Login");
		loginBtn.setFont(Font.font("Arial", FontWeight.BOLD, 16)); // Button font
		loginBtn.setStyle("-fx-background-color: #2DD4BF; -fx-text-fill: white; -fx-padding: 10px 20px; -fx-cursor: hand;");
		
		// for redirect to login page 
		loginBtn.setOnAction( event ->{
			Login loginPage = new Login();
			loginPage.showLoginScreen(primaryStage);
		});
		
		// for Layout
		VBox root = new VBox(20, logo, welcomeText, description, loginBtn); 
		root.setStyle("-fx-background-color: #E3F2FD; -fx-alignment: center; -fx-padding: 50px;");
		
		// Scene
		Scene scene = new Scene(root, 600, 500);
		
		// Stage
		primaryStage.setTitle("Quick Quiz App");
		primaryStage.setScene(scene);
		primaryStage.show();
	}

	public static void main(String[] args) {
		launch(args);
	}
}
