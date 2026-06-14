package application;

public class UserValidator {
    public static boolean isUsernameValid(String username) {
        return !username.isEmpty() && username.length() >= 4;
    }

    public static boolean isPasswordValid(String password) {
        return !password.isEmpty() && password.length() >= 4 && hasUpperCaseLetter(password);
    }

    private static boolean hasUpperCaseLetter(String password) {
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isGenderValid(String gender) {
        return gender.equalsIgnoreCase("Male") || gender.equalsIgnoreCase("Female");
    }

    public static boolean isAgeValid(String ageText) {
        try {
            int age = Integer.parseInt(ageText);
            return age >= 0; // Assuming age can't be negative
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean isAllFieldsFilled(String username, String password, String gender, String ageText) {
        return !username.isEmpty() && !password.isEmpty() && !gender.isEmpty() && !ageText.isEmpty();
    }
}

