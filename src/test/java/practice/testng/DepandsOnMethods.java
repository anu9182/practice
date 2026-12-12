package practice.testng;

import org.testng.annotations.Test;

public class DepandsOnMethods {
@Test
public void createContact() {
	System.out.println("create contact name");
}
@Test(dependsOnMethods ="createContact")
public void modifyContact() {
	System.out.println("modify the contact method");
}
@Test(dependsOnMethods ="modifyContact")
public void deleteContact() {
	System.out.println("delete the contact");
}
}
