package testngpkg;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class PqKeralaprop {
	 WebDriver driver;

	    @BeforeTest
	    public void setup() {
	        driver = new ChromeDriver();
driver.get("https://keralaproperty.in/");
	driver.manage().window().maximize();

}
@Test
public void pq() throws InterruptedException {
String Ttl = driver.getTitle();
System.out.println("page title is " + Ttl);
Thread.sleep(2000);

Actions act = new Actions(driver);
WebElement propdw= driver.findElement(By.xpath("/html/body/header/div[1]/div/div/a"));
    act.moveToElement(propdw).perform();
    WebElement ekm = driver.findElement( By.xpath("/html/body/header/div[1]/div/div/ul/li[8]/a"));
        ekm.click();
        WebElement viewdt = driver.findElement(By.xpath("/html/body/div[3]/div/div/div[1]/div/div/div[1]/div/div/a"));
	    act.scrollToElement(viewdt).perform();
	    viewdt.click();
	    Thread.sleep(2000);

		WebElement name=driver.findElement(By.xpath("/html/body/div[3]/div/div/div[2]/div/div[1]/form/div[1]/input"));
	    name.sendKeys("divya");

		WebElement phone=driver.findElement(By.xpath("/html/body/div[3]/div/div/div[2]/div/div[1]/form/div[2]/input"));
	    phone.sendKeys("9447142331");

		WebElement Mail=driver.findElement(By.xpath("/html/body/div[3]/div/div/div[2]/div/div[1]/form/div[3]/input"));
	    Mail.sendKeys("divyaabc@gmail.com");
	    WebElement Msg=driver.findElement(By.xpath("/html/body/div[3]/div/div/div[2]/div/div[1]/form/div[4]/textarea"));
	    Msg.sendKeys("please respond");
	    Thread.sleep(2000);
		WebElement send=driver.findElement(By.xpath("/html/body/div[3]/div/div/div[2]/div/div[1]/form/input"));
	    send.click();
	    Thread.sleep(2000);
	 
	    SoftAssert soft = new SoftAssert();
	    WebElement logo = driver.findElement(By.xpath("/html/body/header/div[2]/div/a[1]/img"));
	      boolean lgpresent = logo.isDisplayed();
	     
	     soft.assertTrue(lgpresent,"logo not displayed");
	     soft.assertAll();
	     System.out.println("Logo present: " + lgpresent);


}
}