package practice.contacttest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Properties;
import java.util.Random;
import java.util.Set;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class CreateContactWithOrgTest {
	
	public static void main(String[] args) throws IOException, InterruptedException {
		//step1 : get the java representation object of the pysical file
		FileInputStream fis= new FileInputStream("./src/test/resources/commondata.properties");
		Properties pobj =new Properties();
		pobj.load(fis);
		String BROWSER=pobj.getProperty("browser");
		String URL=pobj.getProperty("url");
		String USERNAME = pobj.getProperty("username");
		String PASSWORD = pobj.getProperty("password");
		
		//generate the random number
		Random random = new Random();
		int randomInt=random.nextInt(1000);
		
		//read test Script data from excel file
	    FileInputStream fise=new FileInputStream("./src/test/resources/Copy of testdata.xlsx");
		Workbook wb=WorkbookFactory.create(fise);
		Sheet sh =wb.getSheet("con");
		Row row=sh.getRow(7);
		 String orgname = row.getCell(2).toString() +randomInt;
		 String contactlastName = row.getCell(3).toString() +randomInt;
		//System.out.println(data);
		wb.close();
		//cross browser testing achiveing polymorphism
        WebDriver driver= null;
		if(BROWSER.equals("chrome")) {
			driver=new ChromeDriver();}
		else if(BROWSER.equals("edge")) {
			driver=new EdgeDriver();
		}
		else if(BROWSER.equals("Firefox")) {
			driver=new FirefoxDriver();
		}
		else {
			driver=new ChromeDriver();
		}
		//implicite wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(URL);
		
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();
		//step 2: navigate to organization module
		driver.findElement(By.linkText("Organizations")).click();
		//step 3: click on create org btn
		driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		
		//step 4: click all the details & create new organization 
		driver.findElement(By.name("accountname")).sendKeys(orgname);
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		
		//verify header msg Expected result
		String headerInfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if(headerInfo.contains(orgname))
		{
			System.out.println(orgname+"header is verified===>PASS");
		}
		else {
			System.out.println(orgname+"header is varify ====>FAIL");
		}
		//step 5: navigate to contact module
		
		driver.findElement(By.linkText("Contacts")).click();
		//step 6: click on create org btn
		driver.findElement(By.xpath("//img[@alt='Create Contact...']")).click();
				
		//step 7: click all the details & create new organization 
		driver.findElement(By.name("lastname")).sendKeys(contactlastName);
		driver.findElement(By.xpath("//input[@name='account_name']/following-sibling::img")).click();
		
		//switch to child window
		Set<String> set = driver.getWindowHandles();
		
		Iterator<String> it = set.iterator();
		
		while(it.hasNext()) {
			String windowID = it.next();
			driver.switchTo().window(windowID);
			
			String actUrl = driver.getCurrentUrl();
			if(actUrl.contains("module=Accounts")) {
				break;
			}
		}
		driver.findElement(By.name("search_text")).sendKeys(orgname);
		driver.findElement(By.name("search")).click();
		driver.findElement(By.xpath("//a[text()='"+orgname+"']")).click();
		Thread.sleep(3000);
		
		//switch to parent window
         Set<String> set1 = driver.getWindowHandles();
		
		Iterator<String> it1 = set.iterator();
		
		while(it1.hasNext()) {
			String windowID = it1.next();
			driver.switchTo().window(windowID);
			
			String actUrl = driver.getCurrentUrl();
			if(actUrl.contains("module=Contacts")) {
				break;
			}
		}
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		//verify header msg Expected result
		 headerInfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if(headerInfo.contains(contactlastName))
		{
			System.out.println(contactlastName+"header is verified===>PASS");
		}
		else {
			System.out.println(contactlastName+"header is varify ====>FAIL");
		}
				//veridfy header org name info Expected result
				String actOrgName = driver.findElement(By.id("mouseArea_Organization Name")).getText();
				if(actOrgName.contains(orgname))
				{
					System.out.println(orgname+"information is created===>PASS");
				}
				else {
					System.out.println(orgname+"information is created===>FAIL");
				}
		//step 5:log out
		Thread.sleep(3000);
		Actions act =new Actions(driver);
		act.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();
		driver.findElement(By.linkText("Sign Out")).click();
	     //System.out.println(PASSWORD);
		driver.quit();
					
   }
}
