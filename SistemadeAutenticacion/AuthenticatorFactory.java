import java.util.List;

public class AuthenticatorFactory {

    private Authenticator google;
    private Authenticator github;
    private Authenticator email;

    public Authenticator getAuthenticator(AuthProvider provider) {
        return null;
    }

    public void register(AuthProvider provider, Authenticator authenticator) {
    }

    public List<AuthProvider> supportedProviders() {
        return null;
    }
}