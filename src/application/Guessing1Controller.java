package application;


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import javafx.scene.Scene;

public class Guessing1Controller {
	@FXML
    private Button start_quiz_btn;
	
	@FXML
    public void goGuessing2Page(ActionEvent event) {
        try {
        	start_quiz_btn.getScene().getWindow().hide();
        	
        	// Create the ClickInfo and ClickInfoWrapper
            ClickInfo sequence = new ClickInfo();
            ClickInfoWrapper wrapper = new ClickInfoWrapper(sequence);

            // Load the FXML and get the controller
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Guessing2.fxml"));
            Parent root = loader.load();
            Guessing2Controller guessing2Controller = loader.getController();

            // Set the ClickInfoWrapper to the controller
            guessing2Controller.setClickInfoWrapper(wrapper);

            // Show the Guessing2 page
            Scene scene = new Scene(root);
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.setTitle("Meat or Vegetables");
            stage.show();		
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
