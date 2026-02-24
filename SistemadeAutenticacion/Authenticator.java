public interface Authenticator {

    AuthResult authenticate(Credentials credentials);

    boolean supports(AuthProvider provider);

    String name();
}