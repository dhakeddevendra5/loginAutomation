package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.LoginPage;

public class LoginPageTest extends BaseTest {
    private LoginPage loginPage;

    @BeforeMethod
    public void pageSetup() {
        loginPage = new LoginPage(driver);
    }

    @Test
    public void testLoginButtonEnabledWhenFieldsAreEmpty() {
        // Adjust this if the UI should disable the button; by default, Janitri login is enabled.
        Assert.assertTrue(loginPage.isLoginButtonEnabled(),
            "Login button should be enabled if fields are empty (per actual UI logic)");
    }

    @Test
    public void testPasswordMaskedButton() {
        Assert.assertEquals(loginPage.getPasswordInputType(), "password", 
            "Password field should be masked");
        loginPage.togglePasswordVisibility();
        Assert.assertEquals(loginPage.getPasswordInputType(), "text", 
            "Password field should be visible after toggle");
    }

    @Test
    public void testInvalidLoginShowErrorMsg() {
        loginPage.enterUserId("invalidUser");
        loginPage.enterPassword("invalidPass");
        loginPage.clickLogin();
        String error = loginPage.getErrorMessage();
        System.out.println("Error shown: [" + error + "]");
        Assert.assertTrue(error.length() > 0, "An error message should appear for invalid login");
        // Optionally, check for exact text:
        Assert.assertTrue(error.contains("Invalid Credentials"), 
            "Error message should contain 'Invalid Credentials'");
    }

    @Test
    public void testPresenceOfElements() {
        Assert.assertTrue(loginPage.isUserIdPresent(), "User ID field is missing");
        Assert.assertTrue(loginPage.isPasswordPresent(), "Password field is missing");
        Assert.assertTrue(loginPage.isPasswordTogglePresent(), "Password visibility toggle is missing");
    }
}
