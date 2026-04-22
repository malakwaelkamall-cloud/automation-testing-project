package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage extends BasePage {
    private final By usernameInput = By.cssSelector("input[type='email'], #email");
    private final By passwordInput = By.cssSelector("input[type='password'], #password");
    private final By loginButton = By.cssSelector("button[type='submit']");
    private final By usernameValidationError = By.xpath("//input[@name='email' or @type='email']/following-sibling::*[contains(text(), 'مطلوب')]");
    private final By passwordValidationError = By.xpath("//input[@name='password' or @type='password']/following-sibling::*[contains(text(), 'مطلوب')]");
    private final By generalError = By.cssSelector(".Toastify__toast, [class*='Toastify'], [class*='error'], [class*='alert'], [class*='text-red']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Login with username: {username}")
    public LoginPage login(String username, String password) {
        wait.until(ExpectedConditions.urlContains("login"));
        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(usernameInput));
        emailField.clear();
        emailField.sendKeys(username);
        type(passwordInput, password);
        clickUsingJS(driver.findElement(loginButton));
        return this;
    }

    @Step("Submit login with empty credentials")
    public LoginPage submitEmptyLogin() {
        wait.until(ExpectedConditions.urlContains("login"));
        wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        clickUsingJS(driver.findElement(loginButton));
        return this;
    }

    @Step("Check invalid login error visibility")
    public boolean isInvalidCredentialsErrorDisplayed() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.presenceOfElementLocated(generalError));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Check username validation visibility")
    public boolean isUsernameValidationDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement error = wait.until(ExpectedConditions.presenceOfElementLocated(usernameValidationError));
            return error.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Check password validation visibility")
    public boolean isPasswordValidationDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement error = wait.until(ExpectedConditions.presenceOfElementLocated(passwordValidationError));
            return error.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}