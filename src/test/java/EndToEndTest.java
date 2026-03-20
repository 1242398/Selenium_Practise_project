import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class EndToEndTest extends BaseTest {

    @Test
    public void practiseForm() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // DemoQA often renders ad/footer overlays that intercept card clicks.
        js.executeScript(
                "var b=document.getElementById('fixedban'); if(b){b.style.display='none';}" +
                "var f=document.querySelector('footer'); if(f){f.style.display='none';}"
        );

        WebElement form = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h5[normalize-space()='Forms']")));
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", form);

        try {
            wait.until(ExpectedConditions.elementToBeClickable(form)).click();
        } catch (ElementClickInterceptedException e) {
            js.executeScript("arguments[0].click();", form);
        }

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[normalize-space()='Practice Form']"))).click();

        WebElement firstName = wait.until(ExpectedConditions.elementToBeClickable(By.id("firstName")));
        firstName.sendKeys("putul");
 Thread.sleep(3000);
        WebElement dropDown= driver.findElement(By.xpath("(//div[@aria-hidden='true'])[1]"));
        dropDown.click();
        Select sl= new Select(dropDown);
        sl.selectByValue("Teas");

    }




}
