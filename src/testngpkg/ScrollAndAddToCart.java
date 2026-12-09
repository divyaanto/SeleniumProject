package testngpkg;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
public class ScrollAndAddToCart {
	 WebDriver driver;

	    @BeforeTest
	    public void setup() {
	        driver = new ChromeDriver();
	        driver.get("https://www.amazon.in/");
	        driver.manage().window().maximize();
	    }

	    @Test
	    public void mouseHover() throws InterruptedException {
	        Actions act = new Actions(driver);
	        WebElement mobiles = driver.findElement(
		            By.xpath("/html/body/div[1]/header/div/div[5]/div[2]/div/div/ul/li[2]/div/a")
		        );
		        mobiles.click();
		        
	        WebElement mobilesacc = driver.findElement(
	            By.xpath("//*[@id=\"nav-subnav\"]/ul/li[2]/div/a/span")
	        );
	        act.moveToElement(mobilesacc).perform();

	        Thread.sleep(2000);

	        WebElement caseandcover = driver.findElement(
	            By.xpath("//*[@id=\"nav-flyout-aj:https://images-eu.ssl-images-amazon.com/images/G/31/img18/Electronics/Megamenu/megamenumar18f.json:subnav-sl-megamenu-1:0\"]/div[2]/div/div[1]/ul/li[1]/a")
	        );
	        caseandcover.click();
	        
	        WebElement srcEle = driver.findElement(By.xpath("//*[@id=\"acsProductBlockV1-0\"]/a/div[1]/img"));
	        act.scrollToElement(srcEle).perform();
	        //act.scrollByAmount(0, 500).perform();   //0 horiz,500 vertical scrolling down
	        
	        srcEle.click();
	        Thread.sleep(2000);
	       WebElement addtocart = driver.findElement(By.id("add-to-cart-button"));
	        addtocart.click();
	        Thread.sleep(2000);
	        WebElement cart = driver.findElement(By.xpath("//*[@id=\"nav-cart-count\"]"));
	        cart.click();
	        

	        System.out.println("Opened the cart page.");
	    }
}
