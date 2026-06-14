package application;

import javax.swing.JOptionPane;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;


public class HECforTheDayController {

    @FXML
    private TextField calories_daily_input;

    @FXML
    private Button daily_HEC_enter_btn;

    @FXML
    private TextField exercise_daily_input;

    @FXML
    private TextField sleep_daily_input;

    String recommendedCalories, recommendedExercise, recommendedSleep;
    
    //Actual HEC input page
    @FXML
    void goShortComingNoticePage(ActionEvent event) {
    	// Validate input fields
        if (!areAllFieldsNumeric()) {
            showErrorDialog("Please enter valid numerical values for calories intake, exercise duration, and hours of sleep.");
            return;
        }
        
    	try {
    		daily_HEC_enter_btn.getScene().getWindow().hide();
        	
            // Load the FXML and get the controller
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ShortComingNotice.fxml"));
            Parent root = loader.load();
            
            ShortComingNoticeController ShortComingNoticeController = loader.getController();
            
            System.out.println(handleCaloriesDifference());
        	System.out.println(handleExerciseDifference());
        	System.out.println(handleSleepDifference());
            
        	// Get the value from caloriesLabel
            double caloriesDifference = handleCaloriesDifference();
            double exerciseDifference = handleExerciseDifference();
            double sleepDifference = handleSleepDifference();
            ShortComingNoticeController.setCaloriesDifference(caloriesDifference);
            ShortComingNoticeController.setExerciseDifference(exerciseDifference);
            ShortComingNoticeController.setSleepDifference(sleepDifference);
        	       	
        	Scene scene = new Scene(root);
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.setTitle("Shortcoming Notice Page");
            stage.show();
            
            
            

            String caloriesInput = calories_daily_input.getText();
            String exerciseInput = exercise_daily_input.getText();
            String sleepInput = sleep_daily_input.getText();
            // Store the inputs in the database
            int userId = Session.getLoggedInUserID();
            storeInputsInDatabase(caloriesInput, exerciseInput, sleepInput, userId);
            
    	} catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    // Method to check if all input fields are numeric
    private boolean areAllFieldsNumeric() {
        return isNumeric(calories_daily_input.getText())
                && isNumeric(exercise_daily_input.getText())
                && isNumeric(sleep_daily_input.getText());
    }
    
    // Method to check if a string is numeric
    private boolean isNumeric(String str) {
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // Method to show an error message using JOptionPane
    private void showErrorDialog(String message) {
        JOptionPane.showMessageDialog(null, message, "Personal Wellness Assistance Message", JOptionPane.ERROR_MESSAGE);
    }
    
    private void storeInputsInDatabase(String caloriesInput, String exerciseInput, String sleepInput, int userId) throws SQLException {
        // Get the current date and time
        LocalDateTime currentDateTime = LocalDateTime.now();

        // Set up the database connection
        String url = "jdbc:mysql://localhost/oop";
        String username = "root";
        String password = "";

        Connection connection = DriverManager.getConnection(url, username, password);

        // Prepare the SQL statement to insert data into the table
        String insertQuery = "INSERT INTO daily_input (calories, exercise, sleep, entry_datetime, userID) VALUES (?, ?, ?, ?, ?)";

        PreparedStatement preparedStatement = connection.prepareStatement(insertQuery);
        preparedStatement.setString(1, caloriesInput);
        preparedStatement.setString(2, exerciseInput);
        preparedStatement.setString(3, sleepInput);
        preparedStatement.setTimestamp(4, Timestamp.valueOf(currentDateTime));
        preparedStatement.setInt(5, userId);

        // Execute the insert query
        preparedStatement.executeUpdate();

        // Close the database connection
        preparedStatement.close();
        connection.close();

        // Show a message indicating successful data entry (optional)
        //JOptionPane.showMessageDialog(null, "Data saved successfully!");
    }
    
    @FXML
    private double handleCaloriesDifference() {
        double recommendedCaloriesValue = Double.parseDouble(recommendedCalories);
        double userInputCaloriesValue = Double.parseDouble(calories_daily_input.getText());

        double caloriesDifference = recommendedCaloriesValue - userInputCaloriesValue;

		return caloriesDifference;
    }
    
    @FXML
    private double handleExerciseDifference() {
		double recommendedExerciseValue = Double.parseDouble(recommendedExercise);
        double userInputExerciseValue = Double.parseDouble(exercise_daily_input.getText());

        double exerciseDifference = recommendedExerciseValue - userInputExerciseValue;

		return exerciseDifference;
    }
    
    @FXML
    private double handleSleepDifference() {
        double recommendedSleepValue = Double.parseDouble(recommendedSleep);
        double userInputSleepValue = Double.parseDouble(sleep_daily_input.getText());

        double sleepDifference = recommendedSleepValue - userInputSleepValue;

		return sleepDifference;
    }
    
    // Method to set the calories value received from the previous controller
    public void setRecommendedCalories(String calories) {
    	//recommendedCalories = String.format("%.4f", calories);
    	// Extract the numerical value from the calories string
        String numericalCalories = calories.replaceAll("[^\\d.]", "");
        recommendedCalories = numericalCalories; // Simply set the value without formatting
    }
    
    public void setRecommendedExercise(String exercise) {
    	// Extract the numerical value from the exercise string
        String numericalExercise= exercise.replaceAll("[^\\d.]", "");
        recommendedExercise = numericalExercise; // Simply set the value without formatting
    }
    
    public void setRecommendedSleep(String sleep) {
    	// Extract the numerical value from the sleep string
        String numericalSleep = sleep.replaceAll("[^\\d.]", "");
        recommendedSleep = numericalSleep; // Simply set the value without formatting
    }
}