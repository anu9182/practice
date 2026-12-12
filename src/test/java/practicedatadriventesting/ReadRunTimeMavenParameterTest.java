package practicedatadriventesting;

import org.testng.annotations.Test;

public class ReadRunTimeMavenParameterTest {
@Test
public void runTimeParametertest() {
	String URL =System.getProperty("url");
	String BROWSER =System.getProperty("browser");
	String USERNAME =System.getProperty("username");
	String PASSWORD =System.getProperty("password");
	System.out.println("Evn data ==>URL==>"+URL);
	System.out.println("Evn data ==>BROWSER==>"+BROWSER);
	System.out.println("Evn data ==>USERNAME==>"+USERNAME);
	System.out.println("Evn data ==>PASSWORD==>"+PASSWORD);
}
}
