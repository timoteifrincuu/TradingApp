package trading.singleton;

import java.util.HashMap;
import java.util.Map;
import trading.models.User;

public class UserManager {
    private static UserManager instance;
    private Map<String, User> users = new HashMap<>();
    private User currentUser; 

    private UserManager() {}

    public static UserManager getInstance() {
        if (instance == null) {
            instance = new UserManager();
        }
        return instance;
    }

    public void register(String username) {
        if (!users.containsKey(username)) {
            users.put(username, new User(username));
            System.out.println("User registered: " + username);
        } else {
            System.out.println("Username already exists.");
        }
    }

    public void login(String username) {
        if (users.containsKey(username)) {
            currentUser = users.get(username);
            System.out.println("User logged in: " + username);
        } else {
            System.out.println("User not found.");
        }
    }

    public User getCurrentUser() {
        return currentUser;
    }
}