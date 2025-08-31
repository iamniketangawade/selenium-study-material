package seleniumJavaTest;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

		// TODO Auto-generated method stub
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//elements();
		//loct();
		//link();
		amazon();
		
		
	}
	
	//findElement :: will locate single element 
	//findElements :: will locate multiple element

	public static void amazon() {
		WebDriver mydriver =new ChromeDriver();
		mydriver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=14881691621682437278&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9304056&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
		mydriver.findElement(By.id("twotabsearchtextbox")).sendKeys("Hello");
		
		//Tag and class 
		List<WebElement> headerlink= mydriver.findElements(By.className("nav-li"));
		//how to find size or count in list
		System.out.println("Count link in Header ::"+ headerlink.size());	
		
		//How to find all link in Page
		List<WebElement> pagelink= mydriver.findElements(By.tagName("a"));
		System.out.println("Count link in Page ::"+ pagelink.size());	
		
		//How to find how many images should have in web page
		List<WebElement> Images=mydriver.findElements(By.tagName("img"));
		System.out.println("Count of image are in webpage:: " +Images.size());
		
	
	}
	public static void elements() {
		//using findelement passing content
		WebDriver mydriver =new ChromeDriver();
		mydriver.get("https://practicetestautomation.com/practice-test-login/");
		mydriver.findElement(By.name("username")).sendKeys("Admin");
	}

	public static void loct() {
		WebDriver mydriver =new ChromeDriver();
		//Using isdisplayed
		mydriver.get("https://practicetestautomation.com/practice-test-login/");
		boolean logo= mydriver.findElement(By.id("submit")).isDisplayed();
		System.out.println(logo);
	}
	public static void link() {
		WebDriver mydriver =new ChromeDriver();
		//Using link
		mydriver.get("https://practicetestautomation.com/practice-test-login/");
		mydriver.findElement(By.linkText("Practice")).click();
	}

}
