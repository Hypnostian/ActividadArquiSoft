public class AuthResult {

    private final boolean success;
    private final String message;
    private final Session session;

    public AuthResult(boolean success, String message, Session session) {
        this.success = success;
        this.message = message;
        this.session = session;
    }

    public static AuthResult ok(String message, Session session) {
        return new AuthResult(true, message, session);
    }

    public static AuthResult fail(String message) {
        return new AuthResult(false, message, null);
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public Session getSession() {
        return session;
    }
}