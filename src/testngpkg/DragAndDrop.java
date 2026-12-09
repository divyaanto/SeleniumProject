package testngpkg;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DragAndDrop {
	WebDriver driver;

    @BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.get("https://testautomationcentral.com/demo/drag_and_drop.html");
        driver.manage().window().maximize();
    }

    @Test
    public void dragAndDrop() throws InterruptedException {
        Actions act = new Actions(driver);
        WebElement srcEle = driver.findElement(By.id("draggable"));
        WebElement destEle = driver.findElement(By.id("droppable"));
        act.dragAndDrop(srcEle, destEle).perform();
        WebElement dropMsg = driver.findElement(By.id("drop-message"));
        String dropTxt = dropMsg.getText();
        System.out.println(dropTxt);
    }
}
