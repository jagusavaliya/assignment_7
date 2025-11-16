
package com.assignment7;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Hyperlink_ {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://qavbox.github.io/demo/webtable/");

        // Find all hyperlinks using <a> tag
        List<WebElement> links = driver.findElements(By.tagName("a"));

        // Total count
        System.out.println("Total Hyperlinks on page: " + links.size());

        // Print each hyperlink text + URL
        for (WebElement link : links) {
            System.out.println("Link Text: " + link.getText() +
                    " | URL: " + link.getAttribute("href"));
        }

        driver.quit();
    }
}
