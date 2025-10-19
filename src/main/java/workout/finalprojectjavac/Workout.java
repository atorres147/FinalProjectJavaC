package workout.finalprojectjavac;

public class Workout extends Exercise {
    private String type;
    private int duration;
    private String intensity;
    private String dayOfWeek;
    private String notes;

    // Constructor to initialize all workout fields
    public Workout(String name, int caloriesPerMinute, String type, int duration,
                   String intensity, String dayOfWeek, String notes) {
        super(name, caloriesPerMinute);
        this.type = type;
        this.duration = duration;
        this.intensity = intensity;
        this.dayOfWeek = dayOfWeek;
        this.notes = notes;
    }

    public Workout(String running, int caloriesPerMinute, int i) {
        super();
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getIntensity() {
        return intensity;
    }

    public void setIntensity(String intensity) {
        this.intensity = intensity;
    }

    public String getDayOfWeek() {
        return dayOfWeek;
    }

    public void setDayOfWeek(String dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    // Calculates estimated calories burned based on duration
    @Override
    public int getEstimatedCalories(int duration) {
        return getCaloriesPerMinute() * duration;
    }

    @Override
    public String toString() {
        return String.format("Workout: %s (%s) on %s for %d mins [%s]\nNotes: %s\nCalories Burned: %d",
                getName(), type, dayOfWeek, duration, intensity, notes, getEstimatedCalories(duration));
    }
}
