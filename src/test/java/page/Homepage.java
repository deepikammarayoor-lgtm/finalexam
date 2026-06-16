package page;



import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Homepage {

	WebDriver driver;

   
    public Homepage(WebDriver driver) {
        this.driver = driver;
    }

   
    public  int getTotalLinks() {

        List<WebElement> links = driver.findElements(By.tagName("a"));
        return links.size();
    }

}
