public class ExternalTokenVerifier {

    private String endpointUrl;
    private int timeoutMs;
    private String audience;

    public boolean verify(String token) {
        return false;
    }

    public String extractEmail(String token) {
        return null;
    }

    public String extractName(String token) {
        return null;
    }
}