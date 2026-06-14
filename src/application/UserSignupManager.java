package application;

import javax.swing.JOptionPane;

public class UserSignupManager {
    private UserSignupHandler signupHandler;

    public UserSignupManager(UserSignupHandler signupHandler) {
        this.signupHandler = signupHandler;
    }

    public void signup(String username, String password, String gender, String ageText) {
        if (!UserValidator.isAllFieldsFilled(username, password, gender, ageText)) {
            JOptionPane.showMessageDialog(null, "Please fill in all the required fields.",
                    "Personal Wellness Assistance Message", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int age = Integer.parseInt(ageText);

            if (!UserValidator.isUsernameValid(username)) {
                throw new IllegalArgumentException("Username must be at least 4 characters long.");
            }

            if (!UserValidator.isPasswordValid(password)) {
                throw new IllegalArgumentException("Password must be at least 4 characters long and contain at least one upper case letter.");
            }

            if (!UserValidator.isGenderValid(gender)) {
                throw new IllegalArgumentException("Invalid gender. Please enter 'Male' or 'Female'.");
            }

            if (!UserValidator.isAgeValid(ageText)) {
                throw new IllegalArgumentException("Please enter a valid age (numerical digits only).");
            }

            signupHandler.handleSignup(username, password, gender, ageText);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Please enter a valid age (numerical digits only).",
                    "Personal Wellness Assistance Message", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(),
                    "Personal Wellness Assistance Message", JOptionPane.ERROR_MESSAGE);
        }
    }
}
