package application;


import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDate;

public class PastWeekRecordController extends LabelGetter {

    @FXML
    private Label caloriesLabel1;

    @FXML
    private Label caloriesLabel2;

    @FXML
    private Label caloriesLabel3;

    @FXML
    private Label caloriesLabel4;

    @FXML
    private Label caloriesLabel5;

    @FXML
    private Label caloriesLabel6;

    @FXML
    private Label caloriesLabel7;

    @FXML
    private Label exerciseLabel1;

    @FXML
    private Label exerciseLabel2;

    @FXML
    private Label exerciseLabel3;

    @FXML
    private Label exerciseLabel4;

    @FXML
    private Label exerciseLabel5;

    @FXML
    private Label exerciseLabel6;

    @FXML
    private Label exerciseLabel7;

    @FXML
    private Button past_week_tmr_btn;

    @FXML
    private Label sleepLabel1;

    @FXML
    private Label sleepLabel2;

    @FXML
    private Label sleepLabel3;

    @FXML
    private Label sleepLabel4;

    @FXML
    private Label sleepLabel5;

    @FXML
    private Label sleepLabel6;

    @FXML
    private Label sleepLabel7;
    
    @FXML
    void initialize() {
        try {
            // Set up the database connection
            String url = "jdbc:mysql://localhost/oop";
            String username = "root";
            String password = "";

            Connection connection = DriverManager.getConnection(url, username, password);

            // Get the current date
            LocalDate currentDate = LocalDate.now();

            // Get the date for 1 day ago
            //LocalDate oneDayAgoDate = currentDate.minusDays(1);
            
            // Get the date for the start of the past seven days
            LocalDate pastWeekStartDate = currentDate.minusDays(7);

            // Prepare the SQL query to fetch data for the past seven days for a particular user
            int userId = Session.getLoggedInUserID();
            String selectQuery = "SELECT DATE(di.entry_datetime) as entry_date, di.calories, di.exercise, di.sleep " +
                    "FROM daily_input di " +
                    "INNER JOIN ( " +
                    "  SELECT DATE(entry_datetime) as entry_date, MIN(entry_datetime) as min_datetime " +
                    "  FROM daily_input " +
                    "  WHERE userID = ? AND DATE(entry_datetime) >= ? AND DATE(entry_datetime) < ? " +
                    "  GROUP BY DATE(entry_datetime) " +
                    ") grouped_di ON DATE(di.entry_datetime) = grouped_di.entry_date AND di.entry_datetime = grouped_di.min_datetime " +
                    "ORDER BY di.entry_datetime DESC";
            //String selectQuery = "SELECT calories, exercise, sleep FROM daily_input WHERE userID = ? AND entry_datetime >= ? AND entry_datetime < ? ORDER BY entry_datetime ASC";
            //String selectQuery = "SELECT MIN(entry_datetime) AS entry_datetime, calories, exercise, sleep FROM daily_input WHERE userID = ? AND entry_datetime >= ? AND entry_datetime <= ? GROUP BY DATE(entry_datetime), calories, exercise, sleep ORDER BY entry_datetime ASC";
            //String selectQuery = "SELECT calories, exercise, sleep FROM daily_input WHERE userID = ? AND entry_datetime BETWEEN ? AND ? ORDER BY entry_datetime ASC";
            
            PreparedStatement preparedStatement = connection.prepareStatement(selectQuery);
            preparedStatement.setInt(1, userId);
            preparedStatement.setTimestamp(2, Timestamp.valueOf(pastWeekStartDate.atStartOfDay()));
            preparedStatement.setTimestamp(3, Timestamp.valueOf(currentDate.atStartOfDay()));

            // Execute the query and get the result set
            ResultSet resultSet = preparedStatement.executeQuery();

            // Loop through the result set and set the values for the labels
            int labelIndex = 1;
            while (resultSet.next()) {
                String caloriesInput = resultSet.getString("calories");
                String exerciseInput = resultSet.getString("exercise");
                String sleepInput = resultSet.getString("sleep");

                // Set the values for the labels using the labelIndex
                setCaloriesValueByIndex(labelIndex, caloriesInput);
                setExerciseValueByIndex(labelIndex, exerciseInput);
                setSleepValueByIndex(labelIndex, sleepInput);
                
                labelIndex++;
            }

            // Close the database connection
            resultSet.close();
            preparedStatement.close();
            connection.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    // Helper method to get the corresponding label for calories, exercise, and sleep based on the index
    private Label getCaloriesLabelByIndex(int index) {
        switch (index) {
            case 1:
                return caloriesLabel1;
            case 2:
                return caloriesLabel2;
            case 3:
                return caloriesLabel3;
            case 4:
                return caloriesLabel4;
            case 5:
                return caloriesLabel5;
            case 6:
                return caloriesLabel6;
            case 7:
                return caloriesLabel7;
            default:
                return null;
        }
    }

    private Label getExerciseLabelByIndex(int index) {
    	switch (index) {
	        case 1:
	            return exerciseLabel1;
	        case 2:
	            return exerciseLabel2;
	        case 3:
	            return exerciseLabel3;
	        case 4:
	            return exerciseLabel4;
	        case 5:
	            return exerciseLabel5;
	        case 6:
	            return exerciseLabel6;
	        case 7:
	            return exerciseLabel7;
	        default:
	            return null;
    	}
    }

    private Label getSleepLabelByIndex(int index) {
    	switch (index) {
	        case 1:
	            return sleepLabel1;
	        case 2:
	            return sleepLabel2;
	        case 3:
	            return sleepLabel3;
	        case 4:
	            return sleepLabel4;
	        case 5:
	            return sleepLabel5;
	        case 6:
	            return sleepLabel6;
	        case 7:
	            return sleepLabel7;
	        default:
	            return null;
    	}
    }
    
	// Helper method to set values for the labels
    private void setLabelValue(Label label, String value) {
        if (label != null) {
            if (value != null && !value.isEmpty()) {
                label.setText(value);
                label.setVisible(true); // Show the label
            } else {
                label.setVisible(false); // Hide the label
            }
        }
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

    private void setCaloriesValueByIndex(int index, String value) {
        Label label = getCaloriesLabelByIndex(index);
        setLabelValue(label, value);
    }

    private void setExerciseValueByIndex(int index, String value) {
        Label label = getExerciseLabelByIndex(index);
        setLabelValue(label, value);
    }

    private void setSleepValueByIndex(int index, String value) {
        Label label = getSleepLabelByIndex(index);
        setLabelValue(label, value);
    }
}