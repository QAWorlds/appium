
package testcases;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class RealDeviceTest {

    public static void main(String[] args) throws Exception {

        UiAutomator2Options options = new UiAutomator2Options();

        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName("Realme P3x");
        options.setUdid("O7EUGE85S879LZMF");

        // Connect to Chrome
        options.setCapability("browserName", "Chrome");

        // Preserve Chrome data
        options.setCapability("appium:noReset", true);
        options.setCapability("appium:fullReset", false);
        options.setCapability("appium:dontStopAppOnReset", true);

        // Attach to the Chrome app already opened on the phone
        Map<String, Object> chromeOptions = new HashMap<>();
        chromeOptions.put("androidUseRunningApp", true);

        options.setCapability("goog:chromeOptions", chromeOptions);

        System.out.println("Starting Appium session...");

        AndroidDriver driver = new AndroidDriver(
                new URL("http://127.0.0.1:4723"),
                options
        );

        try {
            driver.get("https://www.fb"
            		+ ".com");

            System.out.println("Page title: " + driver.getTitle());

        } finally {
            driver.quit();
        }
    }
}
