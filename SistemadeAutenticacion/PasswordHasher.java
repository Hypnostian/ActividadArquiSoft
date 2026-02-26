import java.security.MessageDigest;
import java.util.Base64;

public class PasswordHasher {

    private final String algorithm;
    private final int saltLength;
    private final int iterations;

    public PasswordHasher(String algorithm, int saltLength, int iterations) {
        this.algorithm = algorithm;
        this.saltLength = saltLength;
        this.iterations = iterations;
    }

    public String hash(String rawPassword) {
        if (rawPassword == null) return null;
        String input = rawPassword + "|saltLen=" + saltLength;

        try {
            MessageDigest md = MessageDigest.getInstance(algorithm);
            byte[] out = input.getBytes("UTF-8");

            for (int i = 0; i < Math.max(1, iterations); i++) {
                out = md.digest(out);
            }

            return Base64.getEncoder().encodeToString(out);
        } catch (Exception e) {
            // En un sistema real se manejaría mejor; aquí mantenemos simple para BlueJ
            return null;
        }
    }

    public boolean matches(String rawPassword, String hashed) {
        if (rawPassword == null || hashed == null) return false;
        String computed = hash(rawPassword);
        return hashed.equals(computed);
    }

    public boolean needsRehash(String hashed) {
        // Simplificación: si cambian parámetros del hasher, en real habría lógica adicional.
        return hashed == null || hashed.isEmpty();
    }

    public String getAlgorithm() {
        return algorithm;
    }

    public int getSaltLength() {
        return saltLength;
    }

    public int getIterations() {
        return iterations;
    }
}