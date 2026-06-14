package application;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

import javax.swing.JOptionPane;

public class DatabaseHandler {
    private Connection connect;
    private PreparedStatement statement;

    public Connection connectDb() {
        try {
            connect = DriverManager.getConnection(
                    "jdbc:mysql://localhost/oop", "root", "");

            return connect;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public void signup(String username, String password, String gender, String age) {
        try {
            Connection connection = connectDb();
            if (connection != null) {
            	
                String sql = "INSERT INTO user_details (username, password, gender, age) VALUES(?,?,?,?)";
                
                PreparedStatement statement = connection.prepareStatement(sql);
                statement.setString(1, username);
                statement.setString(2, password);
                statement.setString(3, gender);
                statement.setString(4, age);
                statement.execute();
                
                JOptionPane.showMessageDialog(null, "Successfully Create new Account!",
                        "Personal Wellness Assitance Message", JOptionPane.INFORMATION_MESSAGE);
                
                connection.close();
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            // Duplicate entry for the username. Show error message. Username column in DB is unique
            JOptionPane.showMessageDialog(null, "Username already exists. Please choose a different username.",
                    "Personal Wellness Assitance Message", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean updateQuizTaken(int userID) {
        connect = connectDb();
        if (connect == null) {
            return false;
        }

        try {
            // Create an SQL statement
            String sqlUpdateQuery = "UPDATE user_details SET quiz_taken = 1 WHERE userID = ?";
            statement = connect.prepareStatement(sqlUpdateQuery);
            statement.setInt(1, userID);

            // Execute the update statement
            int rowsAffected = statement.executeUpdate();

            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (statement != null) {
                    statement.close();
                }
                if (connect != null) {
                    connect.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return false;
    }
    
    public int getAge(int userID) {
        int age = 0;
        String sql = "SELECT age FROM user_details WHERE userID = ?";

        try {
        	connect = connectDb();
            PreparedStatement statement = connect.prepareStatement(sql);
            statement.setInt(1, userID);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                age = resultSet.getInt("age");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return age;
    }

    public String getGender(int userID) {
        String gender = null;
        String sql = "SELECT gender FROM user_details WHERE userID = ?";

        try {
        	connect = connectDb();
            PreparedStatement statement = connect.prepareStatement(sql);
            statement.setInt(1, userID);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                gender = resultSet.getString("gender");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return gender;
    }
    
    public int getBadgeCountForCurrentUser() {
    	int badgeCount = 0;
        try {
            Connection connection = connectDb();
            if (connection != null) {
                String query = "SELECT badge FROM user_details WHERE userID = ?";
                PreparedStatement statement = connection.prepareStatement(query);
                // Replace 'userId' with the actual identifier of the current user
                int userID = Session.getLoggedInUserID();
                statement.setInt(1, userID);
                ResultSet resultSet = statement.executeQuery();
                if (resultSet.next()) {
                    badgeCount = resultSet.getInt("badge");
                }
                connection.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return badgeCount;
    }
}
