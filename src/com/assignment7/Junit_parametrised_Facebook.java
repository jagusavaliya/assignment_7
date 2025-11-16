
package com.assignment7;
	import java.util.Arrays;
	import java.util.Collection;

	import org.junit.After;
	import org.junit.Before;
	import org.junit.Test;
	import org.junit.runner.RunWith;
	import org.junit.runners.Parameterized;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;

	@RunWith(Parameterized.class)
	public class Junit_parametrised_Facebook {

	    WebDriver driver;

	    private String email;
	    private String password;

	    public Junit_parametrised_Facebook(String email, String password) {
	        this.email = email;
	        this.password = password;
	    }

	    @Parameterized.Parameters
	    public static Collection<Object[]> testData() {
	        return Arrays.asList(new Object[][]{
	                {"testuser1@gmail.com", "pass123"},
	                {"testuser2@gmail.com", "pass456"},
	                {"testuser3@gmail.com", "pass789"}
	        });
	    }

	    @Before
	    public void setUp() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://www.facebook.com/");
	    }

	    @Test
	    public void loginTest() throws InterruptedException {

	        driver.findElement(By.id("email")).clear();
	        driver.findElement(By.id("email")).sendKeys(email);

	        driver.findElement(By.id("pass")).clear();
	        driver.findElement(By.id("pass")).sendKeys(password);

	        driver.findElement(By.name("login")).click();

	        System.out.println("Tested Login With: " + email + " | " + password);

	        Thread.sleep(2000);
	    }

	    @After
	    public void tearDown() {
	        driver.quit();
	    }
	}
