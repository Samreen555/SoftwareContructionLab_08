package mail;

public interface AuthenticationService {
    boolean login(String username);
    void logout(String username);
    boolean isLoggedIn(String username);
    boolean userExists(String username);
}