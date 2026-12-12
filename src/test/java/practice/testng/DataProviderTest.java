package practice.testng;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderTest {
@Test(dataProvider="getData")
public void createContact(String firstname,String lastname) {
   System.out.println("FirstName :" + firstname + " ,lastName :" + lastname);
}
@DataProvider
public Object[][]  getData() {
	Object[][] objArr = new Object[3][2];
	objArr[0][0] = "deepak";
	objArr[0][1] ="hr";
	
	objArr[1][0] = "sam";
	objArr[1][1] ="sh";
	
	objArr[2][0] = "jhon";
	objArr[2][1] ="smith";
	
	return objArr;
	
}

}
