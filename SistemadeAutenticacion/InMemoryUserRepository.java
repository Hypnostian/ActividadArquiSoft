import java.util.HashMap;
import java.util.Map;

public class InMemoryUserRepository implements UserRepository {

    private final Map<String, User> usersByEmail;
    private final long createdAt;
    private long lastUpdateAt;

    public InMemoryUserRepository() {
        this.usersByEmail = new HashMap<>();
        this.createdAt = System.currentTimeMillis();
        this.lastUpdateAt = this.createdAt;
    }

    public User findByEmail(String email) {
        if (email == null) return null;
        return usersByEmail.get(email.trim().toLowerCase());
    }

    public boolean existsByEmail(String email) {
        return findByEmail(email) != null;
    }

    public void save(User user) {
        if (user == null) return;
        usersByEmail.put(user.getEmail().trim().toLowerCase(), user);
        lastUpdateAt = System.currentTimeMillis();
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public long getLastUpdateAt() {
        return lastUpdateAt;
    }
}