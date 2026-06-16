package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Demopage {
	 WebDriver driver;

	    
	    public Demopage(WebDriver driver) {
	        this.driver = driver;
	    }

	    
	    By demoSite = By.xpath("//a[contains(text(),'Demo Site')]");
	    By enrollNow = By.xpath("//a[contains(text(),'Enroll Now')]");

	    By name = By.name("your-name");
	    By email = By.name("your-email");
	    By phone = By.name("your-phone");

	    
	    public void clickDemoSite() {
	        driver.findElement(demoSite).click();
	    }

	    public void clickEnrollNow() {
	        driver.findElement(enrollNow).click();
	    }

	    public void enterName(String uname) {
	        driver.findElement(name).sendKeys(uname);
	    }

	    public void enterEmail(String uemail) {
	        driver.findElement(email).sendKeys(uemail);
	    }

	    public void enterPhone(String uphone) {
	        driver.findElement(phone).sendKeys(uphone);
	    }

	    public String getPageTitle() {
	        return driver.getTitle();
	    }

	    public String getPageURL() {
	        return driver.getCurrentUrl();
	    }

}
