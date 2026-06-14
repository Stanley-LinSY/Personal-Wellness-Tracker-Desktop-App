package application;

public class ClickInfo {
    private boolean meatClicked;
    private boolean vegetablesClicked;
    private boolean divingClicked;
    private boolean hockeyClicked;

    public ClickInfo() {
        // Initialize all flags to false by default
        meatClicked = false;
        vegetablesClicked = false;
        divingClicked = false;
        hockeyClicked = false;
    }

    // Getters and setters for each flag

    public boolean isMeatClicked() {
        return meatClicked;
    }

    public void setMeatClicked(boolean meatClicked) {
        this.meatClicked = meatClicked;
    }

    public boolean isVegetablesClicked() {
        return vegetablesClicked;
    }

    public void setVegetablesClicked(boolean vegetablesClicked) {
        this.vegetablesClicked = vegetablesClicked;
    }

    public boolean isDivingClicked() {
        return divingClicked;
    }

    public void setDivingClicked(boolean divingClicked) {
        this.divingClicked = divingClicked;
    }

    public boolean isHockeyClicked() {
        return hockeyClicked;
    }

    public void setHockeyClicked(boolean hockeyClicked) {
        this.hockeyClicked = hockeyClicked;
    }
}