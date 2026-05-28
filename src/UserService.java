import java.util.HashMap;
import java.util.Map;

public class UserService {
    Map<String, User> users = new HashMap<>();
    private User currentUser = null;

    public boolean registerUser(String password, String username, String email,
                                String fullname, String contact) {
        if(users.containsKey(username)) {
            System.out.println("Username already in use......");
            return false;
        }
        User user = new User(password, username, email, fullname, contact);
        users.put(username, user);
        System.out.println("User registered successfully......");
        return true;
    }

    public boolean loginUser(String username, String password) {
        if(!users.containsKey(username)) {
            System.out.println("Username not in use......");
            return false;
        }
        User user = users.get(username);
        if(!user.getPassword().trim().equals(password.trim())) {
            System.out.println("Invalid password......");
            return false;
        }
        currentUser = user;
        return true;
    }

    public void logoutUser() {
        if(currentUser == null) {
            System.out.println("Logged out successfully......");
        }
        currentUser = null;
    }

    public boolean isLoggedIn() {
        return currentUser != null;
    }

    public User getCurrentUser() {
        return currentUser;
    }
}
