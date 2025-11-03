package Pages;

import Utilities.TestBase;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login extends TestBase {
    public Login(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);


    }
    @FindBy(id = "user-name")
    WebElement userName;
    @FindBy(id = "password")
    WebElement password;
     @FindBy(id = "login-button")
    WebElement loginButton;


     public void enterUserName(String userName) throws InterruptedException {
         this.userName.sendKeys(userName);
     }
     public void enterPassword(String password) throws InterruptedException {
         this.password.sendKeys(password);
     }
     public void clickLoginButton() throws InterruptedException {
         this.loginButton.click();
     }

     public void login(String userName , String password ) throws InterruptedException {
         enterUserName(userName);
         enterPassword(password);
         clickLoginButton();
     }

}
