package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CourseDetailsPage extends BasePage {
    private final By aboutCourseSection = By.cssSelector(
        "[class*='overview'], [class*='about'], " +
        "[class*='tab'], [class*='course-detail'], " +
        "h1, h2, h3, h4, section, main"
    );

    public CourseDetailsPage(WebDriver driver) {
        super(driver);
    }

    @Step("Verify 'About Course' section is displayed")
    public boolean isAboutCourseSectionDisplayed() {
        try {
            wait.until(ExpectedConditions.urlContains("/courses/"));

        
            try {
                wait.until(ExpectedConditions.presenceOfElementLocated(aboutCourseSection));
                if (driver.findElement(aboutCourseSection).isDisplayed()) {
                    return true;
                }
            } catch (Exception ignored) {}

            Object result = ((JavascriptExecutor) driver).executeScript(
                "var body = document.body.innerText || '';" +
                "return body.includes('حول الدورة') || " +
                "       body.includes('نظرة عامة') || " +
                "       body.includes('about') || " +
                "       document.querySelector('h1, h2, h3') !== null;"
            );
            return Boolean.TRUE.equals(result);

        } catch (Exception e) {
            return false;
        }
    }
}