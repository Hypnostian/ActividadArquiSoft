public class TokenService {

    private String issuer;
    private int expirationMinutes;
    private TokenSigner signer;

    public String generateAccessToken(User user) {
        return null;
    }

    public String generateRefreshToken(User user) {
        return null;
    }

    public boolean validate(String token) {
        return false;
    }
}