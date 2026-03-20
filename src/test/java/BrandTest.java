import ch.qos.logback.core.util.FileUtil;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.bidi.webextension.WebExtension;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import javax.swing.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

public class BrandTest extends BaseTest {


//    @Test
    public void clickVal() throws InterruptedException {

        Thread.sleep(3000);
        WebElement mobiles= driver.findElement(By.xpath("//div[text()='Mobiles ']"));
        mobiles.click();
        Thread.sleep(3000);
        WebElement iphone= driver.findElement(By.xpath("//div[text()='iPhone ']"));
        iphone.click();
        Thread.sleep(3000);
    }

    // @Test
    public void MoveToElement() throws InterruptedException {

        Thread.sleep(3000);
        WebElement login= driver.findElement(By.xpath("//span[text()='Login']"));
        Actions action= new Actions(driver);
        action.moveToElement(login).perform();
         Thread.sleep(3000);
         WebElement orders= driver.findElement(By.xpath("//div[text()='Orders']"));
         String ordersText= orders.getText();
         Assert.assertEquals(ordersText,"Orders");
         orders.click();
    }
 //@Test
    public void dropDown() throws InterruptedException {

    Thread.sleep(5000);
   WebElement from =driver.findElement(By.xpath("//input[@id='fromCity']"));
        from.click();
        Thread.sleep(2000);
        List<WebElement> fromCIty= driver.findElements(By.xpath("//span[@class='revampedCityName']"));
        int size= fromCIty.size();
        for(int i=0;i<size;i++){

            System.out.println("The city is:"+fromCIty.get(i).getText());
            if(fromCIty.get(i).getText().equals("New Delhi, India")){
                fromCIty.get(i).click();
            }
        }
    }
 //@Test
    public void sendKeys() throws InterruptedException {

        Thread.sleep(5000);
        WebElement from =driver.findElement(By.xpath("//input[@id='fromCity']"));
        from.click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@placeholder='From']")).sendKeys("Bangalore");
        Thread.sleep(5000);

    }
//    @Test
    public void radioButton() throws InterruptedException {

        Thread.sleep(5000);
        WebElement cabs =driver.findElement(By.xpath("//span[contains(text(),'Cabs')]"));
        cabs.click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//label[@id='Outstation-Round trip']")).click();
        Thread.sleep(5000);
    }

    @Test
    public void liTag() throws InterruptedException, IOException {

        Thread.sleep(5000);
        Thread.sleep(5000);
        Thread.sleep(5000);

        WebElement arrow =driver.findElement(By.xpath("//span[@class='PaxWidget-styles__ContentActionIconWrapperSpan-sc-3b7b51fc-9 evkulv']"));
        File screenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(screenshot,new File("C:\\Users\\putul.pal\\IdeaProjects\\Selenium_Practise_project\\test-output\\test.png"));

        arrow.click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//li[text()='3']")).click();
        Thread.sleep(5000);

        Actions action= new Actions(driver);
        ////Double Click the button
        action.doubleClick(arrow).perform();
        Actions actions= new Actions(driver);
        //Right Click the button to display Context Menu&nbsp;
        actions.contextClick(arrow).perform();

        File screenShot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(screenShot,new File(""));
    }

}
