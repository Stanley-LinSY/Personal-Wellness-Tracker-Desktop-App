package application;

import javafx.scene.control.Label;

public abstract class LabelController {
	protected abstract Label getCaloriesLabel();

    protected abstract Label getExerciseLabel();

    protected abstract Label getSleepLabel();

    public void setCalories(double calories) {
        LabelSetter.setCalories(getCaloriesLabel(), calories);
    }

    public void setExercise(double exercise) {
        LabelSetter.setExercise(getExerciseLabel(), exercise);
    }

    public void setSleep(double sleep) {
        LabelSetter.setSleep(getSleepLabel(), sleep);
    }
}
