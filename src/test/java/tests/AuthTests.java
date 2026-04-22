package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import pages.SignupPage;
import utils.ConfigReader;

public class AuthTests extends BaseTest {

    @Test(description = "TC4 - Register with empty username and validate error")
    public void registerWithEmptyUsername() {
        SignupPage signupPage = new HomePage(driver).openJoinUs();
        signupPage
                .fillWithoutUsername("automation.user@example.com", "StrongPass123", "StrongPass123")
                .submitCreate();

        Assert.assertTrue(signupPage.isUsernameRequiredErrorDisplayed(), "Expected username required error");
    }

    @Test(description = "TC5 - Login with invalid credentials")
    public void loginWithInvalidCredentials() {
        String invalidUsername = ConfigReader.get("invalid.username");
        String invalidPassword = ConfigReader.get("invalid.password");

        LoginPage loginPage = new HomePage(driver).openLogin();
        loginPage.login(invalidUsername, invalidPassword);

        Assert.assertTrue(loginPage.isInvalidCredentialsErrorDisplayed(), "Expected invalid credentials error");
    }

    @Test(description = "TC6 - Login with empty fields and validate messages")
    public void loginWithEmptyFields() {
        LoginPage loginPage = new HomePage(driver).openLogin();
        loginPage.submitEmptyLogin();

        Assert.assertTrue(loginPage.isUsernameValidationDisplayed(), "Expected username required validation");
        Assert.assertTrue(loginPage.isPasswordValidationDisplayed(), "Expected password required validation");
    }
}
