package proxy;

public class User {
    
    private final String name;
    private final Role role;

    public String getName() {
        return name;
    }

    public Role getRole() {
        return role;
    }

    public User(String name, Role role) {
        this.name = name;
        this.role = role;
    }


}
