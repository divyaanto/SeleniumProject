package junitpkg;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativeXpathPgm {
	ChromeDriver driver;

	@Before
	public void setUp()
	{
		driver = new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
		}

	@Test
	public void relativeXpath()
	{
	 WebElement userName=driver.findElement(By.xpath("//input[@name='ulogin']"));
	 //(By.xpath("//tagname[@attributename='value']"))
    userName.sendKeys("divyaabc@gmail.com");
    WebElement passWord=driver.findElement(By.xpath("//input[@name='upass']"));
    passWord.sendKeys("divya123");
    WebElement loginBtn=driver.findElement(By.xpath("//input[@id='sub_logbtn']"));
    loginBtn.click();
	}
}
