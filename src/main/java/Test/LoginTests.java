package Test;

import Pages.Login;
import Utilities.TestBase;
import org.testng.annotations.Test;


public class LoginTests extends TestBase {
    Login Login1=new Login(driver);
    @Test
    public void loginTest() throws InterruptedException {
        Login1 = new Login(driver);
        Login1.login("standard_user","secret_sauce");
    }

}
