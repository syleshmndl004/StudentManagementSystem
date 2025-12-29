package auth;

import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;

public class UserDAO {
    @SuppressWarnings("unused")
	private Connection connection;
    private final Map<Integer, User> usersById = new HashMap<>();
    private final Map<String, User> usersByUsername = new HashMap<>();

    public User findByUsername(String username) {
        return usersByUsername.get(username);
    }

    public boolean saveUser(User user) {
        if (user == null || user.getUsername() == null) return false;
        if (usersByUsername.containsKey(user.getUsername())) return false; // prevent duplicate username
        usersById.put(user.getUserId(), user);
        usersByUsername.put(user.getUsername(), user);
        return true;
    }

    public boolean updatePassword(int userId, String newPassword) {
        User user = usersById.get(userId);
        if (user == null) return false;
        user.setPassword(newPassword);
        return true;
    }

    public boolean deleteUser(int userId) {
        User user = usersById.remove(userId);
        if (user == null) return false;
        usersByUsername.remove(user.getUsername());
        return true;
    }

    // Helper: not part of spec, used by service
    public User getUserById(int userId) {
        return usersById.get(userId);
    }
}
