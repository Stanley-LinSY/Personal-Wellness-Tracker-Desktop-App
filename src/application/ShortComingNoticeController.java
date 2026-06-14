package application;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

//similar to Optimal guide page
public class ShortComingNoticeController extends LabelController {

    @FXML
    private Label caloriesLabel;

    @FXML
    private Label exerciseLabel;

    @FXML
    private Label sleepLabel;
    
    @FXML
    private Button shortcoming_Roger_btn;
    
	@FXML
    public void goPastWeekRecordPage(ActionEvent event) {
		if (isAllLabelsMet()) {
	        // All labels show "Met", so go to the Achievement Page
	        try {
	        	shortcoming_Roger_btn.getScene().getWindow().hide();
	            // Load the FXML and get the controller
	            FXMLLoader loader = new FXMLLoader(getClass().getResource("AchievementNotice.fxml"));
	            Parent root = loader.load();
	            //PastWeekRecordController PastWeekRecordController = loader.getController();
	
	            Scene scene = new Scene(root);
	            Stage stage = new Stage();
	            stage.setScene(scene);
	            stage.setTitle("Achievement notice Page");
	            stage.show();		
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
		}
		else {
	        // Not all labels show "Met", so load the PastWeekRecord.fxml
			try {
	        	shortcoming_Roger_btn.getScene().getWindow().hide();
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
	
	private boolean isAllLabelsMet() {
        return caloriesLabel.getText().equals("Met")
                && exerciseLabel.getText().equals("Met")
                && sleepLabel.getText().equals("Met");
    }
	
	@Override
    protected Label getCaloriesLabel() {
        return caloriesLabel;
    }

    @Override
    protected Label getExerciseLabel() {
        return exerciseLabel;
    }

    @Override
    protected Label getSleepLabel() {
        return sleepLabel;
    }
    
	public void setCaloriesDifference(double calories) {
        LabelSetter.setLabelWithDifference(caloriesLabel, calories, " kcals");
    }

    public void setExerciseDifference(double exercise) {
        LabelSetter.setLabelWithDifference(exerciseLabel, exercise, " minutes");
    }

    public void setSleepDifference(double sleep) {
        LabelSetter.setLabelWithDifference(sleepLabel, sleep, " hours");
    }
}
