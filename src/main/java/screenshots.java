import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.seleniumtest.util.WebDriverUtil;

public class screenshots {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver chromeDriver = WebDriverUtil.getChromeDriver();
		chromeDriver.get("https://demo.nopcommerce.com");
		chromeDriver.manage().window().maximize();

		// 1. Full page screenshot
		/*
		TakesScreenshot screenshot = (TakesScreenshot) chromeDriver;

		File screenShotCapture = screenshot.getScreenshotAs(OutputType.FILE); // this command screencapture in File type
		File storeScreenShot = new File("C:\\automation\\Screenshots\\AutomationScreenshot.jpg");// this created object
																									// new file
		screenShotCapture.renameTo(storeScreenShot);
		*/
		
		//2. How to capture specific area of the page
		/*
		WebElement captureElement =chromeDriver.findElement(By.xpath("//div[@class='product-grid home-page-product-grid']"));
		File screenShotCapture = captureElement.getScreenshotAs(OutputType.FILE);
		File storeScreenShot = new File("C:\\automation\\Screenshots\\FeatureProduct.jpg");// this created object
		screenShotCapture.renameTo(storeScreenShot);
		*/
		
		
		//3.capturing specific logo, images screenshot of webelement
		WebElement captureElement =chromeDriver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
		File screenShotCapture = captureElement.getScreenshotAs(OutputType.FILE);
		File storeScreenShot = new File("C:\\automation\\Screenshots\\logo.jpg");// this created object
		screenShotCapture.renameTo(storeScreenShot);
		
		


	}

}
