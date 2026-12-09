package junitpkg;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ContainsXpathPgm {
	ChromeDriver driver;

	@Before
	public void setUp()
	{
		driver = new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
		}

	@Test
	public void containsXpath()
	{
	
		WebElement fullName=driver.findElement(By.xpath("//input[contains(@type,'text')]"));
		//(By.xpath("//tagname[contains(@attributename,'partialvalue')]))
	    fullName.sendKeys("divyaanto");
	     WebElement rediffId=driver.findElement(By.xpath("//input[contains(@name,'login')]"));
         rediffId.sendKeys("divyaabc@gmail.com");
    
	}
}
