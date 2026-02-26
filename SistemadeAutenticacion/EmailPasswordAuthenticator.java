public class EmailPasswordAuthenticator implements Authenticator {

    private final UserRepository userRepository;
    private final PasswordHasher passwordHasher;
    private final int minPasswordLength;

    public EmailPasswordAuthenticator(UserRepository userRepository, PasswordHasher passwordHasher, int minPasswordLength) {
        this.userRepository = userRepository;
        this.passwordHasher = passwordHasher;
        this.minPasswordLength = minPasswordLength;
    }

    public AuthResult authenticate(Credentials credentials) {
        if (credentials == null) return AuthResult.fail("Credenciales nulas.");
        if (!supports(credentials.getProvider())) return AuthResult.fail("Proveedor no soportado por EmailPasswordAuthenticator.");

        String email = credentials.getIdentifier();
        String rawPassword = credentials.getSecret();

        if (email == null || email.trim().isEmpty()) return AuthResult.fail("Email vacío.");
        if (rawPassword == null || rawPassword.length() < minPasswordLength) {
            return AuthResult.fail("Password inválido (muy corto).");
        }

        User user = userRepository.findByEmail(email);
        if (user == null) return AuthResult.fail("Usuario no existe.");

        if (!passwordHasher.matches(rawPassword, user.getPasswordHash())) {
            return AuthResult.fail("Credenciales incorrectas.");
        }

        return AuthResult.ok("Autenticación Email/Password OK", new Session("TEMP", user, "TEMP", "TEMP"));
    }

    public boolean supports(AuthProvider provider) {
        return provider == AuthProvider.EMAIL_PASSWORD;
    }

    public String name() {
        return "Email/Password";
    }

    public UserRepository getUserRepository() {
        return userRepository;
    }

    public PasswordHasher getPasswordHasher() {
        return passwordHasher;
    }

    public int getMinPasswordLength() {
        return minPasswordLength;
    }
}