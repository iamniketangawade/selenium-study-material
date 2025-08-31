package com.seleniumtest.util;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class dropdownExcersice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	dropdownExcercise2();
	}
	public static void dropdownExcercise1() {
		WebDriver chromedriver =WebDriverUtil.getChromeDriver();
		chromedriver.get("https://www.jquery-az.com/boots/demo.php?ex=63.0_2");
		
		chromedriver.findElement(By.xpath("//button[@class='multiselect dropdown-toggle btn btn-default']")).click();
		//1. single option select
		chromedriver.findElement(By.xpath("//input[@value='Java']")).click();
		
		//2.how to capture in all dropdowns
		 List<WebElement> alldropdown=chromedriver.findElements(By.xpath("//ul[contains(@class,'multiselect')]//label"));
		System.out.println("Size ::" +alldropdown.size());
		
		//3.Print all element in console
		/*
		for(WebElement alllist :alldropdown) {
			System.out.println(alllist.getText());
		}
		*/
		
		//4.select multiple dropdown
		for(WebElement alllist :alldropdown) {
			if(alllist.getText().equals("C#") ||alllist.getText().equals("MySQL")) {
				alllist.click();
			}
		}
		
	
	}
	//********
	//Hidden dropdown
	public static void dropdownExcercise2(){
		WebDriver chromedriver =WebDriverUtil.getChromeDriver();
		chromedriver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		//Login: Username and password
		chromedriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));      //Wait every 10 sec
		
		chromedriver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin"); //Username sendkey
		chromedriver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");  //Password sendkeys
		chromedriver.findElement(By.xpath("//button[@type='submit']")).click(); //Click on submit button 
		
		//After login click on PIM
		chromedriver.findElement(By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'][normalize-space()='PIM']")).click();
		
		//select dropdown
		chromedriver.findElement(By.xpath("//i[@class='oxd-icon bi-caret-up-fill oxd-select-text--arrow']")).click();
		
		//select single designation option
		
		
		
	}
	
}
