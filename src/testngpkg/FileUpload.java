package testngpkg;
import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FileUpload {
	 WebDriver driver;

	    @BeforeTest
	    public void setup() {
	        driver = new ChromeDriver();
	        driver.get("https://www.ilovepdf.com/word_to_pdf");
	        driver.manage().window().maximize();
	    }

	    @Test
	    public void fileUpload() throws InterruptedException, AWTException {
	        WebElement uploadBtn = driver.findElement(By.xpath("//*[@id=\"pickfiles\"]/span"));
	        uploadBtn.click();
	        Thread.sleep(2000);
	        fileUpload("\"C:\\Users\\Hp\\OneDrive\\Desktop\\TESTING\\manual testing\\Application Questions.docx\"");
	    }

		private void fileUpload(String p) throws AWTException, InterruptedException {
			StringSelection str = new StringSelection(p);
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(str, null);//cntr c
			Robot rob = new Robot();
			rob.keyPress(KeyEvent.VK_CONTROL);
			rob.keyPress(KeyEvent.VK_V);
			rob.keyRelease(KeyEvent.VK_V);
			rob.keyRelease(KeyEvent.VK_CONTROL);
			rob.delay(2000);
			
			rob.keyPress(KeyEvent.VK_ENTER);
			rob.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(2000);
			WebElement convertBtn = driver.findElement(By.xpath("/html/body/div[1]/div[1]/button"));
		    convertBtn.click();
		}
}
