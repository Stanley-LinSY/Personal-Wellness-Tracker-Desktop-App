package application;

public class HECCalculator {
    private int age;
    private String gender;

    public HECCalculator(int age, String gender) {
        this.age = age;
        this.gender = gender;
    }

    public double calculateSleepHours() {
        double hoursOfSleep = 0.0;

        if (age < 1) {
            hoursOfSleep = 15.5;
        } else if (1 <= age && age < 3) {
            hoursOfSleep = 13.5;
        } else if (3 <= age && age < 6) {
            hoursOfSleep = 11.5;
        } else if (6 <= age && age < 14) {
            hoursOfSleep = 10;
        } else if (14 <= age && age < 18) {
            hoursOfSleep = 9;
        } else if (18 <= age && age < 64) {
            hoursOfSleep = 8;
        } else if (65 <= age) {
            hoursOfSleep = 7.5;
        }

        return hoursOfSleep;
    }

    public double calculateBMR(double weight, double height) {
        double bmr = 0.0;

        if (gender.equalsIgnoreCase("Male")) {
            bmr = 88.362 + (13.397 * weight) + (4.799 * height) - (5.677 * age);
        } else if (gender.equalsIgnoreCase("Female")) {
            bmr = 447.593 + (9.247 * weight) + (3.098 * height) - (4.330 * age);
        }

        return bmr;
    }

    public double calculateCalories(int activityLevel, double bmr) {
        double calories = 0;

        switch (activityLevel) {
            case 1:
                calories = bmr * 1.2;
                break;
            case 2:
                calories = bmr * 1.375;
                break;
            case 3:
                calories = bmr * 1.55;
                break;
            case 4:
                calories = bmr * 1.725;
                break;
            case 5:
                calories = bmr * 1.9;
                break;
            default:
                System.out.println("Invalid activity level input. Please enter a number between 1 and 5.");
        }

        return calories;
    }

    public double calculateRecommendedExerciseDuration(double tdee, int activityLevel) {
        double exerciseDuration = 0.0;

        switch (activityLevel) {
            case 1:
                exerciseDuration = (tdee * 0.075) / 2.5;
                break;
            case 2:
                exerciseDuration = (tdee * 0.175) / 3.5;
                break;
            case 3:
                exerciseDuration = (tdee * 0.275) / 5;
                break;
            case 4:
                exerciseDuration = (tdee * 0.375) / 7;
                break;
            case 5:
                exerciseDuration = (tdee * 0.475) / 8.5;
                break;
            default:
                System.out.println("Invalid activity level input. Please enter a number between 1 and 5.");
        }

        return exerciseDuration;
    }
}
