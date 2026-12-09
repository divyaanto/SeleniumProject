package testngpkg;

import java.util.ArrayList;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class WindowHandlingPg {
	WebDriver driver;

    @BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.get("https://keralaproperty.in/");
        driver.manage().window().maximize();
    }

    @Test
    public void windowHandling() throws InterruptedException {
        String parentWindow = driver.getWindowHandle();

        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.ebay.com/");
        String ebayTtl = driver.getTitle();
        System.out.println(ebayTtl);
        driver.switchTo().window(parentWindow);
        //Thread.sleep(2000);
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.amazon.in/");
        String amazonUrl = driver.getCurrentUrl();
        System.out.println(amazonUrl);
        //driver.close();
        Thread.sleep(2000);

        ArrayList<String> allWindows = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(allWindows.get(0));
        Thread.sleep(2000);
        driver.switchTo().window(allWindows.get(1));
        Thread.sleep(2000);
        driver.quit();
     
    }
}
