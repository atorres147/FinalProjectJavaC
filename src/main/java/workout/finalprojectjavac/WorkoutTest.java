package workout.finalprojectjavac;

public class WorkoutTest {
    public static void main(String[] args) {
        Workout w = new Workout("Morning Run", 10, "Cardio", 30, "High", "Monday", "Felt great!");
        System.out.println(w.toString());
    }
}
