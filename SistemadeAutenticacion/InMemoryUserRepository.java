import java.util.Map;

public class InMemoryUserRepository implements UserRepository {

    private Map<String, User> usersByEmail;
    private long createdAt;
    private long lastUpdateAt;

    public User findByEmail(String email) {
        return null;
    }

    public boolean existsByEmail(String email) {
        return false;
    }

    public void save(User user) {
    }
}