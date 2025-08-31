package com.seleniumtest.util;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class dropdownHandling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		dropdown();
	}
	public static void dropdown() {
		WebDriver chromedriver=new WebDriverUtil().getChromeDriver();
		chromedriver.get("https://testautomationpractice.blogspot.com/");
		
		WebElement dropdown =chromedriver.findElement(By.xpath("//select[@id='country']"));
		Select dropdownCountry =new Select(dropdown); //special type of select class
		
		//select option from drop down
		//1.selectByVisibleText
		dropdownCountry.selectByVisibleText("India");
		//2.selectByValue
		dropdownCountry.selectByValue("japan");
		//3.selectByIndex
		dropdownCountry.selectByIndex(2);
		
		//4.count in dropdown(size in dropdown)
		List<WebElement> alldropC =dropdownCountry.getOptions();
		System.out.println("size " +alldropC.size());
		
		//5.
		for(int i=0; i<alldropC.size();i++) {
			System.out.println("alldropC.get(i).getText()");
		}
		
		
	}
}
