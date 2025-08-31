import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.sql.Driver;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.seleniumtest.util.WebDriverUtil;

public class brokenLink {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		WebDriver chromeDriver =WebDriverUtil.getChromeDriver();
		chromeDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		chromeDriver.get("http://www.deadlinkcity.com/");
		chromeDriver.manage().window().maximize();
	
		 //1.First conditions : capture href link
		List<WebElement> alllink=chromeDriver.findElements(By.tagName("a"));
		int numberOfBrokenLink =0;
		int numberOfWorkingLink =0;
		
		for(WebElement link:alllink) {
			String hrefvalue =link.getAttribute("href");
			
			if(hrefvalue== null ||hrefvalue.isEmpty()) {
				System.out.println("hred attribute is null or empty.Not possible to capute the status and not possible to check");
				continue;
			} 
			
			try {
			//2.Second condtion :: hit the url to check status and get status code
			URL linkURL =new URL(hrefvalue); //converted to url format 
			
			HttpURLConnection connectionlinkURL =(HttpURLConnection) linkURL.openConnection();//Opening connection to the server
			connectionlinkURL.connect(); //connect to server and sent request the server.
			
			//Responce code is integer
			if(connectionlinkURL.getResponseCode()>=400) {
				System.out.println(hrefvalue+ " "+connectionlinkURL.getResponseCode() +"--BROKEN LINK");
				numberOfBrokenLink++;
			}
			else {
				System.out.println(hrefvalue+" "+connectionlinkURL.getResponseCode() +" --Not a broken link");
				numberOfWorkingLink++;
			}
			}
			catch (Exception e) {
				// TODO: handle exception
			}

		}
		
		System.out.println("Number of working link ::"+numberOfWorkingLink);
		System.out.println("Number of BROKEN LINK ::"+numberOfBrokenLink);
		
	}

}
