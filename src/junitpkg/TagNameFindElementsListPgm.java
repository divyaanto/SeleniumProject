package junitpkg;
import java.util.List;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TagNameFindElementsListPgm {
	ChromeDriver driver;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://keralaproperty.in/");
        driver.manage().window().maximize();
    }

    @Test
    public void linkCount() {
        List<WebElement> li = driver.findElements(By.tagName("a"));
      //  int linkCount = li.size();
       // System.out.println("Total no. of links : " + linkCount);
System.out.println(li.size());
        for (WebElement linkData : li) {
            String link = linkData.getAttribute("href");
            String linkText = linkData.getText();
            System.out.println(link + "---------------->" + linkText);
        }
    }
}
