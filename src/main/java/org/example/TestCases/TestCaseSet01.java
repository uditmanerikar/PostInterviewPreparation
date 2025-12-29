package org.example.TestCases;

import org.example.PageObjects.BaseClass;
import org.example.PageObjects.HomePage;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.IOException;
import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.NoSuchElementException;

public class TestCaseSet01  extends BaseClass {
    BaseClass b = new BaseClass();

    @BeforeClass
    public void setupp() throws IOException {
        b.setup("chrome");

    }

    @Test(priority = 1)
    public void test01() {
        HomePage hm = new HomePage(driver);
        String ActualText = hm.gettext();
        System.out.println("actualtext is " + ActualText);
        Assert.assertEquals(ActualText, "Welcome to the-internet");
    }

    @Test(priority = 2)
    public void Test02Count() {
        HomePage hm = new HomePage(driver);
        int size = hm.getsize();
        System.out.println("actualtext is " + size);
        Assert.assertEquals(String.valueOf(size), "46");

    }

    @Test(priority = 3, enabled = false)
    public void Test03BiuttonClick() throws InterruptedException {
        HomePage hm = new HomePage(driver);
        hm.clickmenu("Dropdown");
        Thread.sleep(5000);
        Wait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofSeconds(100, ChronoUnit.MILLIS.ordinal()))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class);

        WebElement dropdownText = wait.until(driver ->
                driver.findElement(By.xpath("//*[contains(text(),'Dropdown')]"))
        );
        Assert.assertTrue(
                dropdownText.isDisplayed(),
                "Dropdown text is NOT displayed on next page"
        );
    }

    @Test(priority = 4)
    public void Test04BiuttonClickByindex() throws InterruptedException {
        HomePage hm = new HomePage(driver);
        hm.clickByIndex(1);


    }
}