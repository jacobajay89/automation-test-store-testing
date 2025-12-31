package Testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FooterTest extends Baseclass {

    // ✅ VALID EMAIL SUBSCRIPTION
    @Test(priority = 1)
    public void verifyNewsletterSubscriptionWithValidEmail() {

        driver.get("https://automationteststore.com/");

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");

        WebElement emailBox = driver.findElement(By.id("appendedInputButton"));
        emailBox.sendKeys("testuser@gmail.com");

        driver.findElement(By.xpath("//button[contains(text(),'Subscribe')]")).click();

        boolean successMsg = driver.getPageSource().toLowerCase()
                .contains("success");

        Assert.assertTrue(successMsg,
                "Newsletter subscription success message not displayed");

        System.out.println("Newsletter subscription with valid email verified");
    }

    // ❌ DEFECT: INVALID EMAIL ALLOWED
    @Test(priority = 2)
    public void verifyNewsletterSubscriptionWithInvalidEmail() {

        driver.get("https://automationteststore.com/");

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");

        WebElement emailBox = driver.findElement(By.id("appendedInputButton"));
        emailBox.clear();
        emailBox.sendKeys("abc123");

        driver.findElement(By.xpath("//button[contains(text(),'Subscribe')]")).click();

        // EXPECTED: Validation message
        // ACTUAL: Subscription allowed
        boolean invalidAccepted = driver.getPageSource().toLowerCase()
                .contains("success");

        Assert.assertFalse(invalidAccepted,
                "DEFECT: Newsletter allows invalid email without validation");

        System.out.println("DEFECT VERIFIED: Invalid email accepted in footer");
    }
}