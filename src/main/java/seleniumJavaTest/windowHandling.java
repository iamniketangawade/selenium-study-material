package seleniumJavaTest;


import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


import com.seleniumtest.util.WebDriverUtil;

public class windowHandling {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver chromedriver =WebDriverUtil.getChromeDriver();
		chromedriver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(2000);
		chromedriver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
		
		//varible value
		Set<String> windowIds =chromedriver.getWindowHandles();
		
		/*
		//example1 
		List<String> windowList =new ArrayList<String>(windowIds);
		
		String parentId= windowList.get(0);
		String childId= windowList.get(1);
		
		System.out.println("0 window :: " +chromedriver.getTitle()); 
		
		//switch to window
		'chromedriver.switchTo().window(childId);
		//System.out.println("0 window :: " +chromedriver.getTitle()); 
		*/
		
		//Example 2::
		/*
		for(String windID: windowIds) {
			String title= chromedriver.switchTo().window(windID).getTitle();
			System.out.println(title);
			String windowclose=chromedriver.switchTo().window(windID).getCurrentUrl();
			
			if(chromedriver.getTitle().equals("OrangeHRM")) {
				chromedriver.close();
				break;
			}
		}
		*/
		
	
}
}