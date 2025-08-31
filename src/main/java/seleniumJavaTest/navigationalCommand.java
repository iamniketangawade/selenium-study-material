package seleniumJavaTest;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class navigationalCommand {

	public static void main(String[] args) throws MalformedURLException {
		// TODO Auto-generated method stub
		navigational();
	}
	public static void navigational() throws MalformedURLException {
		WebDriver mydriver =new ChromeDriver();
		//navigate().to() command:
		@SuppressWarnings("deprecation")
		URL url = new URL("https://www.amazon.in/ref=nav_logo");
		mydriver.navigate().to(url);
		@SuppressWarnings("deprecation")
		URL url11 = new URL("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		mydriver.navigate().to(url11);

		
		
		mydriver.navigate().back();
		System.out.println("back URL::  "+mydriver.getCurrentUrl());
		
		mydriver.navigate().forward();
		System.out.println("back URL::  "+mydriver.getCurrentUrl());
		
		
	}

}
