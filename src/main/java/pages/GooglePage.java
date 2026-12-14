
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

import base.BasePage;
import driver.DriverFactory;

public class GooglePage extends BasePage {

  
    public void openGoogle() throws InterruptedException {
    	
    	Thread.sleep(5000);
        driver.get("https://www.amazone.com/");
  // driver.findElement(By.xpath("//button[@data-toggle='collapse']")).click();
   Thread.sleep(5000);
//driver.findElement(By.linkText("Practice Site")).click();
  driver.close(); 
    }
    
    
}
