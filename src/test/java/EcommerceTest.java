import org.testng.Assert;
import org.testng.annotations.Test;
import service.LoginService;
import service.LogoutService;
import service.ProductService;
import service.RegistrationService;

public class EcommerceTest {

    RegistrationService registrationService = new RegistrationService();
    LoginService loginService = new LoginService();
    ProductService productService = new ProductService();
    LogoutService logoutService = new LogoutService();

    @Test(priority = 1)
    public void testRegistration() {
        boolean isRegistered = registrationService.registerUser("nuzhat", "pass123");
        Assert.assertTrue(isRegistered, "New user should register successfully");

        boolean isDuplicate = registrationService.registerUser("nuzhat", "pass123");
        Assert.assertFalse(isDuplicate, "Duplicate username should not register");
    }

    @Test(priority = 2)
    public void testLogin() {
        boolean validLogin = loginService.login("nuzhat", "pass123");
        Assert.assertTrue(validLogin, "Login should succeed with registered credentials");

        boolean invalidLogin = loginService.login("nuzhat", "wrongpass");
        Assert.assertFalse(invalidLogin, "Login should fail with wrong password");
    }

    @Test(priority = 3)
    public void testProducts() {
        Assert.assertEquals(productService.getProductCount(), 4, "Catalog should contain 4 products");
        Assert.assertTrue(productService.isProductAvailable("Laptop"), "Laptop should be available");
        Assert.assertFalse(productService.isProductAvailable("Smartwatch"), "Smartwatch should not be available");
    }

    @Test(priority = 4)
    public void testLogout() {
        boolean loggedOut = logoutService.logout();
        Assert.assertTrue(loggedOut, "Active user should log out successfully");
        Assert.assertFalse(LoginService.isLoggedIn, "Session flag should be false after logout");
    }
}