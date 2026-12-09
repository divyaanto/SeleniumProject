package testngpkg;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ActionClassPg {
	 WebDriver driver;

	    @BeforeTest
	    public void setUp() {
	        driver = new ChromeDriver();
	        driver.get("https://demo.guru99.com/test/simple_context_menu.html");
	        driver.manage().window().maximize();
	    }

	    @Test
	    public void rightDouble() throws InterruptedException {
	        Actions act = new Actions(driver);

	        WebElement rightBtn = driver.findElement(
	            By.xpath("//*[@id=\"authentication\"]/span")
	        );
	        act.contextClick(rightBtn).perform();

	        Thread.sleep(2000);

	        WebElement edit = driver.findElement(
	            By.xpath("//*[@id=\"authentication\"]/ul/li[1]")
	        );
	        edit.click();
	        driver.switchTo().alert().accept();

	        WebElement dblBtn = driver.findElement(
	            By.xpath("//*[@id=\"authentication\"]/button")
	        );
	        act.doubleClick(dblBtn).perform();
	        driver.switchTo().alert().accept();
	    }
}
