public class TokenSigner {

    private String algorithm;
    private String secretKey;
    private String publicKey;

    public String sign(String payload) {
        return null;
    }

    public boolean verify(String token) {
        return false;
    }

    public String algorithm() {
        return algorithm;
    }
}