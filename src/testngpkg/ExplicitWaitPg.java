package testngpkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ExplicitWaitPg {
	 WebDriver driver;

	    @BeforeTest
	    public void setup() {
	        driver = new ChromeDriver();
	        driver.get("http://www.ebay.com/");
	        driver.manage().window().maximize();
	    }

	    @Test
	    public void mouseHover() throws InterruptedException {
	    	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));//explicit
	        Actions act = new Actions(driver);
//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));//implicit wait
	        WebElement electronics = driver.findElement(
	            By.xpath("/html/body/main/div[1]/div/div[1]/div/div/ul/li[4]")
	        );
	        act.moveToElement(electronics).perform();
wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/main/div[1]/div/div[1]/div/div/ul/li[4]/div[2]"))).click();

 //WebElement link = driver.findElement( By.xpath("/html/body/main/div[1]/div/div[1]/div/div/ul/li[4]/div[2]"));
	        //link.click();
	    }

}
