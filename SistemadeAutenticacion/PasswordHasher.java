public class PasswordHasher {

    private String algorithm;
    private int saltLength;
    private int iterations;

    public String hash(String rawPassword) {
        return null;
    }

    public boolean matches(String rawPassword, String hashed) {
        return false;
    }

    public boolean needsRehash(String hashed) {
        return false;
    }
}