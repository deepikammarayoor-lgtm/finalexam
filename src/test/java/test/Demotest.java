package test;

import java.io.File;
import java.io.IOException;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import page.Demopage;

public class Demotest {

	@Test
    public void demoSiteVerification() throws IOException {

        WebDriver driver = new ChromeDriver();

        

        Demopage dp = new Demopage(driver);

        String parentWindow = driver.getWindowHandle();

      
        dp.clickDemoSite();

      
        Set<String> windows = driver.getWindowHandles();

        for(String win : windows) {

            if(!win.equals(parentWindow)) {

                driver.switchTo().window(win);
                break;
            }
        }

    
        String actualTitle = dp.getPageTitle();
        String expectedTitle = "DEMOQA";

        Assert.assertEquals(actualTitle, expectedTitle);

      
        String actualURL = dp.getPageURL();
        String expectedURL = "https://demoqa.com/";

        Assert.assertEquals(actualURL, expectedURL);

        System.out.println("Title and URL Verified");

       
        driver.close();

      
        driver.switchTo().window(parentWindow);


        dp.clickEnrollNow();

        dp.enterName("Deepika");
        dp.enterEmail("deepika@gmail.com");
        dp.enterPhone("9876543210");

     
        TakesScreenshot ts = (TakesScreenshot) driver;

        File src = ts.getScreenshotAs(OutputType.FILE);

        File dest = new File(
                System.getProperty("user.dir")
                + "/Screenshots/EnrollNow.png");

        FileUtils.copyFile(src, dest);

        System.out.println("Screenshot Captured");

        driver.quit();
    }

}
