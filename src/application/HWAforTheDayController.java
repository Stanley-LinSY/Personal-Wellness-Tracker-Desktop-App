package application;

import javax.swing.JOptionPane;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class HWAforTheDayController {
	private ObservableList<String> activityLevelList =
			FXCollections.observableArrayList(
					"1. Sedentary (little or no exercise)", "2. Lightly active (light exercise/sports 1-3 days/week)",
					"3. Moderately active (moderate exercise/sports 3-5 days/week)", "4. Very active (hard exercise/sports 6-7 days a week)",
							 "5. Extra active (very hard exercise, physical job, or training twice a day)");
	
	@FXML
    private ComboBox<?> comboActivityLevel;
	
    @FXML
    private Button daily_HWA_enter_btn;

    @FXML
    private TextField height_daily_input;

    @FXML
    private TextField weight_daily_input;
    
    @FXML
    private Button calculate_btn;

    private int userID;
    private HECCalculator hecCalculator;
    private DatabaseHandler databaseHandler;
	
    public void initialize() {
    	comboActivityLevel.setItems((ObservableList)activityLevelList);
    	//comboActivitLevel.getSelectionModel().select(0);
    	databaseHandler = new DatabaseHandler();
        userID = Session.getLoggedInUserID();
        int age = databaseHandler.getAge(userID);
        String gender = databaseHandler.getGender(userID);
        hecCalculator = new HECCalculator(age, gender);
	}
    
    @FXML
    private double handleCalculateSleep() {
        double sleep = hecCalculator.calculateSleepHours();
        // System.out.println(sleep);
        return sleep;
    }

    @FXML
    private double handleCalculateBMR() {
        double weight = Double.parseDouble(weight_daily_input.getText());
        double height = Double.parseDouble(height_daily_input.getText());

        double bmr = hecCalculator.calculateBMR(weight, height);
        return bmr;
    }
    
    @FXML
    private double handleCalculateRecommendedExerciseDuration() {
        int activityLevel = Integer.parseInt(((String) comboActivityLevel.getValue()).substring(0, 1));
        double bmr = handleCalculateBMR();
        double tdee = hecCalculator.calculateCalories(activityLevel, bmr);
        double exerciseDuration = hecCalculator.calculateRecommendedExerciseDuration(tdee, activityLevel);
        return exerciseDuration;
    }
    
    @FXML
    private double handleCalculateCalories() {
        double bmr = handleCalculateBMR();
        int activityLevel = Integer.parseInt(((String) comboActivityLevel.getValue()).substring(0, 1));
        double calories = hecCalculator.calculateCalories(activityLevel, bmr);
        // caloriesResultLabel.setText("Estimated Daily Caloric Intake: " + String.format("%.4f", calories) + " calories");
        return calories;
    }

    private boolean validateHWinput() {
        String weightInput = weight_daily_input.getText().trim();
        String heightInput = height_daily_input.getText().trim();

        if (weightInput.isEmpty() || heightInput.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please enter the weight and/or height for the day.",
                    "Personal Wellness Assistance Message", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // Check if weight and height inputs are valid numeric values
        try {
            double weight = Double.parseDouble(weightInput);
            double height = Double.parseDouble(heightInput);

            // You can also add additional checks to ensure weight and height are reasonable values, e.g., greater than 0.
            if (weight <= 0 || height <= 0) {
                JOptionPane.showMessageDialog(null, "Please enter valid weight and height values.",
                        "Personal Wellness Assistance Message", JOptionPane.ERROR_MESSAGE);
                return false;
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Please enter numerical digits for weight and height.",
                    "Personal Wellness Assistance Message", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        return true;
    }

    
    @FXML
    public void goHECoptimalGuidePage(ActionEvent event) {
    	// Check if weight and height are provided
        if (!validateHWinput()) {
            // If the input is invalid, return and don't proceed to the next page
            return;
        }
        
        try {
            String selectedActivityLevel = (String) comboActivityLevel.getSelectionModel().getSelectedItem();

            if (selectedActivityLevel == null) {
                // If no activity level is selected, show an error message and return to the same page
                JOptionPane.showMessageDialog(null, "Please select an activity level.",
                        "Personal Wellness Assistance Message", JOptionPane.ERROR_MESSAGE);
            } else {
            	double calories = handleCalculateCalories();
                double exercise = handleCalculateRecommendedExerciseDuration();
                double sleep = handleCalculateSleep();
                
                // Load the FXML and get the controller
                FXMLLoader loader = new FXMLLoader(getClass().getResource("HECoptimalGuide.fxml"));
                Parent root = loader.load();
                HECoptimalGuideController HECoptimalGuideController = loader.getController();

                //Pass the calculated calories to the next controller
                HECoptimalGuideController.setCalories(calories);
                HECoptimalGuideController.setExercise(exercise);
                HECoptimalGuideController.setSleep(sleep);

                Scene scene = new Scene(root);
                Stage stage = new Stage();
                stage.setScene(scene);
                stage.setTitle("Optimal Guide");
                stage.show();

                // Close the current window
                daily_HWA_enter_btn.getScene().getWindow().hide();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
