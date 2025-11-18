package gym;

import java.util.Date;

/**
 * Encapsulates a workout log entry.
 */
public class WorkoutLog {
    private Workout workout;
    private Date when;
    private int calories;

    public WorkoutLog(Workout w, int calories) {
        this.workout = w; this.calories = calories; this.when = new Date();
    }

    public Workout getWorkout() { return workout; }
    public Date getWhen() { return when; }
    public int getCalories() { return calories; }
}
