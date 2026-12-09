package testngpkg;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.Keys;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
public class CoppyPastePgm {
	WebDriver driver;

    @BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
        driver.manage().window().maximize();
    }

    @Test
    public void copyAndPaste() throws InterruptedException {
        WebElement fullName = driver.findElement( By.xpath("/html/body/div[2]/div[2]/form/div/div[2]/input"));
       
        WebElement choosId= driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[3]/div/input"));
        fullName.sendKeys("Divya Tressa Anto");
        Actions act = new Actions(driver);
        act.keyDown(fullName, Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL);
        act.keyDown(fullName, Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL);
        act.keyDown(choosId, Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL);
        act.perform();
        
    }
    }

