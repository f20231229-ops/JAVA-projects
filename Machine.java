package gym;

/**
 * Simulated gym machine.
 */
public class Machine {
    private String machineId;
    public Machine(String id) { this.machineId = id; }
    public String getId() { return machineId; }

    public void use(Member m) {
        System.out.println("Machine " + machineId + " used by " + m.getName());
    }
}
