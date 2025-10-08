package bookstore.services;

import bookstore.dao.UserDAO;
import bookstore.models.User;

public class AuthService {
    private final UserDAO userDAO = new UserDAO();

    public boolean register(String username, String password, String role) {
        if (userDAO.userExists(username)) {
            System.out.println("User already exists!");
            return false;
        }
        User user = new User(0, username, password, role);
        return userDAO.registerUser(user);
    }

    public User login(String username, String password) {
        if (username == null || password == null)
            return null;
        username = username.trim();
        password = password.trim();
        User user = userDAO.loginUser(username, password);
        if (user == null) {
            System.out.println("[AuthService] Failed login for '" + username + "'");
        } else {
            System.out.println("[AuthService] Successful login for '" + username + "' as " + user.getRole());
        }
        return user;
    }
}
