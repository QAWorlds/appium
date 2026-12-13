
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.GooglePage;

public class GoogleTest extends BaseTest {

    @Test
    public void verifyGoogleSearch() throws InterruptedException {

        GooglePage google = new GooglePage();

        google.openGoogle();

    //    google.search("Appium automation");

       // String title = google.getPageTitle();

      //  System.out.println("Page title: " + title);

       // Assert.assertTrue(title.contains("Google"),"Google page title is incorrect");
        
        // https://automationteststore.com/index.php?rt=account/create
    }
}
