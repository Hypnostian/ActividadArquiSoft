public class TokenService {

    private final String issuer;
    private final int expirationMinutes;
    private final TokenSigner signer;

    public TokenService(String issuer, int expirationMinutes, TokenSigner signer) {
        this.issuer = issuer;
        this.expirationMinutes = expirationMinutes;
        this.signer = signer;
    }

    public String generateAccessToken(User user) {
        if (user == null) return null;
        String payload = "iss=" + issuer + ";sub=" + user.getId() + ";email=" + user.getEmail()
                + ";expMin=" + expirationMinutes + ";type=access";
        return signer.sign(payload);
    }

    public String generateRefreshToken(User user) {
        if (user == null) return null;
        String payload = "iss=" + issuer + ";sub=" + user.getId() + ";email=" + user.getEmail()
                + ";type=refresh";
        return signer.sign(payload);
    }

    public boolean validate(String token) {
        return signer.verify(token);
    }

    public String getIssuer() {
        return issuer;
    }

    public int getExpirationMinutes() {
        return expirationMinutes;
    }

    public TokenSigner getSigner() {
        return signer;
    }
}