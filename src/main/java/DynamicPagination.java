import java.time.Duration;

import org.openqa.selenium.WebDriver;

import com.seleniumtest.util.WebDriverUtil;

public class DynamicPagination {
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
	PageHandling();
	
	}
	public static void PageHandling() {
		WebDriver chromedriver =WebDriverUtil.getChromeDriver();
		
		chromedriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		chromedriver.get("https://demo.opencart.com/admin/index.php");
	}
}
