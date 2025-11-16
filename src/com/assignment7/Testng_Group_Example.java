
package com.assignment7;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Testng_Group_Example {

    @BeforeClass
    public void setup() {
        System.out.println("=== Browser Setup Done ===");
    }

    @AfterClass
    public void tearDown() {
        System.out.println("=== Browser Closed ===");
    }

    @Test(groups = {"smoke"})
    public void testLogin() {
        System.out.println("Running Smoke Test: Login Test");
    }

    @Test(groups = {"regression"})
    public void testHomePage() {
        System.out.println("Running Regression Test: Home Page Test");
    }

    @Test(groups = {"smoke", "regression"})
    public void testProfile() {
        System.out.println("Running Smoke + Regression: Profile Test");
    }

    @Test(groups = {"sanity"})
    public void testSettings() {
        System.out.println("Running Sanity Test: Settings Test");
    }
}
