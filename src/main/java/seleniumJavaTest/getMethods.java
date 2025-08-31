package seleniumJavaTest;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class getMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		getmethod();
	}
	public static void getmethod() {
		WebDriver mydriver =new ChromeDriver();
		
		//Using get method going above url
		mydriver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		//get title
		//String title= mydriver.getTitle(); 
		//System.out.println(title);
		System.out.println(" ");
		
		//get currentURL
		//String currentURL= mydriver.getCurrentUrl(); 
		//System.out.println(currentURL);
		System.out.println(" ");
		
		//get page source
		//String pageSource= mydriver.getPageSource(); 
		//System.out.println(pageSource);
		System.out.println(" ");
		
		//Get windowHandle
		//String singlewindow= mydriver.getWindowHandle(); 
		//String title= mydriver.getTitle(); 
		//System.out.println("window :: "+singlewindow);  //window id are dyanamic
		//System.out.println(title);
		System.out.println(" ");
		
		//get multiple window handles
		mydriver.findElement(By.xpath("//button[normalize-space()=\"Login\"]")).click();
		
		
		Set<String> multiwindow= mydriver.getWindowHandles();  //set collection does not duplicates
		String title= mydriver.getTitle(); 
		System.out.println("window :: "+multiwindow);  //window id are dyanamic
		System.out.println(title);
		System.out.println(" ");
		
		
		
		
	}

}
