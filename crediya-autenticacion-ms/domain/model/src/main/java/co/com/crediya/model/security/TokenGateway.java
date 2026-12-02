package co.com.crediya.model.security;
public interface TokenGateway {
    String generateToken(String email, String role);
}