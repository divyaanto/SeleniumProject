package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class FbTitle {
	ChromeDriver driver;

	@Before
	public void setUp()
	{
		driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		}

	@Test
	public void titleMthd()
	{
	String FbTitle = driver.getTitle();
	System.out.println(FbTitle);
	driver.findElement(By.name("email")).sendKeys("abc@gmail.com");
	driver.findElement(By.name("pass")).sendKeys("abc123");
	//Thread.sleep(5000);use public void locatorsPg() throws InterruptedException
	//driver.findElement(By.id("sub_logbtn")).click();

	}

}
