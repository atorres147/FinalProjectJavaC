package workout.finalprojectjavac;

public abstract class Exercise {
    private String name;
    private int caloriesPerMinute;

    // Constructor to initialize common exercise fields
    public Exercise(String name, int caloriesPerMinute) {
        this.name = name;
        this.caloriesPerMinute = caloriesPerMinute;
    }

    public Exercise() {

    }

    // Getter and setter for exercise name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter and setter for calories burned per minute
    public int getCaloriesPerMinute() {
        return caloriesPerMinute;
    }

    public void setCaloriesPerMinute(int caloriesPerMinute) {
        this.caloriesPerMinute = caloriesPerMinute;
    }

    // Abstract method to estimate calories burned
    public abstract int getEstimatedCalories(int duration);
}