package junitpkg;


import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertHandlingNPPgm {
	ChromeDriver driver;

	@Before
	public void setUp()
	{
		driver = new ChromeDriver();
		driver.get("file:///C:/Users/Hp/OneDrive/Desktop/TESTING/div.html");
		driver.manage().window().maximize();
		}

	@Test
	public void alertHandling()
	{
		WebElement displayBtn=driver.findElement(By.xpath("html/body/input[1]"));
	    displayBtn.click();
	   //driver.switchTo().alert().accept() ;
	   Alert a = driver.switchTo().alert();
	  String alertText= a.getText();
	  System.out.println(alertText);
	   a.accept();
	   //a.dismiss();
		WebElement firstName=driver.findElement(By.xpath("html/body/input[2]"));
        firstName.sendKeys("divya");
        WebElement lastName=driver.findElement(By.xpath("html/body/input[3]"));
        lastName.sendKeys("anto");
        WebElement submitBtn=driver.findElement(By.xpath("html/body/input[4]"));
        submitBtn.click();
	}
	@After
    public void tearDown()
    {
   	 driver.quit();
   	 }
}


