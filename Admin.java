package gym;

import gym.interfaces.*;
import gym.exceptions.*;

/**
 * Admin class - extends User (hierarchical inheritance) and manages arrays of plans & trainers.
 * Demonstrates overloaded methods and varargs usage (#9, #11).
 */
public class Admin extends User {
    private MembershipPlan[] plans = new MembershipPlan[0];
    private Trainer[] trainers = new Trainer[0];

    public Admin(String id, String name, String email) {
        super(id, name, email);
    }

    // Add a plan (array growth manually)
    public void addMembershipPlan(MembershipPlan p) {
        MembershipPlan[] tmp = new MembershipPlan[plans.length + 1];
        for (int i = 0; i < plans.length; i++) tmp[i] = plans[i];
        tmp[plans.length] = p;
        plans = tmp;
        System.out.println("Added plan: " + p.getPlanName());
    }

    // Add trainer
    public void addTrainer(Trainer t) {
        Trainer[] tmp = new Trainer[trainers.length + 1];
        for (int i = 0; i < trainers.length; i++) tmp[i] = trainers[i];
        tmp[trainers.length] = t;
        trainers = tmp;
        System.out.println("Added trainer: " + t.getName());
    }

    public MembershipPlan[] getPlans() { return plans; }
    public Trainer[] getTrainers() { return trainers; }

    // Overloaded announce methods (requirement #9)
    public void announce(String message) {
        System.out.println("[Announcement] " + message);
    }
    public void announce(String message, boolean urgent) {
        System.out.println((urgent ? "[URGENT] " : "") + message);
    }

    // Varargs method example (requirement #11): multiple announcements
    public void announceAll(String... messages) {
        for (String m : messages) System.out.println("[AnnounceAll] " + m);
    }
}
