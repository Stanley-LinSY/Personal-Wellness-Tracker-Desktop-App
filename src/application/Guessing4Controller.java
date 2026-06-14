package application;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class Guessing4Controller implements Guessing4ControllerInterface{
	@FXML
    private Button wow_btn;

	@Override
	public void setClickInfoWrapper(ClickInfoWrapper clickInfoWrapper) {
		// TODO Auto-generated method stub
		
	}
	
	//public Session session = new Session();

	@FXML
    public void goHWAforTheDayPage(ActionEvent event) {
        DatabaseHandler databaseHandler = new DatabaseHandler();
        try {
        	wow_btn.getScene().getWindow().hide();
            
			int userID = Session.getLoggedInUserID();
			boolean quizUpdated = databaseHandler.updateQuizTaken(userID);

	        if (quizUpdated) {
	        	FXMLLoader loader = new FXMLLoader(getClass().getResource("HWAforTheDay.fxml"));
	            Parent root = loader.load();
	            Scene scene = new Scene(root);
	            Stage stage = (Stage) wow_btn.getScene().getWindow();
	            stage.setScene(scene);
	            
	            stage.setTitle("Personal health attribute page");
				stage.show();	        
				} else {
	            System.out.println("Failed to update quiz_taken for userID: " + userID);
	        }
        } catch (Exception e) {
            e.printStackTrace();
        }
	}
}