import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;
import java.util.concurrent.TimeUnit;

public class Basics {
    WebDriver driver = new ChromeDriver();
    public static void main(String[] args) throws InterruptedException {
        System.out.println("hebaalbaw");
//        WebDriver driver = new ChromeDriver();
    }
    @Test
    public void BrowswerComands () throws InterruptedException {
        driver.get("https://www.google.com");
        driver.manage().window().maximize();
        driver.navigate().to("https://www.facebook.com");
        TimeUnit.SECONDS.sleep(3);
        driver.navigate().back();
        TimeUnit.SECONDS.sleep(3);
        driver.navigate().forward();
        TimeUnit.SECONDS.sleep(3);
        driver.navigate().refresh();
        Thread.sleep(5000);
//        driver.close();  // closes the current tab
        driver.quit(); //closes the whole driver
    }
    @Test
    public void BrowserOptions() throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
//        options.addArguments("--window-size=1920,1080");
//        options.addArguments("--ignore-certificate-errors"); ssl problems
        options.addArguments("--incognito");
//        options.addArguments("--disable-extensions");
        driver = new ChromeDriver(options);
        driver.get("https://www.facebook.com");
//        TimeUnit.SECONDS.sleep(3);
        driver.quit();

    }
    @Test
    public void BrowserOptionsHeadless() throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new"); // dose the run process without showing it
        driver = new ChromeDriver(options);
        driver.get("https://www.facebook.com");
        TimeUnit.SECONDS.sleep(3);
        driver.quit();
    }
    @Test
    public void Locators() throws InterruptedException {
        driver.get("https://www.google.com");
        driver.manage().window().maximize();
        driver.navigate().to("https://www.saucedemo.com/");
        Thread.sleep(5000);
        driver.findElement(By.id("user-name")).sendKeys("standard_user"); //(ctrl + d) to duplicate the line

//        driver.findElement(By.id("user-name")).clear();
//        Thread.sleep(5000);
//        driver.findElement(By.id("user-name")).sendKeys("standard_user2");   Testing the clear function

        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.name("login-button")).click();
        String PageName = driver.findElement(By.xpath("//span[@data-test='title']")).getText();
        System.out.println(PageName); // هدول السطرين ممكن يستعملو مشان تتاكدي انك بصفحة معينة مثلا او بدك تتاكدي من الرسالة الصحيحة الي بتطلع

        Thread.sleep(5000);
    }
//    another way to do the prievious test
    @Test
    public void Actions() throws InterruptedException {
        driver.get("https://www.saucedemo.com/");
        TimeUnit.SECONDS.sleep(3);

        WebElement username = driver.findElement(By.id("user-name"));
        WebElement password = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.id("login-button"));

        Actions actions = new Actions(driver);
        actions.sendKeys(username, "standard_user").perform();
        actions.sendKeys(password, "secret_sauce").perform();
        actions.click(loginButton).perform();





    }
}
