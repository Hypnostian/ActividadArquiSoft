import java.util.UUID;

public class AuthService {

    private final AuthenticatorFactory authenticatorFactory;
    private final UserRepository userRepository;
    private final TokenService tokenService;

    public AuthService(AuthenticatorFactory authenticatorFactory, UserRepository userRepository, TokenService tokenService) {
        this.authenticatorFactory = authenticatorFactory;
        this.userRepository = userRepository;
        this.tokenService = tokenService;
    }

    public AuthResult login(AuthProvider provider, Credentials credentials) {
        if (provider == null) return AuthResult.fail("Proveedor nulo.");
        if (credentials == null) return AuthResult.fail("Credenciales nulas.");

        Authenticator authenticator = authenticatorFactory.getAuthenticator(provider);
        if (authenticator == null) return AuthResult.fail("No hay autenticador registrado para: " + provider);

        AuthResult auth = authenticator.authenticate(credentials);
        if (!auth.isSuccess()) return auth;

        // El autenticador devuelve un "user" temporal o real. Aquí normalizamos.
        User authenticatedUser = auth.getSession().getUser();
        if (authenticatedUser == null) return AuthResult.fail("Autenticación sin usuario.");

        // En proveedores externos, si no existe, lo creamos (ejemplo simple)
        User inDb = userRepository.findByEmail(authenticatedUser.getEmail());
        if (inDb == null) {
            String newId = UUID.randomUUID().toString();
            User newUser = new User(newId, authenticatedUser.getEmail(), authenticatedUser.getFullName(), authenticatedUser.getPasswordHash());
            userRepository.save(newUser);
            inDb = newUser;
        }

        String access = tokenService.generateAccessToken(inDb);
        String refresh = tokenService.generateRefreshToken(inDb);
        String sessionId = UUID.randomUUID().toString();

        Session session = new Session(sessionId, inDb, access, refresh);
        return AuthResult.ok("Login OK con " + authenticator.name(), session);
    }

    public void logout(String sessionId) {
        // En un sistema real, invalidas sesión/tokens en un store.
        // Aquí se deja simple por requisitos de BlueJ.
    }

    public AuthResult refreshToken(String refreshToken) {
        if (refreshToken == null || refreshToken.trim().isEmpty()) return AuthResult.fail("Refresh token vacío.");
        if (!tokenService.validate(refreshToken)) return AuthResult.fail("Refresh token inválido.");

        // Simplificación: si valida, solo confirmamos. En real extraerías el usuario del token.
        return AuthResult.ok("Refresh token válido (demo).", null);
    }
}