package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class TtitleV {
	ChromeDriver driver ;
	
		@Before
		public void setUp()
		{
			driver = new ChromeDriver();
			driver.get("https://www.google.com/");
		}
		
		@Test
		public void titleVerify()
		{
			String actTtl = driver.getTitle();
			if(actTtl.equals("Google"))
			{
				System.out.println("Test Pass");
			}
	else
	System.out.println("Test Fail");
		}
         @After
         public void tearDown()
         {
        	 driver.quit();//all browsed window close
        	 //driver.close(); current window got closed
        	 //driver.getCurrentUrl();
         }
		}


