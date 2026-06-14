package application;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class AchievementNoticeController {

    @FXML
    private Button yeahh_btn;

    @FXML
    public void goThrophyShelfPage(ActionEvent event) {
    	try {
    		int userID = Session.getLoggedInUserID();
            updateBadgeValue(userID);
            
    		yeahh_btn.getScene().getWindow().hide();
            // Load the FXML and get the controller
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ThrophyShelf.fxml"));
            Parent root = loader.load();
            //PastWeekRecordController PastWeekRecordController = loader.getController();

            Scene scene = new Scene(root);
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.setTitle("Throphy shelf Page");
            stage.show();            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void updateBadgeValue(int userID) {
        try {
            // Create an SQL statement
            String sqlUpdateQuery = "UPDATE user_details SET badge = badge + 1 WHERE userID = ?";
            DatabaseHandler databaseHandler = new DatabaseHandler();
            Connection connect = databaseHandler.connectDb();
            PreparedStatement statement = connect.prepareStatement(sqlUpdateQuery);
            statement.setInt(1, userID);

            // Execute the update statement
            int rowsAffected = statement.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Incremented badge for userID: " + userID);
            } else {
                System.out.println("Failed to increment badge for userID: " + userID);
            }
            // Close the resources
            statement.close();
            connect.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
