package testngpkg;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
public class DatePicker {
	 WebDriver driver;

	    @BeforeTest
	    public void setUp() {
	        driver = new ChromeDriver(); // Open browser
	        driver.get("https://demo.automationtesting.in/Datepicker.html");
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	        driver.manage().window().maximize();
	    }

	    @Test
	    public void datePicktest() throws InterruptedException {
	        driver.findElement(By.xpath("/html/body/section/div[1]/div/div/form/div[2]/div[2]/img")).click();//calender button
	      
	        Thread.sleep(3000);
	        datePickMethod("December 2026", "25");
	    }

	    public void datePickMethod(String expmonth, String expdate) throws InterruptedException {
	        while (true) {
	            String month = driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div")).getText();//xpath together month and year on the top

	             System.out.println("Month " + month);
	            if (month.equals(expmonth)) {
	                break;
	            } else {
	                driver.findElement( By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[2]")).click(); // Right arrow button
	            }
	        }
	        Thread.sleep(5000);

	        
	        List<WebElement> dates = driver.findElements(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr[4]/td[6]/a"));

	        for (WebElement d : dates) {
	            String dateText = d.getText(); // 1
	            if (dateText.equals(expdate)) {
	                d.click();
	                System.out.println(d.getText());
	                break;
	            }
	        }
	    }
	}

