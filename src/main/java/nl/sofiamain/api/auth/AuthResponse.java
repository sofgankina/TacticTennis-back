package nl.sofiamain.api.auth;

public record AuthResponse(String username, boolean result, String statusLine) {
}
