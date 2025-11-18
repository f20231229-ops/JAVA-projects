package gym;

import gym.exceptions.*;

/**
 * Main class demonstrating the system in a simple CLI run.
 * This class ties everything together and shows usage of all features.
 */
public class GymSystem {
    public static void main(String[] args) {
        // Create admin, plans, trainer, member
        System.out.println("Welcome to the Gym Management System Demo!");
        Admin admin = new Admin("A1", "Alice", "alice@gym.com");

        MembershipPlan monthly = new MembershipPlan("Monthly");
        monthly.addBenefit("Access to cardio");
        monthly.getPaymentHistory().addPayment("Paid: 499");

        admin.addMembershipPlan(monthly);

        Trainer t1 = new Trainer("T1", "Tom", "tom@gym.com", "Cert-A");
        admin.addTrainer(t1);

        // Create member with plan
        Member m1 = new Member("M1", "Maya", "maya@gym.com", monthly);

        // Demonstrate overloaded constructors and methods
        m1.addWorkout("Treadmill", 30);     // overloaded addWorkout
        m1.addWorkout("PushUps", 3, 12);    // overloaded addWorkout

        // Varargs: update multiple weights
        m1.updateWeights(70, 69, 68);       // varargs

        // Wrapper & exception handling: valid parse
        try {
            m1.renewMembership("30"); // good input
        } catch (InvalidMembershipException e) {
            System.err.println("Renew error: " + e.getMessage());
        }

        // Invalid input triggers custom exception
        try {
            m1.renewMembership("notanumber");
        } catch (InvalidMembershipException e) {
            System.err.println("Handled invalid membership: " + e.getMessage());
        }

        // Session logging (I/O)
        SessionLogger logger = new SessionLogger("session_logs.txt");
        logger.logSession("Member M1 used treadmill at " + new java.util.Date());

        // Machine access
        Machine machine = new Machine("MX-100");
        m1.accessMachine(machine);

        // Trainer assignment - varargs & hierarchical behavior
        t1.assignMembers(m1); // varargs with single member

        // Analytics - overloaded methods
        Analytics analytics = new Analytics();
        analytics.generateReport(m1);
        analytics.generateReport(m1, "monthly");

        // Payment history (nested static class usage)
        MembershipPlan.PaymentHistory ph = monthly.getPaymentHistory();
        for (String p : ph.getPayments()) System.out.println("Payment record: " + p);

        // Admin announcements (overloaded & varargs)
        admin.announce("Welcome to the gym!");
        admin.announce("System maintenance tonight", true);
        admin.announceAll("Promo A", "Promo B");

        System.out.println("Demo completed.");
    }
}
