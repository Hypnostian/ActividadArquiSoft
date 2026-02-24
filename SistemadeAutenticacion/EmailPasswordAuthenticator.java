public class EmailPasswordAuthenticator implements Authenticator {

    private UserRepository userRepository;
    private PasswordHasher passwordHasher;
    private int minPasswordLength;

    public AuthResult authenticate(Credentials credentials) {
        return null;
    }

    public boolean supports(AuthProvider provider) {
        return false;
    }

    public String name() {
        return "Email/Password";
    }
}