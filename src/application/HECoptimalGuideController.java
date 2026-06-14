package application;


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class HECoptimalGuideController extends LabelController {

    @FXML
    private Label caloriesLabel;
    
    @FXML
    private Label exerciseLabel;
    
    @FXML
    private Label sleepLabel;
    
    @FXML
    private Button daily_HEC_optimal_enter_btn;
    
    @FXML
    void goHECforTheDayPage(ActionEvent event) {
    	try {
    		daily_HEC_optimal_enter_btn.getScene().getWindow().hide();
        	
            // Load the FXML and get the controller
            FXMLLoader loader = new FXMLLoader(getClass().getResource("HECforTheDay.fxml"));
            Parent root = loader.load();
            
            HECforTheDayController HECforTheDayController = loader.getController();
            
            // Get the value from caloriesLabel
            String calories = caloriesLabel.getText();
            String exercise = exerciseLabel.getText();
            String sleep = sleepLabel.getText();
            HECforTheDayController.setRecommendedCalories(calories);
            HECforTheDayController.setRecommendedExercise(exercise);
            HECforTheDayController.setRecommendedSleep(sleep);
            //System.out.println(caloriesLabel);
            
            // Show the HECforTheDay page
            Scene scene = new Scene(root);
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.setTitle("Daily health tracker input page");
            stage.show();
    	} catch (Exception e) {
            e.printStackTrace();
        }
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
}
