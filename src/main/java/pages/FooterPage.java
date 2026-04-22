package pages;

import io.qameta.allure.Step;
import java.time.Duration;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FooterPage extends BasePage {
    private final By facebookIcon = By.cssSelector("footer a[href*='facebook.com']");
    private final By linkedInIcon = By.cssSelector("footer a[href*='linkedin.com']");
    private final By youtubeIcon = By.cssSelector("footer a[href*='youtube.com']");

    public FooterPage(WebDriver driver) {
        super(driver);
    }

    private void waitForSocialNavigationOrNewTab(Set<String> oldWindows, String urlHint) {
        String hint = urlHint.toLowerCase();
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until((ExpectedCondition<Boolean>) wd -> {
                    if (wd == null) return false;
                    try {
                        if (wd.getWindowHandles().size() > oldWindows.size()) return true;
                        String url = wd.getCurrentUrl();
                        return url != null && url.toLowerCase().contains(hint);
                    } catch (Exception ex) {
                        return false;
                    }
                });
    }

    private void switchToNewTabIfOpened(String previousWindow, Set<String> oldWindows) {
        if (driver.getWindowHandles().size() <= oldWindows.size()) return;
        for (String window : driver.getWindowHandles()) {
            if (!window.equals(previousWindow)) {
                driver.switchTo().window(window);
                return;
            }
        }
    }

    @Step("Open Facebook from footer")
    public void openFacebook() {
        String currentWindow = driver.getWindowHandle();
        Set<String> oldWindows = driver.getWindowHandles();
        try {
            scrollTo(facebookIcon);
            WebElement el = wait.until(ExpectedConditions.presenceOfElementLocated(facebookIcon));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
        } catch (Exception e) {
            ((JavascriptExecutor) driver)
                    .executeScript("var links = document.querySelectorAll('footer a[href*=\"facebook\"]');" + "if(links.length > 0) links[0].click();");
        }
        waitForSocialNavigationOrNewTab(oldWindows, "facebook");
        switchToNewTabIfOpened(currentWindow, oldWindows);
    }

    @Step("Open LinkedIn from footer")
    public void openLinkedIn() {
        String currentWindow = driver.getWindowHandle();
        Set<String> oldWindows = driver.getWindowHandles();
        try {
            scrollTo(linkedInIcon);
            WebElement el = wait.until(ExpectedConditions.presenceOfElementLocated(linkedInIcon));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
        } catch (Exception e) {
            ((JavascriptExecutor) driver)
                    .executeScript("var links = document.querySelectorAll('footer a[href*=\"linkedin\"]');" + "if(links.length > 0) links[0].click();");
        }
        waitForSocialNavigationOrNewTab(oldWindows, "linkedin");
        switchToNewTabIfOpened(currentWindow, oldWindows);
    }

    @Step("Open YouTube from footer in new tab")
    public void openYouTubeInNewTab() {
        String currentWindow = driver.getWindowHandle();
        Set<String> oldWindows = driver.getWindowHandles();
        scrollTo(youtubeIcon);
        WebElement el = wait.until(ExpectedConditions.presenceOfElementLocated(youtubeIcon));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
        waitForSocialNavigationOrNewTab(oldWindows, "youtube");
        switchToNewTabIfOpened(currentWindow, oldWindows);
    }
}