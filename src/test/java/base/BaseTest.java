
package base;

import java.io.ByteArrayInputStream;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import driver.DriverFactory;
import io.qameta.allure.Allure;

public class BaseTest {

    @BeforeMethod
    public void setup() throws Exception {
        DriverFactory.initializeDriver();
    }

    @AfterMethod
    public void teardown(ITestResult result) {

        if (result.getStatus() == ITestResult.FAILURE) {

            try {
                byte[] screenshot = DriverFactory.getDriver()
                        .getScreenshotAs(
                            org.openqa.selenium.OutputType.BYTES
                        );

                Allure.addAttachment(
                    "Failure Screenshot",
                    "image/png",
                    new ByteArrayInputStream(screenshot),
                    ".png"
                );

            } catch (Exception e) {
                System.out.println(
                    "Unable to capture screenshot: " + e.getMessage()
                );
            }
        }

        DriverFactory.quitDriver();
    }
}
