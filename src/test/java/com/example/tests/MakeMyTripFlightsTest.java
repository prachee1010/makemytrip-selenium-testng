package com.example.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class MakeMyTripFlightsTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        System.setProperty("webdriver.chrome.driver", "drivers/chromedriver"); // update path if needed
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.get("https://www.makemytrip.com/");
    }

    public void clickElement(String xpath) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
        element.click();
    }

    public void enterText(String xpath, String text) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
        element.clear();
        element.sendKeys(text);
        element.sendKeys(Keys.ENTER);
    }

    @Test
    public void bookOneWayFlight() {
        try {
            driver.findElement(By.tagName("body")).click(); // close popup
            clickElement("//span[text()='Flights']");
            clickElement("//li[@data-cy='oneWayTrip']");
            clickElement("//label[@for='fromCity']");
            enterText("//input[@placeholder='From']", "Mumbai");
            clickElement("//label[@for='toCity']");
            enterText("//input[@placeholder='To']", "Delhi");
            Assert.assertTrue(true, "Flights → OneWay flow completed.");
        } catch (Exception e) {
            Assert.fail("Test failed: " + e.getMessage());
        }
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
