import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AlertTest {

    @Test
    public void alert(){


        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        //driver.get("https://demoqa.com/links");
        driver.get("https://demoqa.com/alerts");
        WebElement clickButton =driver.findElement(By.xpath("//button[@id='alertButton']"));
        clickButton.click();
        Alert simpleAlert= driver.switchTo().alert();
        simpleAlert.accept();
    }
    @Test
    public void textAlert() throws InterruptedException {


        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        //driver.get("https://demoqa.com/links");
        driver.get("https://demoqa.com/alerts");
        WebElement clickButton =driver.findElement(By.xpath("//button[@id='promtButton']"));
        clickButton.click();
        Thread.sleep(10000);
        Alert simpleAlert= driver.switchTo().alert();
        simpleAlert.sendKeys("test");
        simpleAlert.accept();
    }

}
