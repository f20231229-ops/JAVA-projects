package gym;

import gym.interfaces.*;
import java.util.Date;

/**
 * Trainer extends User and implements two interfaces (multiple inheritance via interfaces #5).
 * Uses arrays to hold assigned members (no ArrayList).
 * Also demonstrates varargs (assignMembers) and overloaded constructors (#10, #11).
 */
public class Trainer extends User implements Schedulable, WorkoutLoggable {
    private Member[] assignedMembers = new Member[0];
    private String certification;

    // Overloaded constructors (requirement #10)
    public Trainer(String id, String name, String email) { super(id, name, email); }
    public Trainer(String id, String name, String email, String certification) {
        super(id, name, email); this.certification = certification;
    }

    public void assignMember(Member m) {
        Member[] tmp = new Member[assignedMembers.length + 1];
        for (int i = 0; i < assignedMembers.length; i++) tmp[i] = assignedMembers[i];
        tmp[assignedMembers.length] = m;
        assignedMembers = tmp;
        System.out.println("Trainer " + name + " assigned to member " + m.getName());
    }

    // Varargs overloading (requirement #11)
    public void assignMembers(Member... members) {
        for (Member m : members) assignMember(m);
    }

    public Member[] getAssignedMembers() { return assignedMembers; }

    @Override
    public void schedule(String when) {
        System.out.println("Trainer " + name + " scheduled at: " + when);
    }

    @Override
    public void logWorkout(Workout w) {
        System.out.println("Trainer " + name + " logged a workout: " + w.getName());
    }
}
