package baseUtility;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

public class BaseClass {
@BeforeSuite
public void configBS() {
	System.out.println("BeforeSuite");
}
@BeforeClass
public void configBC() {
	System.out.println("BeforeClass");
}
@BeforeMethod
public void ConfigBM() {
	System.out.println("beforeMethod");
}




}
