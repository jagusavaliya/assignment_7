
package com.assignment7;
//import static com.webdriver.DriverSetup.driver;


import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class Alert_popup {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        
        driver.get("https://demo.automationtesting.in/Alerts.html");

        // -------------------------
        // 1️⃣ SIMPLE ALERT
        // -------------------------
        driver.findElement(By.xpath("//button[contains(text(),'click the button to display an  alert box')]"))
                .click();

        Alert simpleAlert = driver.switchTo().alert();
        System.out.println("Simple Alert Text: " + simpleAlert.getText());
        simpleAlert.accept();  // Click OK


        // -------------------------
        // 2️⃣ CONFIRMATION ALERT – OK / CANCEL
        // -------------------------
        driver.findElement(By.xpath("//a[contains(text(),'Alert with OK & Cancel')]")).click();

        driver.findElement(By.xpath("//button[contains(text(),'click the button to display a confirm box')]")).click();

        Alert confirmAlert = driver.switchTo().alert();
        System.out.println("Confirm Alert: " + confirmAlert.getText());

        confirmAlert.dismiss();  // Click Cancel
        // confirmAlert.accept();  // Click OK


        // -------------------------
        // 3️⃣ PROMPT ALERT – ENTER TEXT + OK
        // -------------------------
        driver.findElement(By.xpath("//a[contains(text(),'Alert with Textbox')]")).click();

        driver.findElement(By.xpath("//button[contains(text(),'click the button to demonstrate the prompt box')]"))
                .click();

        Alert promptAlert = driver.switchTo().alert();
        System.out.println("Prompt text: " + promptAlert.getText());

        promptAlert.sendKeys("Jagu Automation");
        promptAlert.accept();  // Click OK


        // =======================================================
        // 4️⃣ WINDOW POPUP HANDLING – Multiple tabs/windows
        // =======================================================

        driver.get("https://demo.automationtesting.in/Windows.html");

        driver.findElement(By.xpath("//button[contains(text(),'click')]")).click();

        String parentWindow = driver.getWindowHandle();
        Set<String> allWindows = driver.getWindowHandles();

        for (String win : allWindows) {
            if (!win.equals(parentWindow)) {
                driver.switchTo().window(win);
                System.out.println("Child window title: " + driver.getTitle());
                driver.close();
            }
        }

        driver.switchTo().window(parentWindow);


        // =======================================================
        // 5️⃣ HTML POPUP (Not window alert)
        // =======================================================
        driver.get("https://demoqa.com/modal-dialogs");

        driver.findElement(By.id("showSmallModal")).click();
        Thread.sleep(1000);

        String popupText = driver.findElement(By.className("modal-body")).getText();
        System.out.println("Modal Popup Text: " + popupText);

        driver.findElement(By.id("closeSmallModal")).click();


        // =======================================================
        // 6️⃣ AUTHENTICATION POPUP (username & password in URL)
        // =======================================================
        String username = "admin";
        String password = "admin";

        driver.get("https://" + username + ":" + password + "@the-internet.herokuapp.com/basic_auth");

        System.out.println("Authentication Popup handled");


        driver.quit();
    }
}
