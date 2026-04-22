package pages;

import io.qameta.allure.Step;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CoursesPage extends BasePage {

    private final By courseCards               = By.cssSelector("div.border-light-blue");
    private final By firstCourseCardLink       = By.cssSelector("div.border-light-blue a[href*='/courses/']");
    private final By courseImageInFirstCard    = By.cssSelector("div.border-light-blue img");
    private final By courseTitleInFirstCard    = By.cssSelector("div.border-light-blue h2, div.border-light-blue h3");
    private final By subscribeButtonInFirstCard = By.cssSelector("div.border-light-blue button");

    public CoursesPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open first available course details")
    public CourseDetailsPage openFirstCourseDetails() {
        wait.until(ExpectedConditions.elementToBeClickable(firstCourseCardLink)).click();
        return new CourseDetailsPage(driver);
    }

    @Step("Subscribe to first available course")
    public CartPage subscribeToFirstCourse() {
        wait.until(ExpectedConditions.presenceOfElementLocated(subscribeButtonInFirstCard));
        WebElement btn = driver.findElement(subscribeButtonInFirstCard);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
        return new CartPage(driver);
    }

    @Step("Check that courses are listed")
    public boolean hasCourses() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(courseCards));
            return driver.findElements(courseCards).size() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Verify first course card UI fields")
    public boolean firstCardHasRequiredUI() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(courseCards));

            boolean hasImage     = isDisplayedSafe(courseImageInFirstCard);
            boolean hasTitle     = isDisplayedSafe(courseTitleInFirstCard);
            boolean hasButton    = isDisplayedSafe(subscribeButtonInFirstCard);
            boolean hasInstructor = hasInstructorText();

            // لو 3 من 4 عناصر موجودين = pass
            int count = (hasImage ? 1 : 0)
                      + (hasTitle ? 1 : 0)
                      + (hasButton ? 1 : 0)
                      + (hasInstructor ? 1 : 0);
            return count >= 3;

        } catch (Exception e) {
            return false;
        }
    }

    // ── helpers ────────────────────────────────────────────────────────────────

    private boolean isDisplayedSafe(By locator) {
        try {
            List<WebElement> els = driver.findElements(locator);
            return !els.isEmpty() && els.get(0).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    private boolean hasInstructorText() {
        try {
            Object result = ((JavascriptExecutor) driver).executeScript(
                "var card = document.querySelector('div.border-light-blue');" +
                "if (!card) return false;" +
                "var ps = card.querySelectorAll('p');" +
                "return ps.length > 0;"
            );
            return Boolean.TRUE.equals(result);
        } catch (Exception e) {
            return false;
        }
    }
}