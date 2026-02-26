public class User {

    private final String id;
    private final String email;
    private final String fullName;
    // Para soportar EMAIL_PASSWORD (sin crear más clases)
    private final String passwordHash;

    public User(String id, String email, String fullName, String passwordHash) {
        this.id = id;
        this.email = email;
        this.fullName = fullName;
        this.passwordHash = passwordHash;
    }

    public String getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPasswordHash() {
        return passwordHash;
    }
}