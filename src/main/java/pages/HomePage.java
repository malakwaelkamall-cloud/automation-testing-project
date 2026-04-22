package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {
    private final By searchInput = By.cssSelector("input[type='search']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    @Step("Search for keyword: {keyword}")
    public HomePage searchFor(String keyword) {
        type(searchInput, keyword);
        visible(searchInput).sendKeys(org.openqa.selenium.Keys.ENTER);
        return this;
    }

    @Step("Open all courses page")
    public CoursesPage openAllCourses() {
        // استخدام driver.get بدل JS عشان نتجنب الـ renderer timeout
        driver.get("https://eyouthlearning.com/ar/courses");
        wait.until(ExpectedConditions.urlContains("/courses"));
        return new CoursesPage(driver);
    }

    @Step("Open registration page")
    public SignupPage openJoinUs() {
        driver.get("https://eyouthlearning.com/ar/auth/register");
        wait.until(ExpectedConditions.urlContains("register"));
        return new SignupPage(driver);
    }

    @Step("Open login page")
    public LoginPage openLogin() {
        driver.get("https://eyouthlearning.com/ar/auth/login");
        wait.until(ExpectedConditions.urlContains("login"));
        return new LoginPage(driver);
    }
}