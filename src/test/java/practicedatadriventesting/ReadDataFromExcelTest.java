package practicedatadriventesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromExcelTest {
public static void main(String[] args) throws EncryptedDocumentException, IOException {
	//step1 1: get the excel path location & java object of the physical Excelfile
	FileInputStream fis=new FileInputStream("C:\\VtigerTestData.xlsx");
	
	//step 2: open workBook in read Mode
	Workbook wb=WorkbookFactory.create(fis);
	
	//step 3 : get the control of the org sheet
	Sheet sh =wb.getSheet("org");
	
	//step 4: get the control of the 1st Row
	Row row=sh.getRow(1);
	//step 5: get the control of the 2st cell & read the string data 
	Cell cell=row.getCell(3);
	String data =cell.getStringCellValue();
	System.out.println(data);
	
	//step 6: close the workbook
	wb.close();
	
}
}
