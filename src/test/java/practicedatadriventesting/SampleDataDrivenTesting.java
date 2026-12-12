package practicedatadriventesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class SampleDataDrivenTesting {

	public static void main(String[] args) throws IOException {
		//step1 : get the java representation object of the pysical file
		FileInputStream fis= new FileInputStream("C:\\Users\\Anusha\\OneDrive\\Desktop\\commondata.properties");
		//step2 : usingProperties class , load all the keys
		Properties pobj =new Properties();
		pobj.load(fis);
		//step3 : get the value based on key
		System.out.println(pobj.getProperty("url"));
		
	}
}
