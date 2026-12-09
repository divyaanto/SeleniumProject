package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class RediffAbsoluteXpathPgm {
	ChromeDriver driver;

	@Before
	public void setUp()
	{
		driver = new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
		}

	@Test
	public void titleMthd()
	{
	String RediffTitle = driver.getTitle();
	System.out.println(RediffTitle);
	driver.findElement(By.xpath("html/body/div[2]/div[2]/form/div/div[2]/input")).sendKeys("divyaabc@gmail.com");
	driver.findElement(By.xpath("html/body/div[2]/div[2]/form/div/div[6]/div/input")).sendKeys("abc123");
	

	}
}
