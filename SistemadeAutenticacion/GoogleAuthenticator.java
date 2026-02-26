public class GoogleAuthenticator implements Authenticator {

    private final String clientId;
    private final String clientSecret;
    private final ExternalTokenVerifier tokenVerifier;

    public GoogleAuthenticator(String clientId, String clientSecret, ExternalTokenVerifier tokenVerifier) {
        this.clientId = clientId;
        this.clientSecret = clientSecret;
        this.tokenVerifier = tokenVerifier;
    }

    public AuthResult authenticate(Credentials credentials) {
        if (credentials == null) return AuthResult.fail("Credenciales nulas.");
        if (!supports(credentials.getProvider())) return AuthResult.fail("Proveedor no soportado por GoogleAuthenticator.");

        String token = credentials.getSecret();
        if (!tokenVerifier.verify(token)) return AuthResult.fail("Token Google inválido.");

        String email = tokenVerifier.extractEmail(token);
        String name = tokenVerifier.extractName(token);

        if (email == null || email.trim().isEmpty()) return AuthResult.fail("Token sin email.");
        if (name == null || name.trim().isEmpty()) name = "Google User";

        // Aquí solo autenticamos. La creación de sesión la hace AuthService.
        return AuthResult.ok("Autenticación Google OK", new Session("TEMP", new User("TEMP", email, name, null), "TEMP", "TEMP"));
    }

    public boolean supports(AuthProvider provider) {
        return provider == AuthProvider.GOOGLE;
    }

    public String name() {
        return "Google";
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