package com.assignment7;

import java.awt.im.InputContext;
import java.sql.Driver;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class PracticeAutomation {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.edge.driver", "D:\\Jagu\\msedgedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demo.automationtesting.in/Register.html");
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector("input[placeholder='First Name'")).sendKeys("jagruti");
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector("input[placeholder='Last Name'")).sendKeys("savaliya");
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector("textarea[ng-model='Adress'")).sendKeys("Mota varachha");
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector("input[ng-model='EmailAdress'")).sendKeys("jagu@gmail.com");
		Thread.sleep(500);
		
		driver.findElement(By.cssSelector("input[ng-model='Phone'")).sendKeys("1234567890");
		Thread.sleep(500);
		
		
		driver.findElement(By.cssSelector("input[value='Male'")).click();
		Thread.sleep(500);
		
		driver.findElement(By.cssSelector("input[value='FeMale'")).click();
		Thread.sleep(500);
		
		
		
		for (int i = 1; i <=3; i++) {
			driver.findElement(By.id("checkbox"+i)).click();
		}
		Thread.sleep(500);
//		driver.findElement(By.id("msdd")).click();
//		List<WebElement> languages = driver.findElements(By.cssSelector(".ui-corner-all"));
//		for (int i =1; i <=languages.size() ; i++) {
//		  languages.get(i).click();
//		}
		driver.findElement(By.id("msdd")).click();
		List<WebElement> languages = driver.findElements(By.cssSelector(".ui-corner-all a"));

		for (int i = 0; i < 5 && i < languages.size(); i++) {
		    languages.get(i).click();
		    Thread.sleep(1000);
		}

		driver.findElement(By.xpath("//label[text()='Languages']")).click();
		Thread.sleep(1000);
		
		
	 	
	
		  driver.findElement(By.id("Skills")).click();
			Thread.sleep(500);
		  
			WebElement ele =driver.findElement(By.id("Skills"));
			Select s1=new Select(ele);
			
			for (int i =1; i <=6; i++) {
				s1.selectByIndex(i);
				
			}
				WebElement ele1 =driver.findElement(By.id("country"));
				Select s2=new Select(ele1);
				
				for (int i =1; i <=5; i++) {
					s2.selectByIndex(i);
					
				}
					WebElement ele3= driver.findElement(By.id("yearbox"));
					
					Select s3=new Select(ele3);
					s3.selectByIndex(5);
					
               WebElement ele4= driver.findElement(By.cssSelector("select[placeholder='Month'"));
					
					Select s4=new Select(ele4);
					s4.selectByIndex(5);
					Thread.sleep(1000);
				
					 WebElement ele5= driver.findElement(By.id("daybox"));
						
						Select s5=new Select(ele5);
						s5.selectByIndex(5);
						Thread.sleep(1000);
					
						driver.findElement(By.id("firstpassword")).sendKeys("12345");
				
						driver.findElement(By.id("secondpassword")).sendKeys("12345");
						Thread.sleep(1000);
						
						driver.findElement(By.id("submitbtn")).click();
						Thread.sleep(1000);
						
						
				
			}
           
        }
		
	
			
		
	


