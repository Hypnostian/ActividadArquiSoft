public class GitHubAuthenticator implements Authenticator {

    private String clientId;
    private String clientSecret;
    private ExternalTokenVerifier tokenVerifier;

    public AuthResult authenticate(Credentials credentials) {
        return null;
    }

    public boolean supports(AuthProvider provider) {
        return false;
    }

    public String name() {
        return "GitHub";
    }
}