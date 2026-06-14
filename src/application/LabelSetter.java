package application;

import javafx.scene.control.Label;

public class LabelSetter {
	public static void setCalories(Label label, double calories) {
        label.setText(String.format("%.0f", calories) + " kcals");
    }

    public static void setExercise(Label label, double exercise) {
        label.setText(String.format("%.1f", exercise) + " minutes");
    }

    public static void setSleep(Label label, double sleep) {
        label.setText(sleep + " hours");
    }

    public static void setLabelWithDifference(Label label, double value, String unit) {
        if (Math.signum(value) > 0) {
            label.setText(String.format("%.1f", value) + unit);
        } else if (Math.signum(value) < 0) {
            label.setText(String.format("%.1f", Math.abs(value)) + unit + " (Exceed)");
        } else {
            label.setText("Met");
        }
    }
}
