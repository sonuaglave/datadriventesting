package DataProviderAnnotation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DifferentData {

    @DataProvider(name = "dwslogin")
    public Object[][] sender() {

        Object[][] obj = new Object[3][2];

        obj[0][0] = "admin01@gmail.com";
        obj[0][1] = "admin01";

        obj[1][0] = "admin02@gmail.com";
        obj[1][1] = "admin02";

        obj[2][0] = "admin03@gmail.com";
        obj[2][1] = "admin03";

        return obj;
    }

    @Test(dataProvider = "dwslogin")
    public void receiver(String username, String password) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        // Open website (MISSING STEP)
        driver.get("https://demowebshop.tricentis.com/");

        // Login
        driver.findElement(By.linkText("Log in")).click();

        driver.findElement(By.id("Email")).sendKeys(username);

        driver.findElement(By.id("Password")).sendKeys(password);

        driver.findElement(By.xpath("//input[@value='Log in']")).click();

        driver.quit();
    }
}