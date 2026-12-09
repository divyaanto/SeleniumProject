package testngpkg;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DragAndDropDemoPgm {
	 WebDriver driver;

	    @BeforeTest
	    public void setup() {
	        driver = new ChromeDriver();
	        driver.get("https://demo.guru99.com/test/drag_drop.html");
	        driver.manage().window().maximize();
	    }

	    @Test
	    public void completeTable() throws InterruptedException {
	        Actions act = new Actions(driver);
	        WebElement src1 = driver.findElement(By.xpath("/html/body/section/div/div/main/div/div/div/div/div/div/div[1]/div/ul/li[5]/a"));
	        WebElement src2 = driver.findElement(By.xpath("/html/body/section/div/div/main/div/div/div/div/div/div/div[1]/div/ul/li[2]/a"));
	        WebElement src3 = driver.findElement(By.xpath("/html/body/section/div/div/main/div/div/div/div/div/div/div[1]/div/ul/li[6]/a"));
	        WebElement src4 = driver.findElement(By.xpath("/html/body/section/div/div/main/div/div/div/div/div/div/div[1]/div/ul/li[4]/a"));

	        WebElement dest1 = driver.findElement(By.xpath("/html/body/section/div/div/main/div/div/div/div/div/div/table/tbody/tr/td[1]/table/tbody/tr/td[1]/div/div/ol"));
	        WebElement dest2 = driver.findElement(By.xpath("/html/body/section/div/div/main/div/div/div/div/div/div/table/tbody/tr/td[1]/table/tbody/tr/td[2]/div/div/ol/li"));
	        WebElement dest3 = driver.findElement(By.xpath("/html/body/section/div/div/main/div/div/div/div/div/div/table/tbody/tr/td[2]/table/tbody/tr/td[1]/div/div/ol"));
	        WebElement dest4 = driver.findElement(By.xpath("/html/body/section/div/div/main/div/div/div/div/div/div/table/tbody/tr/td[2]/table/tbody/tr/td[2]/div/div/ol"));

	        
			act.dragAndDrop(src1, dest1).perform();
	        act.dragAndDrop(src2, dest2).perform();
	        act.dragAndDrop(src3, dest3).perform();
	        act.dragAndDrop(src4, dest4).perform();

	        Thread.sleep(1000);

	        WebElement prcfBtn = driver.findElement(By.xpath("/html/body/section/div/div/main/div/div/div/div/div/div/div[5]/a"));
	        System.out.println(prcfBtn.getText());
	    }
}
