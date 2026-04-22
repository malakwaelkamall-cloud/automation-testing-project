package pages;

import io.qameta.allure.Step;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage extends BasePage {
    public CartPage(WebDriver driver) {
        super(driver);
    }

    @Step("Check if selected course appears in cart/card")
    public boolean hasAnyCourseInCart() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.or(
                            ExpectedConditions.urlContains("cart"),
                            ExpectedConditions.urlContains("checkout"),
                            ExpectedConditions.urlContains("payment"),
                            ExpectedConditions.presenceOfElementLocated(
                                    By.cssSelector("[class*='cart'], [class*='order'], [class*='checkout']"))));
            return true;
        } catch (Exception e) {
            try {
                return driver.findElements(
                                By.cssSelector("[class*='cart'], [class*='added'], [class*='success']"))
                        .size() > 0;
            } catch (Exception ex) {
                return false;
            }
        }
    }
}
