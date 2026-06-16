package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.Baseclass;
import page.Homepage;

public class Hometest extends Baseclass {

	    @Test
	    public void verifyTotalLinks() {

	        Homepage hp = new Homepage(driver);

	        int totalLinks = hp.getTotalLinks();

	        System.out.println("Total Number of Links: " + totalLinks);

	        Assert.assertTrue(totalLinks > 0, "No links found on page");
	    }
}
