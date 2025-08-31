package com.seleniumtest.util;


import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class WebDriverUtil {

	public static WebDriver getChromeDriver() {
		
		
		ChromeOptions options =new ChromeOptions();
		//1.Headless handling
		//options.addArguments("--headless=new"); //Setting for Headless mode of execution
		
		//2.SSL handling:
		//ChromeOptions options =new ChromeOptions();
		//options.setAcceptInsecureCerts(true);  //accpet ssl certificate
		
		//3.To remove small line popup::
		//Disable option::Chrome is being controlled by automated test software.
		//options.setExperimentalOption("excludeSwitches", new String[] {"enable-automation"});
		
		//4.How to open brower in incognito mode.
		//options.addArguments("--incognito");
		
		//5.How to enable plugin\extension in Chrome browser
		File file=new File("C:\\Users\\Niketan.Gawade\\Downloads\\Picture.crx");
		options.addExtensions(file);
		
		
		//----------------------------------------------------------------
		WebDriver mydriver =new ChromeDriver(options);
		return mydriver;
		
		

	}

}
