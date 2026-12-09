package junitpkg;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class KpResponseCode {

    ChromeDriver driver;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://keralaproperty.in/");
    }

    @Test
    public void responseCode() throws URISyntaxException, MalformedURLException, IOException {
        List<WebElement> li = driver.findElements(By.tagName("a"));
        for (WebElement data : li) {
            String link = data.getAttribute("href");
            verify(link);
        }
    }

    private void verify(String link) throws URISyntaxException, MalformedURLException, IOException {
        URI ob = new URI(link);
        HttpURLConnection con = (HttpURLConnection) ob.toURL().openConnection();
        int respnsCode = con.getResponseCode();

        if (respnsCode == 200) {
            System.out.println(link + "---------->" + respnsCode + "---Successful link");
        } else if (respnsCode == 404) {
            System.out.println(link + "---------->" + respnsCode + "---Broken link");
        } else {
            System.out.println(link + "---------->" + respnsCode + "---Other link");
        }
      
    
}
}


