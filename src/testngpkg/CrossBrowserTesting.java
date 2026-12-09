package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CrossBrowserTesting {
WebDriver driver;
@Parameters("browser")
@BeforeTest
public void setUp(String p) {
	if(p.equalsIgnoreCase("chrome")) {
	driver=new ChromeDriver();}
	//else if(p.equalsIgnoreCase("firefox")) {
		//driver=new FirefoxDriver();
	//}
	else {
		driver= new EdgeDriver();
	}
}
@Test
public void googleSrh() {
	driver.get("https://www.google.com/");
	WebElement srchBx= driver.findElement(By.name("q"));
	srchBx.sendKeys("Books",Keys.ENTER);
}
}
