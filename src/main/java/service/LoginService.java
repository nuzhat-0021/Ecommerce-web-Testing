package service;

public class LoginService {
    public static boolean isLoggedIn = false;

    public boolean login(String username, String password) {
        if (username == null || password == null) {
            return false;
        }
        String storedPassword = RegistrationService.registeredUsers.get(username);
        if (storedPassword != null && storedPassword.equals(password)) {
            isLoggedIn = true;
            return true;
        }
        return false;
    }
}