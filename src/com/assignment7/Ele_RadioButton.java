package com.assignment7;

import java.util.Iterator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Ele_RadioButton {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.edge.driver", "D:\\Jagu\\msedgedriver.exe");
		WebDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
        driver.get("https://demo.guru99.com/test/radio.html");
        Thread.sleep(2000);
        for (int i = 1; i <=3; i++) {
        	 driver.findElement(By.id("vfb-7-"+i)).click();
        	 Thread.sleep(2000);
		}
       for (int i = 0; i <=2; i++) {
		driver.findElement(By.id("vfb-6-"+i)).click();
		 Thread.sleep(2000);
	}
      
	}

}
