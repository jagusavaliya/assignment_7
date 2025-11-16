package com.assignment7;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Ele_PartialLinkText {
public static void main(String[] args) throws InterruptedException {
	System.setProperty("webdriver.edge.driver", "D:\\Jagu\\msedgedriver.exe");
	WebDriver driver=new EdgeDriver();
	driver.manage().window().maximize();
	driver.get("C:\\Users\\HP\\eclipse-workspace\\Module_7_sel_web\\test.html");
	Thread.sleep(2000);
    driver.findElement(By.partialLinkText("ja")).click();
    Thread.sleep(2000);
    driver.close();
//	driver.get("https://www.geeksforgeeks.org/");
//	Thread.sleep(2000);
//	driver.findElement(By.partialLinkText("D")).click();
//	Thread.sleep(2000);
}
}
