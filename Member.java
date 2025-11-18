package gym;

import gym.interfaces.*;
import gym.exceptions.*;
import java.util.Calendar;

/**
 * Member extends User and implements WorkoutLoggable & MachineAccessible.
 * Demonstrates: overloaded constructors, overloaded methods, varargs, wrapper usage, exception handling.
 */
public class Member extends User implements WorkoutLoggable, MachineAccessible {
    private MembershipPlan plan;
    private WorkoutLog[] logs = new WorkoutLog[0];
    private double weight;

    // Overloaded constructors (#10)
    public Member() { super(); }
    public Member(String id, String name) { super(id, name, ""); }
    public Member(String id, String name, String email, MembershipPlan plan) {
        super(id, name, email); this.plan = plan;
    }

    // Implement logWorkout (interface) - also persists an entry to logs array
    @Override
    public void logWorkout(Workout w) {
        int calories = estimateCalories(w);
        WorkoutLog wl = new WorkoutLog(w, calories);
        WorkoutLog[] tmp = new WorkoutLog[logs.length + 1];
        for (int i = 0; i < logs.length; i++) tmp[i] = logs[i];
        tmp[logs.length] = wl;
        logs = tmp;
        System.out.println(name + " logged workout \"" + w.getName() + "\" (" + calories + " cal)");
    }

    // Overloaded methods (requirement #9)
    public void addWorkout(String name, int duration) {
        logWorkout(new Workout(name, duration));
    }
    public void addWorkout(String name, int sets, int reps) {
        logWorkout(new Workout(name, sets, reps));
    }

    // Varargs method (requirement #11) - update weights for several days
    public void updateWeights(int... ws) {
        System.out.println("Updating weights for " + name);
        for (int w : ws) {
            System.out.println("Recorded weight: " + w);
            this.weight = w; // last value kept
        }
    }

    // Demonstrates wrapper usage & exception handling (#12 wrappers, #7 exceptions)
    // Renew membership expects a numeric string. If invalid, throws InvalidMembershipException.
    public void renewMembership(String inputDays) throws InvalidMembershipException {
        try {
            // wrapper parsing (Integer.parseInt)
            int days = Integer.parseInt(inputDays);
            Calendar c = Calendar.getInstance();
            c.add(Calendar.DATE, days);
            System.out.println("Membership extended by " + days + " days until " + c.getTime());
        } catch (NumberFormatException e) {
            throw new InvalidMembershipException("Invalid number of days: " + inputDays);
        }
    }

    @Override
    public void accessMachine(Machine m) {
        m.use(this);
    }

    // Helper
    private int estimateCalories(Workout w) {
        if (w.getDuration() > 0) return w.getDuration() * 5;
        return w.getSets() * w.getReps();
    }

    public WorkoutLog[] getLogs() { return logs; }
    public MembershipPlan getPlan() { return plan; }
}
