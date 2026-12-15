package service;

public class LogoutService {
    public boolean logout() {
        if (LoginService.isLoggedIn) {
            LoginService.isLoggedIn = false;
            return true;
        }
        return false; // Cannot log out if no user is logged in
    }
}