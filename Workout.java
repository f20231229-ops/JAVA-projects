package gym;

/**
 * Workout class with overloaded constructors (#10).
 */
public class Workout {
    private String name;
    private int duration; // minutes
    private int sets;
    private int reps;

    // Overloaded constructor (duration-based)
    public Workout(String name, int duration) {
        this.name = name; this.duration = duration; this.sets = 0; this.reps = 0;
    }

    // Overloaded constructor (sets/reps-based)
    public Workout(String name, int sets, int reps) {
        this.name = name; this.sets = sets; this.reps = reps; this.duration = 0;
    }

    public String getName() { return name; }
    public int getDuration() { return duration; }
    public int getSets() { return sets; }
    public int getReps() { return reps; }
}
