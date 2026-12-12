package practice.testng;

import org.testng.annotations.Test;

public class Prioritytest {
	@Test(priority=1)
	public void createContact() {
		System.out.println("test2");
	}
	@Test(priority=2)
	public void modifyContact() {
		System.out.println("test3");
	}
	@Test(priority=3)
	public void deleteContact() {
		System.out.println("test4");
	
	}
}
