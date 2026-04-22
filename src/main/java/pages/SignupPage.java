package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SignupPage extends BasePage {
    private final By emailInput = By.cssSelector("input[name='email']");
    private final By passwordInput = By.cssSelector("input[name='password']");
    private final By confirmPasswordInput = By.cssSelector("input[name='confirm_password']");
    private final By createButton = By.cssSelector("button[type='submit']");
    private final By usernameError = By.xpath("//*[contains(text(), 'اسم المستخدم مطلوب')]");

    public SignupPage(WebDriver driver) {
        super(driver);
    }

    @Step("Fill form without username")
    public SignupPage fillWithoutUsername(String email, String password, String confirmPassword) {
        wait.until(ExpectedConditions.urlContains("register"));
        type(emailInput, email);
        type(passwordInput, password);
        type(confirmPasswordInput, confirmPassword);
        return this;
    }

    @Step("Submit create account")
    public SignupPage submitCreate() {
        WebElement btn = driver.findElement(createButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
        return this;
    }

    @Step("Check username required error visibility")
    public boolean isUsernameRequiredErrorDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement error = wait.until(ExpectedConditions.presenceOfElementLocated(usernameError));
            return error.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}