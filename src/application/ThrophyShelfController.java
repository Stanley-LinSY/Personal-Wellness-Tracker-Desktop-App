package application;

import java.util.List;
import java.util.ArrayList;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

public class ThrophyShelfController {
	@FXML
    private ImageView badge1;

    @FXML
    private ImageView badge2;

    @FXML
    private ImageView badge3;

    @FXML
    private ImageView badge4;

    @FXML
    private ImageView badge5;

    @FXML
    private ImageView badge6;

    @FXML
    private ImageView badge7;

    @FXML
    private ImageView badge8;

    @FXML
    private ImageView badge9;
    
    @FXML
    private ImageView badge10;

    @FXML
    private ImageView badge11;

    @FXML
    private ImageView badge12;
    
    @FXML
    private Button past_data_btn;

    @FXML
    private Button throphy_shelf_tmr_btn;
    
	@FXML
	private List<ImageView> badges = new ArrayList<>();

	private int badge;
	
	@FXML
	void initialize() {
	    // Add all badges to the list
	    badges.add(badge1);
	    badges.add(badge2);
	    badges.add(badge3);
	    badges.add(badge4);
	    badges.add(badge5);
	    badges.add(badge6);
	    badges.add(badge7);
	    badges.add(badge8);
	    badges.add(badge9);
	    badges.add(badge10);
	    badges.add(badge11);
	    badges.add(badge12);

	    // Query the number of badges for the user on page initialization
	    badge =  getBadgeCountForCurrentUser();
	    System.out.println(badge);
	    
	    // Show the badges based on the badge count
	    showBadges();
	}

	private void showBadges() {
	    // Hide all badges initially
	    for (ImageView badge : badges) {
	        badge.setVisible(false);
	    }

	    // Show the badges based on the badge count
	    for (int i = 0; i < badge && i < badges.size(); i++) {
	        badges.get(i).setVisible(true);
	    }
	}
    
    // Method to get the badge count for the current user from the database
    private int getBadgeCountForCurrentUser() {
    	DatabaseHandler databaseHandler = new DatabaseHandler();
    	return databaseHandler.getBadgeCountForCurrentUser();
    }

    
    @FXML
    public void goCloseProgramButton(ActionEvent event) {
        try {
        	// Call Platform.exit() to terminate the JavaFX application
            Platform.exit();	
        } catch (Exception e) {
            e.printStackTrace();
        }
	}
    
    @FXML
    public void goPastWeekRecordPage(ActionEvent event) {
    	try {
    		past_data_btn.getScene().getWindow().hide();
            // Load the FXML and get the controller
            FXMLLoader loader = new FXMLLoader(getClass().getResource("PastWeekRecord.fxml"));
            Parent root = loader.load();
            //PastWeekRecordController PastWeekRecordController = loader.getController();

            Scene scene = new Scene(root);
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.setTitle("Past week health record Page");
            stage.show();		
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
