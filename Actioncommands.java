//Write a program using selenium web driver , perform operation using actions also count 
//and print number of links present in download page


package com.Actions.Test;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Actioncommands 
{
	WebDriver driver;
	List<WebElement> list;
	
	@Test
	public void mouseOver()throws Exception 
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.easycalculation.com/");
		
		WebElement ele = driver.findElement(By.xpath("//a[@href='#']"));
		Actions act = new Actions(driver);
		act.moveToElement(ele).build().perform();
		
		list = driver.findElements(By.tagName("a"));
		System.out.println("Number of links : "+ list.size());
		for (int i=0; i<list.size();i++) 
		{
			System.out.println(list.get(i).getText());
		}
		Thread.sleep(6000);
		
		WebElement ele2 = driver.findElement(By.xpath("//a[normalize-space()='Download']"));
		ele2.click();
		
		System.out.println(driver.getCurrentUrl());
		driver.quit();
	}
	


}
