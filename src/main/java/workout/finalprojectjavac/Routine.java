package workout.finalprojectjavac;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Routine {
    private LocalDate weekStartDate;
    private List<Workout> workoutList;
    private String routineName;

    public Routine(LocalDate weekStartDate, String routineName) {
        this.weekStartDate = weekStartDate;
        this.routineName = routineName;
        this.workoutList = new ArrayList<>();
    }

    // Adds a workout to the routine
    public void addWorkout(Workout workout) {
        workoutList.add(workout);
    }

    // Removes a workout from the routine
    public void removeWorkout(Workout workout) {
        workoutList.remove(workout);
    }

    // Returns the list of workouts
    public List<Workout> getWorkoutList() {
        return workoutList;
    }

    // Calculates total duration of all workouts
    public int getTotalDuration() {
        int total = 0;
        for (Workout w : workoutList) {
            total += w.getDuration();
        }
        return total;
    }

    public String getRoutineName() {
        return routineName;
    }

    public void setRoutineName(String routineName) {
        this.routineName = routineName;
    }

    // Getter for start date
    public LocalDate getWeekStartDate() {
        return weekStartDate;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Routine: ").append(routineName).append(" (Week of ").append(weekStartDate).append(")\n");
        for (Workout w : workoutList) {
            sb.append(w.toString()).append("\n");
        }
        sb.append("Total Duration: ").append(getTotalDuration()).append(" minutes");
        return sb.toString();
    }
}