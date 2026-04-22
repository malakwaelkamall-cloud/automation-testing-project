package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CourseDetailsPage;
import pages.CoursesPage;
import pages.HomePage;
import pages.LoginPage;
import utils.ConfigReader;

public class CourseTests extends BaseTest {

    @Test(description = "TC2 - Open course details and validate about section")
    public void openCourseDetails() {
        CoursesPage coursesPage = new HomePage(driver).openAllCourses();
        Assert.assertTrue(coursesPage.hasCourses(), "Expected at least one course card");

        CourseDetailsPage detailsPage = coursesPage.openFirstCourseDetails();
        Assert.assertTrue(detailsPage.isAboutCourseSectionDisplayed(), "Expected 'About Course' section");
    }

    @Test(description = "TC7 - End-to-end login then subscribe course and verify in cart/card")
    public void endToEndSubscribeCourse() {
        String validUsername = ConfigReader.get("valid.username");
        String validPassword = ConfigReader.get("valid.password");

        LoginPage loginPage = new HomePage(driver).openLogin();
        loginPage.login(validUsername, validPassword);

        CoursesPage coursesPage = new HomePage(driver).openAllCourses();
        CartPage cartPage = coursesPage.subscribeToFirstCourse();

        Assert.assertTrue(cartPage.hasAnyCourseInCart(), "Expected selected course to appear in cart/card");
    }

    @Test(description = "TC11 - Verify course card UI includes image, title, instructor and subscribe button")
    public void verifyCourseCardUI() {
        CoursesPage coursesPage = new HomePage(driver).openAllCourses();
        Assert.assertTrue(coursesPage.hasCourses(), "Expected at least one course card");
        Assert.assertTrue(coursesPage.firstCardHasRequiredUI(), "Expected all required fields in first course card");
    }
}
