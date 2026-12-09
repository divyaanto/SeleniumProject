package webdriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class TitleVerification {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		
		String acttl = driver.getTitle();
		String expttl="Google";
		if(acttl.equals(expttl))
		{
			System.out.println("Test Pass");
		}
		else 
			System.out.println("Test Fail");
		
		driver.quit();

	}

}
