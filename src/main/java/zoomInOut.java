import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

import com.seleniumtest.util.WebDriverUtil;

public class zoomInOut {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver chromeDriver =WebDriverUtil.getChromeDriver();
		chromeDriver.get("https://demo.opencart.com.gr/index.php?route=common/home");	
		chromeDriver.manage().window().maximize(); 
		
		JavascriptExecutor js =(JavascriptExecutor)chromeDriver;
		js.executeScript("document.body.style.zoom='50%'"); //set level to 50%
		
	}

}
