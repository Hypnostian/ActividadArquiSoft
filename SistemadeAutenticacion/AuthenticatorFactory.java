import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AuthenticatorFactory {

    private final Map<AuthProvider, Authenticator> registry;
    private Authenticator google;
    private Authenticator github;
    private Authenticator email;

    public AuthenticatorFactory() {
        this.registry = new HashMap<>();
    }

    public Authenticator getAuthenticator(AuthProvider provider) {
        if (provider == null) return null;
        return registry.get(provider);
    }

    public void register(AuthProvider provider, Authenticator authenticator) {
        if (provider == null || authenticator == null) return;
        registry.put(provider, authenticator);

        // Solo para mantener atributos visibles en UML
        if (provider == AuthProvider.GOOGLE) google = authenticator;
        if (provider == AuthProvider.GITHUB) github = authenticator;
        if (provider == AuthProvider.EMAIL_PASSWORD) email = authenticator;
    }

    public List<AuthProvider> supportedProviders() {
        return new ArrayList<>(registry.keySet());
    }

    public Authenticator getGoogle() { return google; }
    public Authenticator getGithub() { return github; }
    public Authenticator getEmail() { return email; }
}