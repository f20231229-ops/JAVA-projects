package gym;

/**
 * Abstract class User - demonstrates requirement #2 (Abstract class).
 * Parent for Admin, Trainer, Member - demonstrates hierarchical inheritance (#4).
 */
public abstract class User {
    protected String id;
    protected String name;
    protected String email;

    // Overloaded constructors (#10)
    public User() { }

    public User(String id, String name, String email) {
        this.id = id; this.name = name; this.email = email;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }

    public void login() { System.out.println(name + " logged in."); }
    public void logout() { System.out.println(name + " logged out."); }
}
