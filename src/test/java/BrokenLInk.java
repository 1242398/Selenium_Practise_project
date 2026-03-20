import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.net.HttpURLConnection;
import java.net.URL;


import java.util.List;

public class BrokenLInk {

    @Test
    public void brokenLink(){

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/links");
         String url="";
        List<WebElement> allURls= driver.findElements(By.tagName("a"));
        System.out.println("The url count is:"+allURls.size());
        for(int i=0;i<allURls.size();i++){
            url=allURls.get(i).getAttribute("href");
            if (url == null || url.isEmpty()) {
                continue;
            }

            try {
                URL linkURL = new URL(url);
                HttpURLConnection connection =
                        (HttpURLConnection) linkURL.openConnection();

                connection.setRequestMethod("HEAD");
                connection.connect();

                int responseCode = connection.getResponseCode();

                if (responseCode >= 400) {
                    System.out.println(url + " ---> Broken Link ❌");
                } else {
                    System.out.println(url + " ---> Valid Link ✅");
                }

            } catch (Exception e) {
                System.out.println(url + " ---> Error Occurred");
            }
                }

        driver.quit();

    }
}
