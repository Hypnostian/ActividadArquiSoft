public class ExternalTokenVerifier {

    private final String endpointUrl;
    private final int timeoutMs;
    private final String audience;

    public ExternalTokenVerifier(String endpointUrl, int timeoutMs, String audience) {
        this.endpointUrl = endpointUrl;
        this.timeoutMs = timeoutMs;
        this.audience = audience;
    }

    /**
     * Token de ejemplo para pruebas:
     * "valid:correo@dominio.com:Nombre Apellido"
     */
    public boolean verify(String token) {
        if (token == null) return false;
        return token.startsWith("valid:");
    }

    public String extractEmail(String token) {
        if (!verify(token)) return null;
        String[] parts = token.split(":", 3);
        return (parts.length >= 2) ? parts[1] : null;
    }

    public String extractName(String token) {
        if (!verify(token)) return null;
        String[] parts = token.split(":", 3);
        return (parts.length == 3) ? parts[2] : null;
    }

    public String getEndpointUrl() {
        return endpointUrl;
    }

    public int getTimeoutMs() {
        return timeoutMs;
    }

    public String getAudience() {
        return audience;
    }
}