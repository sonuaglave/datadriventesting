package DataProviderAnnotation;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Driver;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class RealTimePoperties {

	public static WebDriver driver= null;
	@Test
	public void login() throws Exception {
		
		Properties pro = new Properties();
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\config.properties");
		pro.load(fis);
		String bro = pro.getProperty("br");
		System.out.println(bro);
		String url = pro.getProperty("url");
		System.out.println(url);
		String username = pro.getProperty("username");
		System.out.println(username);
		String userpass = pro.getProperty("userpass");
		System.out.println(userpass);
		
		if (bro.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (bro.equalsIgnoreCase("edge")) {
			driver = new ChromeDriver();
		} else if (bro.equals("firefox")) {
			driver = new ChromeDriver();
		}else {
			driver = new ChromeDriver();
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		Thread.sleep(2000);
		driver.get(url);
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys(username);
		driver.findElement(By.id("Password")).sendKeys(userpass);
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		Thread.sleep(2000);
		driver.close();
	}
}
