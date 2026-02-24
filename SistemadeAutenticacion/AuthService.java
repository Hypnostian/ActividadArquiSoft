public class AuthService {

    private AuthenticatorFactory authenticatorFactory;
    private UserRepository userRepository;
    private TokenService tokenService;

    public AuthResult login(AuthProvider provider, Credentials credentials) {
        return null;
    }

    public void logout(String sessionId) {
    }

    public AuthResult refreshToken(String refreshToken) {
        return null;
    }
}