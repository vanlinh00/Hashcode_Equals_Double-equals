import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class User {
    private final String email;

    public User(String email) {
        this.email = email;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User other)) return false;
        return Objects.equals(this.email, other.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(email);
    }

    public static void main(String[] args) {
        User u1 = new User("anna@example.com");
        User u2 = new User("anna@example.com");

        System.out.println(u1.equals(u2));     // true (same email)
        System.out.println(u1.hashCode() == u2.hashCode()); // true

        Set<User> users = new HashSet<>();
        users.add(u1);
        users.add(u2);

        System.out.println(users.size());    // 1 (HashSet treats u1 and u2 as duplicates)
    }
}
