import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import com.seleniumtest.util.WebDriverUtil;

public class enableExtensionRuntime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Enabling extension\plugin in browser runtime
		//---------------------------------------------
		//Step 1 :: Add CRX extractor in browser to chrome browser
		//Step 2 ::Capture CRX file and download using CRX extractor Extension
		
		ChromeOptions options =new ChromeOptions();
		
		//Using chrome option 
		File file=new File("C:\\Users\\Niketan.Gawade\\Downloads\\Picture.crx");
		options.addExtensions(file);
		WebDriver mydriver =new ChromeDriver(options);
		mydriver.get("https://demo.nopcommerce.com/");
		
		
		
	}

}
