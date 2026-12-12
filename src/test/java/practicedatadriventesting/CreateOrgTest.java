package practicedatadriventesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;
import java.util.Scanner;

import org.apache.poi.ss.usermodel.Cell;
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
import org.testng.annotations.Test;

public class CreateOrgTest {
@Test
public void orgtest() throws IOException, InterruptedException{
	//step1 : get the java representation object of the pysical file
			FileInputStream fis= new FileInputStream("./src/test/resources/commondata.properties");
			//step2 : usingProperties class , load all the keys
			Properties pobj =new Properties();
			pobj.load(fis);
			//step3 : read common data from property file
			String URL =pobj.getProperty("url");
			String BROWSER =pobj.getProperty("browser");
			String USERNAME =pobj.getProperty("username");
			String PASSWORD =pobj.getProperty("password");
			
//			//step3 : read common data from cmd line
//			String URL =System.getProperty("url");
//			String BROWSER =System.getProperty("browser");
//			String USERNAME =System.getProperty("username");
//			String PASSWORD =System.getProperty("password");
			
			//generate the random number
			Random random = new Random();
			int randomInt=random.nextInt(1000);
			
			//read test Script data from excel file
		    FileInputStream fise=new FileInputStream("./src/test/resources/Copy of testdata.xlsx");
			Workbook wb=WorkbookFactory.create(fise);
			Sheet sh =wb.getSheet("org");
			Row row=sh.getRow(1);
			 String orgname = row.getCell(2).toString() +randomInt;
			//System.out.println(data);
			wb.close();
			
//			Scanner s=new Scanner(System.in);
//			System.out.println("enter the browser");
//			String browser=s.next();
			
			
			WebDriver driver= null;
			if(BROWSER.equals("chrome")) {
				driver=new ChromeDriver();}
			else if(BROWSER.equals("edge")) {
				driver=new EdgeDriver();
			}
			else if(BROWSER.equals("Firefox")) {
				driver=new FirefoxDriver();
			}
			//implicite wait
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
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
			Thread.sleep(3000);
			//step 5: logout process
			Actions act=new Actions(driver);
			act.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();
			driver.findElement(By.linkText("Sign Out")).click();
			 driver.quit();
			}
}
