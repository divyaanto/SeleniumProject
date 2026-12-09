package testngpkg;

//import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertionPg {
	 WebDriver driver;

	    @BeforeTest
	    public void setup() {
	        driver = new ChromeDriver();
	        driver.get("https://www.google.com/");
	        driver.manage().window().maximize();
	    }

	    @Test
	    public void softAssertion() throws InterruptedException {
	        SoftAssert soft = new SoftAssert();
	        String expTtl = "Google";
	        String actTtl = driver.getTitle();
	        soft.assertEquals(expTtl, actTtl, "Title verification");
	       System.out.println("Hello");
	       
	     //  WebElement logo = driver.findElement(By.xpath("/html/body/div[2]/div[5]/div[1]/svg"));
	     //  boolean lgprsnt = logo.isDisplayed();
	      // soft.assertTrue(lgprsnt);
	       
	       soft.assertAll();
	    }
}
