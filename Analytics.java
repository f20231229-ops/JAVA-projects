package gym;

/**
 * Analytics class with overloaded methods (#9).
 */
public class Analytics {

    // Basic report
    public void generateReport(Member m) {
        System.out.println("Report for " + m.getName() + ": total logs = " + m.getLogs().length);
    }

    // Overloaded with a period string
    public void generateReport(Member m, String period) {
        System.out.println("Report for " + m.getName() + " for " + period + ": total logs = " + m.getLogs().length);
    }
}
