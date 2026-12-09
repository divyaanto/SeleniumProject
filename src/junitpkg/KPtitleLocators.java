package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class KPtitleLocators {
ChromeDriver driver;

@Before
public void setUp()
{
	driver = new ChromeDriver();
	driver.get("https://keralaproperty.in/member/login/");
	driver.manage().window().maximize();
	}

@Test
public void locatorsPg() throws InterruptedException 
{
String KPtitle = driver.getTitle();
System.out.println(KPtitle);
driver.findElement(By.id("ulogin")).sendKeys("abc@gmail.com");
Thread.sleep(5000);//5s
//driver.findElement(By.xpath("html/body/div[3]/div/div/div/form/div[1]/input")).sendKeys("abc@gmail.com");
driver.findElement(By.id("upass")).sendKeys("abc123");
//driver.findElement(By.name("ulogin")).sendKeys("abc@gmail.com");
//driver.findElement(By.name("upass")).sendKeys("abc123");
driver.findElement(By.id("sub_logbtn")).click();

}
}
