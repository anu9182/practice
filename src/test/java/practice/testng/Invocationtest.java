package practice.testng;

import org.testng.annotations.Test;

public class Invocationtest {
	@Test(invocationCount = 10)
	public void createContact() {
		System.out.println("test2");
	}
	@Test (enabled = false)
	public void modifyContact() {
		System.out.println("test3");
	}
}
