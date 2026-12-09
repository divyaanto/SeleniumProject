package testngpkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class HardAssertion {
	 WebDriver driver;

	    @BeforeTest
	    public void setup() {
	        driver = new ChromeDriver();
	        driver.get("https://www.google.com/");
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	        driver.manage().window().maximize();
	        
	    }

	    @Test
	    public void hardAssertion() throws InterruptedException {
	        String expTtl = "Google";
	        String actTtl = driver.getTitle();
	        Assert.assertEquals(expTtl, actTtl);
	        System.out.println("Title verified");
	        
	        WebElement logo = driver.findElement(By.xpath("//*[name()='svg' and @aria-label='Google']"));
	        boolean logostatus = logo.isDisplayed();
	    	Assert.assertTrue(logostatus);
	    	System.out.println("logo is present");
	    }
}
