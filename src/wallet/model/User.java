package wallet.model;

/** A person using the system. We never store the clear password, only its hash (NFR-04). */
public class User {

    private final String username;
    private final String fullName;
    private final String passwordHash;
    private final Role role;

    public User(String username, String fullName, String passwordHash, Role role) {
        this.username = username;
        this.fullName = fullName;
        this.passwordHash = passwordHash;
        this.role = role;
    }

    public String getUsername()     { return username; }
    public String getFullName()     { return fullName; }
    public String getPasswordHash() { return passwordHash; }
    public Role getRole()           { return role; }
}
