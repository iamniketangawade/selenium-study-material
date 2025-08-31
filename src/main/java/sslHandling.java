import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import com.seleniumtest.util.WebDriverUtil;

public class sslHandling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//ssl handling:: 
		
		//ChromeOptions options =new ChromeOptions();
		//options.setAcceptInsecureCerts(true);  //accpet ssl certificate
		
		WebDriver chromedriver =WebDriverUtil.getChromeDriver();
		chromedriver.get("https://expired.badssl.com/");
		
		System.out.println(chromedriver.getTitle());
		
		
		
		
	}

}
