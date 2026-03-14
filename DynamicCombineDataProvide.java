package DataProviderAnnotation;

import java.io.FileInputStream;
import java.time.Duration;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DynamicCombineDataProvide {

    @DataProvider(name = "dwslogin")
    public Object[][] sender() throws Exception {
        FileInputStream fis = new FileInputStream("C:\\Users\\Sonu\\Desktop\\selenium.xlsx");
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sh = wb.getSheet("Sheet1");

        int rowCount = sh.getPhysicalNumberOfRows();
        int colCount = sh.getRow(0).getPhysicalNumberOfCells();
        System.out.println("Rows: " + rowCount + " === Columns: " + colCount);

        Object[][] obj = new Object[rowCount][colCount];
        DataFormatter formatter = new DataFormatter();

        for (int i = 0; i < rowCount; i++) {
            for (int j = 0; j < colCount; j++) {
                if (sh.getRow(i).getCell(j) != null) {
                    obj[i][j] = formatter.formatCellValue(sh.getRow(i).getCell(j));
                } else {
                    obj[i][j] = ""; // Default value for empty cells
                }
            }
        }

        wb.close();
        fis.close();
        return obj;
    }

    @Test(dataProvider = "dwslogin")
    public void reciever(String username, String password) {
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        // Open website
        driver.get("https://demowebshop.tricentis.com/");

        // Login
        driver.findElement(By.linkText("Log in")).click();
        driver.findElement(By.id("Email")).sendKeys(username);
        driver.findElement(By.id("Password")).sendKeys(password);
        driver.findElement(By.xpath("//input[@value='Log in']")).click();

        driver.quit();
    }
}