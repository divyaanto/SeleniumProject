package junitpkg;

import java.io.File;
import java.io.IOException;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class AmazonScreenshot {
	ChromeDriver driver;

	@Before
	public void setUp() throws InterruptedException
	{
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		}
	

	@Test
	public void Screenshot() throws IOException  {
		WebElement searchBtn=driver.findElement(By.id("twotabsearchtextbox"));
	File s = searchBtn.getScreenshotAs(OutputType.FILE);
	FileHandler.copy(s, new File("./screenshot/amazonbtn.png"));
	FileHandler.copy(s, new File("C:\\Users\\Hp\\OneDrive\\Desktop\\TESTING\\imagee.png"));
	 File s1 = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s1, new File("./screenshot/amazonfulpage.png"));
		FileHandler.copy(s1, new File("C:\\Users\\Hp\\OneDrive\\Desktop\\TESTING\\amazonfulll.png"));
		}
}
