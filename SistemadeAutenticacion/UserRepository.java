public interface UserRepository {

    User findByEmail(String email);

    boolean existsByEmail(String email);

    void save(User user);
}