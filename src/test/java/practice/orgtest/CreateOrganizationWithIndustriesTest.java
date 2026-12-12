package practice.orgtest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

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

public class CreateOrganizationWithIndustriesTest {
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
		Sheet sh =wb.getSheet("org");
		Row row=sh.getRow(4);
		 String orgname = row.getCell(2).toString() +randomInt;
		 String industry = row.getCell(3).toString();
		 String type = row.getCell(4).toString();
		 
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
		//if want to dropdown we go for select class
		WebElement wbsel1 = driver.findElement(By.name("industry"));
		Select sel1=new Select(wbsel1);
		sel1.selectByVisibleText(industry);
		WebElement wbsel2 = driver.findElement(By.name("accounttype"));
		Select sel2=new Select(wbsel2);
		sel2.selectByVisibleText(type);
		
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		
		
		//verify the industry and type info
		String actindustry = driver.findElement(By.id("dtlview_Industry")).getText();
	    if(actindustry.equals(industry))
	    {
	    	System.out.println(industry+"information is verify===>PASS");
	    }
	    else {
	    	System.out.println(industry+"information is verify===>FAIL");
	    }
	    String acttype = driver.findElement(By.id("dtlview_Type")).getText();
	    if(acttype.equals(type))
	    {
	    	System.out.println(type+"information is verify===>PASS");
	    }
	    else {
	    	System.out.println(type+"information is verify===>FAIL");
	    }
	    
		//step 5:log out
		Thread.sleep(3000);
		Actions act =new Actions(driver);
		act.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();
		driver.findElement(By.linkText("Sign Out")).click();
	     
		driver.quit();
					
   }
}
