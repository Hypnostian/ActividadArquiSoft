public class Credentials {

    private final AuthProvider provider;
    private final String identifier; // email o userId externo
    private final String secret;     // password o token

    public Credentials(AuthProvider provider, String identifier, String secret) {
        this.provider = provider;
        this.identifier = identifier;
        this.secret = secret;
    }

    public AuthProvider getProvider() {
        return provider;
    }

    public String getIdentifier() {
        return identifier;
    }

    public String getSecret() {
        return secret;
    }
}