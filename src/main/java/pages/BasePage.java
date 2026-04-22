package pages;

import io.qameta.allure.Step;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        // زيادة مدة الانتظار لـ 20 ثانية لضمان التعامل مع بطء الموقع
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    protected void clickUsingJS(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    @Step("Wait for visibility: {locator}")
    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    @Step("Wait for clickability: {locator}")
    protected WebElement clickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    @Step("Click on: {locator}")
    protected void click(By locator) {
        try {
            clickable(locator).click();
        } catch (Exception e) {
            // محاولة الضغط عن طريق JavaScript في حال فشل الضغط العادي (Interception)
            clickUsingJS(driver.findElement(locator));
        }
    }

    @Step("Type text in: {locator}")
    protected void type(By locator, String text) {
        WebElement element = visible(locator);
        element.clear();
        element.sendKeys(text);
    }

    @Step("Check HTML5 Validation state for: {locator}")
    protected boolean isHtml5ValidationActive(By locator) {
        try {
            WebElement element = driver.findElement(locator);
            return (Boolean) ((JavascriptExecutor) driver)
                .executeScript("return !arguments[0].checkValidity()", element);
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Scroll to: {locator}")
    protected void scrollTo(By locator) {
        WebElement element = visible(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
    }

    @Step("Check visibility: {locator}")
    protected boolean isDisplayed(By locator) {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
        } catch (Exception ignored) {
            return false;
        }
    }
}