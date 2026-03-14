package DataProviderAnnotation;

import java.io.FileInputStream;
import java.time.Duration;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CombineDataProviders {

	@DataProvider (name ="dwslogin")
	public Object[][] sender() throws Exception {
		Object[][] obj = new Object[3][2];
		FileInputStream fis = new FileInputStream("C:\\Users\\Sonu\\Desktop\\TesTNG\\src\\test\\resources");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1");
		obj[0][0] = sh.getRow(0).getCell(0).toString();
		obj[0][1] = sh.getRow(0).getCell(1).toString();
		obj[1][0] = sh.getRow(1).getCell(0).toString();
		obj[1][1] = sh.getRow(1).getCell(1).toString();
		obj[2][0] = sh.getRow(2).getCell(0).toString();
		obj[2][1] = sh.getRow(2).getCell(1).toString();

		return obj;
		
	}
	@Test (dataProvider = "dwslogin")
	public void reciever(String username,String password) {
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
