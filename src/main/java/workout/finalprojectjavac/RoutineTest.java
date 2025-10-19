package workout.finalprojectjavac;

import java.time.LocalDate;

public class RoutineTest {
    public static void main(String[] args) {
        Routine routine = new Routine(LocalDate.of(2025, 10, 13), "Ashley’s Weekly Plan");

        Workout w1 = new Workout("Morning Run", 10, "Cardio", 30, "High", "Monday", "Felt great!");
        Workout w2 = new Workout("Yoga Flow", 5, "Flexibility", 45, "Low", "Wednesday", "Relaxing session.");
        Workout w3 = new Workout("Strength Training", 8, "Strength", 40, "Medium", "Friday", "Focused on legs.");

        routine.addWorkout(w1);
        routine.addWorkout(w2);
        routine.addWorkout(w3);

        System.out.println(routine.toString());
    }
}