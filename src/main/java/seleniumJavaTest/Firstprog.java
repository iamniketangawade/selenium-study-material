package seleniumJavaTest;

import java.io.Closeable;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import com.google.errorprone.annotations.Var;

public class Firstprog {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		minimize();
		//close();
		//Pagesource();
		//Handlewindow();
	}
	public static void minimize() {
		//(1).minimise widow
		// 1.create a webdriver with chorme object;
	   //2.lauch the browser
		WebDriver mydriver = new ChromeDriver();
		//WebDriver mydriver = new EdgeDriver();
		//3.specifice to go URL..
		mydriver.navigate().to("https://www.bing.com/");
		//mydriver.manage().window().minimize(); //same as fullscreen .etc.
		
		//4.How to get current URL
		System.out.println("The URL ::" + mydriver.getCurrentUrl());
		
		//5.Get window handle;
		System.out.println("Window handle::" + mydriver.getWindowHandle());
		
		//6.how to title of page 
		String title =mydriver.getTitle();
		System.out.println("Title ::" +title );
		
	}
	public static void close() {
		//(2).close
		WebDriver mydriver = new ChromeDriver();
		//3.specifice to go URL..
		mydriver.navigate().to("https://www.youtube.com/");
		mydriver.close();
		mydriver.quit();
	}
	public static void Pagesource() {
		WebDriver mydriver = new ChromeDriver();
		mydriver.navigate().to("https://www.bing.com/");
		
		//Get the current page source.
		String pageSource =mydriver.getPageSource();
		if(pageSource.contains("Search with Microsoft Bing and use the power of AI to find information")) {
			System.out.println("content Exist");
		}else {
			System.out.println("content not Exist");

		}
	}
	public static void Handlewindow() {
		WebDriver mydriver = new ChromeDriver();
		mydriver.navigate().to("https://www.bing.com/");
		
		Set<String> handles=mydriver.getWindowHandles();
		System.out.println(handles);	
	}
	
	public static void Locator() {
		WebDriver mydriver = new ChromeDriver();
		mydriver.navigate().to("https://practicetestautomation.com/practice-test-login//");
		mydriver.manage().window().fullscreen();
		
		//Click the login line
		By locator =By.id("username");
		
		WebElement element =mydriver.findElement(locator);
	
	}
	
	
	
	
}
