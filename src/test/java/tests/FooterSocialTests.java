package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FooterPage;

public class FooterSocialTests extends BaseTest {

    @Test(description = "TC8 - Verify footer Facebook link")
    public void verifyFacebookLink() {
        FooterPage footerPage = new FooterPage(driver);
        footerPage.openFacebook();
        Assert.assertTrue(driver.getCurrentUrl().contains("facebook.com"), "Expected Facebook URL");
    }

    @Test(description = "TC9 - Verify footer LinkedIn link")
    public void verifyLinkedInLink() {
        FooterPage footerPage = new FooterPage(driver);
        footerPage.openLinkedIn();
        Assert.assertTrue(driver.getCurrentUrl().contains("linkedin.com"), "Expected LinkedIn URL");
    }

    @Test(description = "TC10 - Verify footer YouTube link opens in new tab")
    public void verifyYouTubeLink() {
        FooterPage footerPage = new FooterPage(driver);
        footerPage.openYouTubeInNewTab();
        Assert.assertTrue(driver.getCurrentUrl().contains("youtube.com"), "Expected YouTube URL in new tab");
    }
}