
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

      //  String title = google.getPageTitle();

      //  System.out.println("Google Page Title: " + title);

        
        
    }
}
