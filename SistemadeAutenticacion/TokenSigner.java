import java.util.Base64;

public class TokenSigner {

    private final String algorithm;
    private final String secretKey;
    private final String publicKey;

    public TokenSigner(String algorithm, String secretKey, String publicKey) {
        this.algorithm = algorithm;
        this.secretKey = secretKey;
        this.publicKey = publicKey;
    }

    public String sign(String payload) {
        if (payload == null) return null;
        // Simplificación: Base64(payload + secret)
        String raw = payload + "|" + secretKey;
        return Base64.getEncoder().encodeToString(raw.getBytes());
    }

    public boolean verify(String token) {
        if (token == null) return false;
        try {
            byte[] decoded = Base64.getDecoder().decode(token);
            String raw = new String(decoded);
            return raw.endsWith("|" + secretKey);
        } catch (Exception e) {
            return false;
        }
    }

    public String algorithm() {
        return algorithm;
    }

    public String getSecretKey() {
        return secretKey;
    }

    public String getPublicKey() {
        return publicKey;
    }
}