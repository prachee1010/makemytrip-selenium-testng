package com.example.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class MakeMyTripLogoTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        System.setProperty("webdriver.gecko.driver", "drivers/geckodriver"); // update path if needed
        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--start-maximized");
        driver = new FirefoxDriver(options);
        driver.get("https://www.makemytrip.com/");
    }

    @Test
    public void verifyLogoPresent() {
        WebElement logo = driver.findElement(By.cssSelector("img[alt='Make My Trip'], svg"));
        Assert.assertTrue(logo.isDisplayed(), "Logo not visible!");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
