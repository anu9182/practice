package practice.contacttest;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class CreateContactWithSupportDateTest {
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
		Row row=sh.getRow(4);
		 String lastName = row.getCell(2).toString() +randomInt;
		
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
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(URL);
		
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();
		//step 2: navigate to contact module
		driver.findElement(By.linkText("Contacts")).click();
		//step 3: click on create org btn
		driver.findElement(By.xpath("//img[@alt='Create Contact...']")).click();
		
		//step 4: click all the details & create new cantact
		
		Date dateobj = new Date();
		SimpleDateFormat sim =new SimpleDateFormat("yyyy-MM-dd");
		String startdate=sim.format(dateobj);
		
		//it is class
		Calendar cal = sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH,30);
		String enddate=sim.format(cal.getTime());
		
		driver.findElement(By.name("lastname")).sendKeys(lastName);
		driver.findElement(By.name("support_start_date")).clear();
		Thread.sleep(3000);
		driver.findElement(By.name("support_start_date")).sendKeys(startdate);
		
		driver.findElement(By.name("support_end_date")).clear();
		Thread.sleep(3000);
		driver.findElement(By.name("support_end_date")).sendKeys(enddate);
		
		
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		
		//verify supp start date
		String actstartdate = driver.findElement(By.id("dtlview_Support Start Date")).getText();
		if(actstartdate.equals(startdate))
		{
			System.out.println(startdate+"header is verified===>PASS");
		}
		else {
			System.out.println(startdate+"header is varify ====>FAIL");
		}
		//verify supp end date
		String actenddate = driver.findElement(By.id("dtlview_Support End Date")).getText();
		if(actenddate.equals(enddate))
		{
			System.out.println(enddate+"header is verified===>PASS");
		}
		else {
			System.out.println(enddate+"header is varify ====>FAIL");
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
