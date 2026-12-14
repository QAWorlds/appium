
package pages;

import io.appium.java_client.android.AndroidDriver;

public class FlipkartPage {

    private AndroidDriver driver;

    public FlipkartPage(AndroidDriver driver) {
        this.driver = driver;
    }

    // Launch Flipkart
    public void launchFlipkart() {
        driver.activateApp("com.opera.browser");
    }

    // Get current screen XML
    public String getPageSource() {
        return driver.getPageSource();
    }
}
