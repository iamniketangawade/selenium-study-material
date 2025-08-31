import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;

import com.seleniumtest.util.WebDriverUtil;

public class shadowDOM {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver chromeDriver =WebDriverUtil.getChromeDriver();
		
		chromeDriver.get("https://books-pwakit.appspot.com/");
		
	
	
		 SearchContext shadow = chromeDriver.findElement(By.cssSelector("book-app[apptitle='BOOKS']")).getShadowRoot();
		Thread.sleep(1000);
		shadow.findElement(By.cssSelector("#input")).sendKeys("Hi Niketan");
	}

}
