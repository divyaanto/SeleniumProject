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


public class Screenshort {
	ChromeDriver driver;

	@Before
	public void setUp()
	{
		driver = new ChromeDriver();
		driver.get("file:///C:/Users/Hp/OneDrive/Desktop/TESTING/div.html");
		driver.manage().window().maximize();
		}
	

	@Test
	public void Screenshot() throws IOException {
		WebElement displyBtn=driver.findElement(By.xpath("/html/body/input[1]"));
	File s = displyBtn.getScreenshotAs(OutputType.FILE);
	FileHandler.copy(s, new File("./screenshot/btn.png"));
	//FileHandler.copy(s, new File("C:\\Users\\Hp\\OneDrive\\Desktop\\TESTING\\btnimage.png"));
	 File s1 = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	FileHandler.copy(s1, new File("./screenshot/fulpage.png"));
	}
}
