package practicedatadriventesting;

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
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class SeleniumtestReadDataFromRunTime {
 @Test
 public void seleniumTest() throws IOException {
	
			//step3 :read comman data from cmd line 
			String BROWSER=System.getProperty("browser");
			String URL=System.getProperty("url");
			String USERNAME = System.getProperty("username");
			String PASSWORD = System.getProperty("password");
			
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
			
	 
 
	
}
}
