import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.seleniumtest.util.WebDriverUtil;

public class DatePicker {
	
	static void datePickerFutureDate(WebDriver chromedriver,String year,String date,String month) {
		while(true) {
			String pagemonth =chromedriver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			String pageyear =chromedriver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
			
			if(pagemonth.equals(month) && pageyear.equals(year)) {
				
				break;
			}		
			
				chromedriver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
		}			
				
				List<WebElement> allDates =chromedriver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
				for(WebElement dateC:allDates) {
					if(dateC.getText().equals(date)) {
						dateC.click();
						break;
					}
				}
		
	}
	static void datePickerPastDate(WebDriver chromedriver,String year,String date,String month) {
		while(true) {
			String pagemonth =chromedriver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			String pageyear =chromedriver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
			
			if(pagemonth.equals(month) && pageyear.equals(year)) {
				
				break;
			}		
			
				chromedriver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();
		}			
				
				List<WebElement> allDates =chromedriver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
				for(WebElement dateC:allDates) {
					if(dateC.getText().equals(date)) {
						dateC.click();
						break;
					}
				}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Method 3:: Using user defined 
		/*
		WebDriver chromedriver = WebDriverUtil.getChromeDriver();
		chromedriver.get("https://jqueryui.com/datepicker/");

		// swicth to frame
		chromedriver.switchTo().frame(0);
		
		chromedriver.findElement(By.xpath("//input[@id='datepicker']")).click();
		//datePickerPastDate(chromedriver, "16", "11", "2020");
		datePickerFutureDate(chromedriver, "2027","16","November");
		//datepicker1();
	*/
		datepicker2();
		
	}
	
	public void datepicker1() {


		WebDriver chromedriver = WebDriverUtil.getChromeDriver();
		chromedriver.get("https://jqueryui.com/datepicker/");

		// swicth to frame
		chromedriver.switchTo().frame(0);

		// 1. method and logic :::send key handle date picker
		// chromedriver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("16/11/1995");

		//Method 2::: 
		
		// clicking and selecting date
		//expected data
		String year = "2027";
		String date = "21";
		String month = "November";

		chromedriver.findElement(By.xpath("//input[@id='datepicker']")).click();
		//using looping statement 
		//select 
		while(true) {
			String pagemonth =chromedriver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			String pageyear =chromedriver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
			
			if(pagemonth.equals(month) && pageyear.equals(year)) {
				
				break;
			}		
			
				chromedriver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
		}			
				
				List<WebElement> allDates =chromedriver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
				for(WebElement dateC:allDates) {
					if(dateC.getText().equals(date)) {
						dateC.click();
						break;
					}
				}
			
				/*
				else if(Integer.parseInt(pageyear) <Integer.parseInt(year) ) {
				chromedriver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
				System.out.print(pageyear +">" +year);	
				
				}
				else if(Integer.parseInt(pageyear) >Integer.parseInt(year)){
				chromedriver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();
				System.out.print(pageyear +"," +year);
				}
				*/
	

		
		
	}
	
	public static void datepicker2(){
		//Method 4:: for dropdown calender
		WebDriver chromedriver = WebDriverUtil.getChromeDriver();
		chromedriver.get("https://testautomationpractice.blogspot.com/");
		
	
		//Select Month
		chromedriver.findElement(By.xpath("//input[@id='txtDate']")).click();
		WebElement yearDropDown =chromedriver.findElement(By.xpath("//select[@aria-label='Select year']"));
		Select selectYear =new Select(yearDropDown);
		selectYear.selectByVisibleText("2026");
		
		WebElement monthDropDown =chromedriver.findElement(By.xpath("select[aria-label='Select month']"));
		Select selectMonth =new Select(monthDropDown);
		selectMonth.selectByVisibleText("Nov");
		
		
	}
	
	
	
}
