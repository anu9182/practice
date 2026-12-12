package practicedatadriventesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadMultipledatafromExcel {
	
      public static void main(String[] args) throws EncryptedDocumentException, IOException {
    	  FileInputStream fis =new FileInputStream("C:\\product.xlsx");
    	   Workbook wb = WorkbookFactory.create(fis);
    	   
    	   Sheet sh = wb.getSheet("Sheet1");
    	  int rowCount = sh.getLastRowNum();
    	  
    	   for(int i=0;i<=rowCount;i++) {
    		   Row row = sh.getRow(i);
    	      String cell1 = row.getCell(0).toString();
    	      String cell2 = row.getCell(1).toString();    	 
    	      System.out.println(cell1 +"\t"+cell2);
    	   }
    	   wb.close();
    	 
    	 
    	  
    	   
    	  
	
}
}
