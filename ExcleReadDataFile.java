package DataProviderAnnotation;

import java.io.FileInputStream;
import java.io.File;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class ExcleReadDataFile {

    @Test
    public void readExcel() throws Exception {

        // ✅ Correct path format
        File file = new File("C:\\Users\\Sonu\\eclipse-workspace\\j2ee\\selenium  E6 4 to 6 batch\\MavenAutomationProject\\TesTNG\\src\\test\\resources\\abc.xlsx");

        FileInputStream fis = new FileInputStream(file);

        Workbook wb = WorkbookFactory.create(fis);

        Sheet sh = wb.getSheet("Sheet1");

        String email1 = sh.getRow(0).getCell(0).toString();

        System.out.println(email1);

        wb.close();
        fis.close();
    }
}