public class Session {

    private final String sessionId;
    private final User user;
    private final String accessToken;
    private final String refreshToken;

    public Session(String sessionId, User user, String accessToken, String refreshToken) {
        this.sessionId = sessionId;
        this.user = user;
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
    }

    public String getSessionId() {
        return sessionId;
    }

    public User getUser() {
        return user;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public String getRefreshToken() {
        return refreshToken;
    }
}