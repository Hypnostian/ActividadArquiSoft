public class AuthResult {

    private boolean success;
    private String message;
    private Session session;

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