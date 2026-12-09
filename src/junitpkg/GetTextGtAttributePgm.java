package junitpkg;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetTextGtAttributePgm {
	ChromeDriver driver;

	@Before
	public void setUp()
	{
		driver = new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
		}

	@Test
	public void textAttributeValue() {
	    WebElement rediffHome = driver.findElement(By.xpath("//a[@title='Rediff Home']"));
	    String homeText = rediffHome.getText();
	    System.out.println(homeText);

	    //WebElement chckBtn = driver.findElement(By.xpath("//input[@value='Check availability']"));
	   //String btnText = chckBtn.getAttribute("value");
	   //System.out.println(btnText);
	    String Btn= driver.findElement(By.xpath("//input[@value='Check availability']")).getAttribute("value");
	    System.out.println(Btn);
	}
}
