package application;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.JOptionPane;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.scene.Parent;
import javafx.scene.Scene;


public class SampleController implements UserSignupHandler{
    @FXML
    private Hyperlink create_acc;

    @FXML
    private Hyperlink login_acc;

    @FXML
    private Button login_btn;

    @FXML
    private AnchorPane login_form;

    @FXML
    private PasswordField password;

    @FXML
    private Button signup_btn;

    @FXML
    private AnchorPane signup_form;

    @FXML
    private TextField su_age;

    @FXML
    private TextField su_gender;

    @FXML
    private PasswordField su_password;

    @FXML
    private TextField su_username;

    @FXML
    private TextField username;
    
    //DB TOOLS
    private PreparedStatement statement;
    private ResultSet result;
    
    public void login(ActionEvent event) {
    	DatabaseHandler databaseHandler = new DatabaseHandler();
        Connection connect = databaseHandler.connectDb();    	
    	try {
    		String sql = "SELECT * FROM user_details WHERE username = ? AND password = ?";
    		
    		statement = connect.prepareStatement(sql);		
    		statement.setString(1, username.getText());
    		statement.setString(2, password.getText());
    		result = statement.executeQuery();
    		
    		if(result.next()) {
    			int quizTaken = result.getInt("quiz_taken");
                String fxmlPath;
                String title;
                System.out.println(quizTaken);
                
                int userID = result.getInt("userID");
                Session.setLoggedInUserID(userID);
                System.out.println(userID);
                
                if (quizTaken == 0) {
                    fxmlPath = "Guessing1.fxml";
                    title = "Quiz";
                    /*
                    // Create an SQL statement
        	        String sqlUpdateQuery = "UPDATE user_details SET quiz_taken = 1 WHERE username = ?";
        	        statement = connect.prepareStatement(sqlUpdateQuery);
        	        statement.setString(1, username.getText());

        	        // Execute the update statement
        	        int rowsAffected = statement.executeUpdate();

        	        if (rowsAffected > 0) {
        	            System.out.println("quiz_taken set to 1 for user: " + username);
        	        } else {
        	            System.out.println("Failed to update quiz_taken for user: " + username);
        	        }
        	        */
                } else {
                    fxmlPath = "HWAforTheDay.fxml";
                    title = "Personal health attributes";
                }
                
    			JOptionPane.showMessageDialog(null, "Succesful Login",
    					"Personal Wellness Assitance Message", JOptionPane.INFORMATION_MESSAGE);
    			
    			login_btn.getScene().getWindow().hide();
    			
    			FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
    			Parent root = loader.load();
    			//Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
    			Scene scene = new Scene(root);
    			Stage stage = new Stage();
    			
    			stage.setScene(scene);
    			stage.setTitle(title);
    			stage.show();
    		} else {
    			JOptionPane.showMessageDialog(null, "Incorrect username or password.",
    					"Personal Wellness Assitance Message", JOptionPane.ERROR_MESSAGE);
    		}
    	} catch (Exception e) {
    		e.printStackTrace();
		}
    }
    
    public void signup(ActionEvent event) {
        String username = su_username.getText();
        String password = su_password.getText();
        String gender = su_gender.getText();
        String ageText = su_age.getText();

        UserSignupManager signupManager = new UserSignupManager(this);
        signupManager.signup(username, password, gender, ageText);
    }

    // Implement the handleSignup method from the UserSignupHandler interface
    @Override
    public void handleSignup(String username, String password, String gender, String ageText) {
        DatabaseHandler databaseHandler = new DatabaseHandler();
        databaseHandler.signup(username, password, gender, ageText);
        switchToLoginPage();
    }
    
    public void changeForm(ActionEvent event) {
    	if(event.getSource() == login_acc) {
    		signup_form.setVisible(false);
    		login_form.setVisible(true);
    	}
    	else if(event.getSource() == create_acc) {
    		signup_form.setVisible(true);
    		login_form.setVisible(false);
    	}
    }
    
    
    // Method to switch back to the login page
    private void switchToLoginPage() {
        try {
        	login_form.setVisible(true);
            signup_form.setVisible(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

