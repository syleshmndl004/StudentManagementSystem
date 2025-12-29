package auth;

public class AuthService {
    private final UserDAO userDAO = new UserDAO();

    public AuthService() {
        // Seed a default admin user for demo purposes
        if (userDAO.findByUsername("admin") == null) {
            userDAO.saveUser(new User(1, "admin", "admin123"));
        }
    }

    public boolean authenticate(String username, String password) {
        User user = userDAO.findByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            return true;
        }
        return false;
    }

    public boolean changePassword(int userId, String oldPassword, String newPassword) {
        User user = userDAO.getUserById(userId);
        if (user == null) return false;
        if (!user.getPassword().equals(oldPassword)) return false;
        return userDAO.updatePassword(userId, newPassword);
    }
}
