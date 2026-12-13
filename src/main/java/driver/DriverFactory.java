
package driver;

import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import utilities.ConfigReader;

public class DriverFactory {

    private static final ThreadLocal<AndroidDriver> driver =
            new ThreadLocal<>();

    public static void initializeDriver() throws Exception {

        String udid = ConfigReader.get("udid");
        String mode = ConfigReader.get("executionMode");

        // Automatically launch Chrome through ADB before Appium connects
        if ("chrome".equalsIgnoreCase(mode)) {

            String adbPath =
                "C:\\Users\\Aravind\\Downloads\\sdk\\platform-tools\\adb.exe";

            Process process = new ProcessBuilder(
                adbPath,
                "-s", udid,
                "shell", "am", "start",
                "-a", "android.intent.action.VIEW",
                "-d", "https://www.google.com",
                "com.android.chrome"
            ).inheritIO().start();

            int exitCode = process.waitFor();

            if (exitCode != 0) {
                throw new RuntimeException("Unable to launch Chrome using ADB");
            }

            Thread.sleep(3000);
        }

        UiAutomator2Options options = new UiAutomator2Options();

        options.setPlatformName(ConfigReader.get("platform"));
        options.setAutomationName("UiAutomator2");
        options.setDeviceName(ConfigReader.get("deviceName"));
        options.setUdid(udid);

        options.setCapability("appium:noReset", true);
        options.setCapability("appium:fullReset", false);
        options.setCapability("appium:dontStopAppOnReset", true);

        if ("chrome".equalsIgnoreCase(mode)) {

            options.setCapability("browserName", "Chrome");

            Map<String, Object> chromeOptions = new HashMap<>();
            chromeOptions.put("androidUseRunningApp", true);

            options.setCapability("goog:chromeOptions", chromeOptions);

        } else if ("native".equalsIgnoreCase(mode)) {

            options.setAppPackage(ConfigReader.get("appPackage"));
            options.setAppActivity(ConfigReader.get("appActivity"));

        } else {
            throw new IllegalArgumentException(
                "Invalid executionMode: " + mode
            );
        }

        AndroidDriver androidDriver = new AndroidDriver(
            new URL(ConfigReader.get("appiumServer")),
            options
        );

        driver.set(androidDriver);
    }

    public static AndroidDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}
