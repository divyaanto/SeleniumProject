package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AssertonRediffTitleveriLogoVeriPq {
	 WebDriver driver;

	    @BeforeTest
	    public void setup() {
	        driver = new ChromeDriver();
	        driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	        driver.manage().window().maximize();
	    }

	    @Test
	    public void softAssertion() throws InterruptedException {
	        SoftAssert soft = new SoftAssert();
	        String expTtl = "Rediffmail Free Unlimited Storage";
	        String actTtl = driver.getTitle();
	       soft.assertEquals(expTtl, actTtl, "Title verification");
	       System.out.println("Hello");
	       
	      WebElement logo = driver.findElement(By.xpath("/html/body/div[1]/div/div[1]/a/img"));
	      boolean lgprsnt = logo.isDisplayed();
	     
	     soft.assertTrue(lgprsnt,"logo not displayed");
	     WebElement malerdBtn = driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[9]/div/label[1]/input"));
	    		boolean rdBT = malerdBtn.isSelected();
	    		soft.assertTrue(rdBT,"radio button not selected");
	    	 
	       soft.assertAll();
	    }
}

