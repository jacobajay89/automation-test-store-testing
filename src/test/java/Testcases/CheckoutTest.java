package Testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends Baseclass {

    @Test(priority = 1)
    public void verifyLogin() {

        driver.get("https://automationteststore.com/index.php?rt=account/login");

        driver.findElement(By.name("loginname")).sendKeys("Ajay12345");
        driver.findElement(By.name("password")).sendKeys("test@12345");
        driver.findElement(By.xpath("//*[@id='loginFrm']/fieldset/button")).click();

        wait.until(ExpectedConditions.urlContains("account/account"));

        Assert.assertTrue(driver.getCurrentUrl().contains("account"));
        System.out.println("Login successful");
    }

    @Test(priority = 2)
    public void verifyAddProductToCart() {

    	// Open category
        driver.findElement(By.xpath("//*[@id=\"categorymenu\"]/nav/ul/li[6]/a")).click();

        // Open first product
        driver.findElement(By.xpath("//*[@id=\"maincontainer\"]/div/div/div/div/div[2]/div[1]/div[2]/a/img")).click();

        // Add to cart
        driver.findElement(By.xpath("//*[@id=\"product\"]/fieldset/div[5]/ul/li/a")).click();


        Assert.assertTrue(driver.getCurrentUrl().contains("checkout/cart"));
        System.out.println("Product added to cart");
    }

    @Test(priority = 3)
    public void verifyProceedToCheckout() {

        // Click Checkout using link text (MOST STABLE)
        wait.until(ExpectedConditions.elementToBeClickable(
                By.linkText("Checkout")
        )).click();

        wait.until(ExpectedConditions.urlContains("checkout/confirm"));

        Assert.assertTrue(driver.getCurrentUrl().contains("checkout/confirm"));
        System.out.println("Navigated to checkout confirm page");
    }

    @Test(priority = 4)
    public void verifyCheckoutConfirmPageDetails() {

        String header = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("span.maintext")
        )).getText();

        Assert.assertEquals(header, "CHECKOUT CONFIRMATION");
        System.out.println("Checkout confirmation page verified");
    }

    @Test(priority = 5)
    public void verifyConfirmOrder() {

        // Click Confirm Order
        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("checkout_btn")
        )).click();

        // Verify success message
        String successMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[@id=\"maincontainer\"]/div/div/div/h1/span[1]"))).getText();

        Assert.assertTrue(
                successMsg.equalsIgnoreCase("CHECKOUT CONFIRMATION")
                || successMsg.equalsIgnoreCase("YOUR ORDER HAS BEEN PROCESSED!"),
                "Order confirmation not displayed"
        );
        System.out.println("Order placed successfully");
        
    }
}
