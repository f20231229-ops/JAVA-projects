package gym;

import java.util.Calendar;
import java.util.Date;

/**
 * MembershipPlan with a nested static class PaymentHistory.
 * Nested class demonstrates requirement #1.
 */
public class MembershipPlan {
    private String planName;
    private Date start;
    private Date end;
    private String[] benefits = new String[0];

    // Static nested class (requirement #1)
    public static class PaymentHistory {
        private String[] payments = new String[0];

        public void addPayment(String p) {
            // manual grow of array (no ArrayList used)
            String[] tmp = new String[payments.length + 1];
            for (int i = 0; i < payments.length; i++) tmp[i] = payments[i];
            tmp[payments.length] = p;
            payments = tmp;
        }

        public String[] getPayments() { return payments; }
    }

    private PaymentHistory paymentHistory = new PaymentHistory();

    public MembershipPlan(String planName) {
        this.planName = planName;
        this.start = new Date();
        Calendar c = Calendar.getInstance();
        c.add(Calendar.MONTH, 1); // default 1 month
        this.end = c.getTime();
    }

    public String getPlanName() { return planName; }
    public PaymentHistory getPaymentHistory() { return paymentHistory; }

    // add benefit - demonstrates array management without ArrayList
    public void addBenefit(String b) {
        String[] tmp = new String[benefits.length + 1];
        for (int i = 0; i < benefits.length; i++) tmp[i] = benefits[i];
        tmp[benefits.length] = b;
        benefits = tmp;
    }

    public String[] getBenefits() { return benefits; }
}
