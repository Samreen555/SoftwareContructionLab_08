package mail;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class SimpleAuthService implements AuthenticationService {
    private final Set<String> loggedInUsers = ConcurrentHashMap.newKeySet();
    private final Set<String> registeredUsers = ConcurrentHashMap.newKeySet();

    public SimpleAuthService() {
        registeredUsers.add("alice");
        registeredUsers.add("bob");
        registeredUsers.add("charlie");
        registeredUsers.add("diana");
    }

    @Override
    public boolean login(String username) {
        if (username == null || username.isBlank() || !registeredUsers.contains(username)) {
            return false;
        }
        loggedInUsers.add(username);
        return true;
    }

    @Override
    public void logout(String username) {
        loggedInUsers.remove(username);
    }

    @Override
    public boolean isLoggedIn(String username) {
        return loggedInUsers.contains(username);
    }

    @Override
    public boolean userExists(String username) {
        return registeredUsers.contains(username);
    }

    public void registerUser(String username) {
        if (username != null && !username.isBlank()) {
            registeredUsers.add(username);
        }
    }
}