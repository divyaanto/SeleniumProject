package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class KpLoginParametztion {
	 WebDriver driver;

	    @BeforeTest
	    public void setup() throws InterruptedException {
	        driver = new ChromeDriver();
	        driver.get("https://keralaproperty.in/member/login/");
	        driver.manage().window().maximize();
	        Thread.sleep(2000);
	    }

	    @Parameters({"un", "pw"})
	    @Test
	    public void loginParamtr(String userName, String passWrd) {
	        WebElement userNameField = driver.findElement(By.xpath("//*[@id=\"ulogin\"]"));
	        userNameField.sendKeys(userName);

	        WebElement passwordField = driver.findElement(By.xpath("//*[@id=\"upass\"]"));
	        passwordField.sendKeys(passWrd);
	    }
	
}
