import org.checkerframework.framework.qual.DefaultQualifier;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.util.List;

public class FrameTest {

    @Test
    public void frameTest(){

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/frames");
        List<WebElement>  frame= driver.findElements(By.tagName("iframe"));
        System.out.println("The frame count is:"+frame.size());
        driver.switchTo().frame(0);

        driver.quit();

    }
}
