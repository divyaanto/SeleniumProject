package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class UrlVerification {
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver = new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
	}
	@Test
	public void urlVerify()
	{
		String url = driver.getCurrentUrl();
		System.out.println(url);
	}
	@After
	public void teardown()
	{
		driver.close();
	}

}
