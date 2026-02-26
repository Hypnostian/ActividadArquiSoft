public class GitHubAuthenticator implements Authenticator {

    private final String clientId;
    private final String clientSecret;
    private final ExternalTokenVerifier tokenVerifier;

    public GitHubAuthenticator(String clientId, String clientSecret, ExternalTokenVerifier tokenVerifier) {
        this.clientId = clientId;
        this.clientSecret = clientSecret;
        this.tokenVerifier = tokenVerifier;
    }

    public AuthResult authenticate(Credentials credentials) {
        if (credentials == null) return AuthResult.fail("Credenciales nulas.");
        if (!supports(credentials.getProvider())) return AuthResult.fail("Proveedor no soportado por GitHubAuthenticator.");

        String token = credentials.getSecret();
        if (!tokenVerifier.verify(token)) return AuthResult.fail("Token GitHub inválido.");

        String email = tokenVerifier.extractEmail(token);
        String name = tokenVerifier.extractName(token);

        if (email == null || email.trim().isEmpty()) return AuthResult.fail("Token sin email.");
        if (name == null || name.trim().isEmpty()) name = "GitHub User";

        return AuthResult.ok("Autenticación GitHub OK", new Session("TEMP", new User("TEMP", email, name, null), "TEMP", "TEMP"));
    }

    public boolean supports(AuthProvider provider) {
        return provider == AuthProvider.GITHUB;
    }

    public String name() {
        return "GitHub";
    }

    public String getClientId() {
        return clientId;
    }

    public String getClientSecret() {
        return clientSecret;
    }

    public ExternalTokenVerifier getTokenVerifier() {
        return tokenVerifier;
    }
}