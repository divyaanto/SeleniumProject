package testngpkg;

import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DemoWinHandPracticeQ {
	WebDriver driver;

    @BeforeTest
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://demo.guru99.com/popup.php");
        driver.manage().window().maximize();
    }
    @Test
    public void dem() throws InterruptedException {
    	 
    	 String demoTitle = driver.getTitle();
	    	System.out.println(demoTitle);
	    	
        WebElement button = driver.findElement( By.xpath("/html/body/p[1]/a"));
	        button.click();

	        ArrayList<String> allWindows = new ArrayList<>(driver.getWindowHandles());
	        driver.switchTo().window(allWindows.get(1));
	        Thread.sleep(2000);
	    WebElement email=driver.findElement(By.xpath("/html/body/form/table/tbody/tr[5]/td[2]/input"));
	    email.sendKeys("divyaabc@gmail.com");
	    Thread.sleep(2000);
	        
    }
}
