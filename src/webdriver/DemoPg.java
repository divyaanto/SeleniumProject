package webdriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class DemoPg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();//browser opening
		driver.get("https://www.google.com/");//url loading
		String actTtitle = driver.getTitle();
		System.out.println(actTtitle);

	}

}
