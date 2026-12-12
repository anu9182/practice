package practicedatadriventesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataBackToExcelTest {
public static void main(String[] args) throws EncryptedDocumentException, IOException {
	//step1 1: get the excel path location & java object of the physical Excelfile
		FileInputStream fis=new FileInputStream("./src/test/resources/Copy of testdata.xlsx");
		
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh =wb.getSheet("org");
		Row row = sh.getRow(1);
		Cell cel = row.createCell(4);
		cel.setCellType(CellType.STRING);
		cel.setCellValue("FAIL");
		
		FileOutputStream fos=new FileOutputStream("./src/test/resources/Copy of testdata.xlsx");
		//save the file
		wb.write(fos);
		wb.close();
		System.out.println("executed");
}
}
