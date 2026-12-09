package testngpkg;

import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class PqSantamonica {
	 WebDriver driver;

	    @BeforeTest
	    public void setup() {
	        driver = new ChromeDriver();
driver.get("https://santamonicaedu.in/");
	driver.manage().window().maximize();}

	@Test
	public void pq() throws InterruptedException {
	    WebElement closepopup = driver.findElement( By.xpath("//*[@id=\"launchevent\"]/div/div/div[1]/button/span") );
	    closepopup.click();

	    Actions act = new Actions(driver);
	    WebElement course = driver.findElement(By.xpath("//*[@id='menu-item-1128']/a"));
	    course.click();

	    Thread.sleep(5000);
	    String Ttl = driver.getTitle();
	    System.out.println("page title is " + Ttl);
	    Thread.sleep(2000);
	    String Tl = driver.getTitle();
	    System.out.println("new tab title is " + Tl);
	    String ExpTl ="Santamonica Study Abroad Pvt. Ltd. | Education Consultants";
	    if(Tl.equals(ExpTl))
		{
			System.out.println("Title verification Pass");
		}
		else 
			System.out.println("Test Fail");
	    Thread.sleep(3000);
	    ArrayList<String> allWindows = new ArrayList<>(driver.getWindowHandles());
	    driver.switchTo().window(allWindows.get(1));
        Thread.sleep(2000);

	    driver.close();
	    driver.switchTo().window(allWindows.get(0));

	    WebElement aboutus = driver.findElement( By.xpath("//*[@id='menu-item-53']/a"));
	    act.moveToElement(aboutus).perform();

	    WebElement ourprofile = driver.findElement( By.xpath("//*[@id='menu-item-82']/a"));
	    ourprofile.click();

	    WebElement careers = driver.findElement(By.xpath("//*[@id='menu-item-1797']/a"));
	    act.scrollToElement(careers).perform();
	    careers.click();}
}
