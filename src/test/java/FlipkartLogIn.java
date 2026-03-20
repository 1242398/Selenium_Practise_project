import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class FlipkartLogIn extends BaseTest {


    private final By logInDropDown = By.xpath("//span[text()='Login']");

//
//    @BeforeMethod
//    public void openFlipkart() {
//        driver.get("https://www.flipkart.com/");
//    }

    @Test(priority = 1)
    public void logInUrl() {
        System.out.println("The title is: "+driver.getTitle());
        Assert.assertTrue(driver.getTitle().contains("Online Shopping Site for Mobiles"));
    }

    @Test(priority = 2)
    public void clickOnLogIn() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(logInDropDown)).click();
        Assert.assertTrue(driver.getCurrentUrl().contains("flipkart.com"));

    }

}
