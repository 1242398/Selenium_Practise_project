import Pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.Set;

public class HomeTest extends BaseTest{

    private HomePage homepage;

    @BeforeMethod
    public void initPage() {
        homepage = new HomePage(driver);
    }

 @Test
    public void cart() throws InterruptedException {
        String cartText =homepage.validateCart();

        Assert.assertEquals(cartText,"Cart");

        Set<String> set = driver.getWindowHandles();
        for(String wind:set){
            driver.switchTo().window(wind);
        }

    }

}
