package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage  {

    private final WebDriver driver;


    public HomePage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    @FindBy (xpath="//span[text()='Cart']")
     WebElement cart;


    public String validateCart() throws InterruptedException {
    Thread.sleep(3000);
//    String cartText= driver.findElement(By.xpath("//span[text()='Cart']")).getText();
        String cartText= cart.getText();
    System.out.println("The value is:" +cartText);
    return cartText;
    }


}
