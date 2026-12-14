
package driver;

import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import utilities.ConfigReader;

public class DriverFactory {

    private static AndroidDriver driver;

    public static void initializeDriver() throws Exception {

        UiAutomator2Options options = new UiAutomator2Options();

        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName(ConfigReader.get("deviceName"));
        options.setUdid(ConfigReader.get("udid"));

        options.setCapability("browserName", "Chrome");

        options.setCapability("appium:noReset", true);
        options.setCapability("appium:fullReset", false);

        // Chrome options
        Map<String, Object> chromeOptions = new HashMap<>();

        chromeOptions.put("androidPackage", "com.android.chrome");
        chromeOptions.put("androidDeviceSerial", ConfigReader.get("udid"));

        // Important: prevent ChromeDriver from clearing Chrome data
        chromeOptions.put("androidKeepAppDataDir", true);

        options.setCapability("goog:chromeOptions", chromeOptions);

        // ChromeDriver logs
        options.setCapability("appium:showChromedriverLog", true);

        System.out.println("Starting Chrome through Appium...");

        driver = new AndroidDriver(
            new URL(ConfigReader.get("appiumServer")),
            options
        );

        System.out.println("Chrome launched successfully!");
    }

    public static AndroidDriver getDriver() {
        return driver;
    }

    public static void quitDriver() {

        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
