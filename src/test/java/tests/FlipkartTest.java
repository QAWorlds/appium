
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import driver.DriverFactory;
import pages.FlipkartPage;

public class FlipkartTest extends BaseTest {

    @Test
    public void launchFlipkart() {

        FlipkartPage flipkart =
                new FlipkartPage(DriverFactory.getDriver());

        // Launch application
        flipkart.launchFlipkart();

       // System.out.println("Flipkart launched");

        // Wait for application screen
        try {
            Thread.sleep(7000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }

        // Print screen XML
        String pageSource = flipkart.getPageSource();

        System.out.println("Flipkart screen source:");
        System.out.println(pageSource);

        Assert.assertTrue(
                pageSource != null && !pageSource.isEmpty(),
                "Flipkart screen is empty"
        );
    }
}
