package tests;

import base.BaseTest;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SignupPage;

public class SearchAndNavigationTests extends BaseTest {

    @Test(description = "TC1 - Search with Arabic keyword and validate results")
    public void searchWithValidKeyword() {
        driver.get("https://eyouthlearning.com/ar/courses");

        By searchInput = By.cssSelector("input[type='search']");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(searchInput));
        input.clear();
        input.sendKeys("كيف تنضم إلى البنك");
        input.sendKeys(org.openqa.selenium.Keys.ENTER);

        String pageTitle = driver.getTitle();
        Assert.assertTrue(
            pageTitle.contains("كيف تنضم إلى البنك"),
            "Page title should contain 'كيف تنضم إلى البنك'. Actual: " + pageTitle
        );
    }

    @Test(description = "TC3 - Open registration page and verify URL")
    public void openRegistrationPage() {
        SignupPage signupPage = new HomePage(driver).openJoinUs();
        Assert.assertNotNull(signupPage, "Signup page object should be created");
        
        String url = driver.getCurrentUrl();
        Assert.assertTrue(
                url.contains("/signup"),
                "URL should contain /signup. Actual: " + url);
    }
}