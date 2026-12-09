package junitpkg;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RediffwebelementPg {
	ChromeDriver driver;

	@Before
	public void setUp()
	{
		driver = new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
		}

	@Test
	public void webElementPg()
	{
	
	WebElement choosMail=driver.findElement(By.xpath("html/body/div[2]/div[2]/form/div/div[2]/input"));
    choosMail.sendKeys("divyaabc@gmail.com");

	}
}
