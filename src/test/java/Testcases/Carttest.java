package Testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Carttest extends Baseclass {

    @Test(priority = 1)
    public void verifyLogin() {

        driver.get("https://automationteststore.com/index.php?rt=account/login");

        driver.findElement(By.name("loginname")).sendKeys("Ajay12345");
        driver.findElement(By.name("password")).sendKeys("test@12345");
        driver.findElement(By.xpath("//*[@id='loginFrm']/fieldset/button")).click();

        wait.until(ExpectedConditions.urlContains("account/account"));

        Assert.assertTrue(driver.getCurrentUrl().contains("account"),
                "Login failed");

        System.out.println("Login successful");
    }
    
    
    @Test(priority = 2)
    public void verifyAddToCart() {

        // Open category
        driver.findElement(By.xpath("//*[@id=\"categorymenu\"]/nav/ul/li[6]/a")).click();

        // Open first product
        driver.findElement(By.xpath("//*[@id=\"maincontainer\"]/div/div/div/div/div[2]/div[1]/div[2]/a/img")).click();

        // Add to cart
        driver.findElement(By.xpath("//*[@id=\"product\"]/fieldset/div[5]/ul/li/a")).click();

        Assert.assertTrue(driver.getCurrentUrl().contains("checkout/cart"),
                "Cart page not opened");

        System.out.println("Product added to cart");
    }
    
    @Test(priority = 3)
    public void verifyCartItemDisplayed() {

        // Locate the first cart item 
        boolean itemDisplayed = driver.findElement(By.className("align_center")).isDisplayed();

        Assert.assertTrue(itemDisplayed, "Cart item is not displayed");

        System.out.println("Cart item is displayed successfully");
    }
    
    @Test(priority = 4)
    public void verifyQuantityPriceChange() {
    

        // Locate quantity input in the first row of cart table
        WebElement qty = driver.findElement(By.xpath("//*[@id=\"cart_quantity7821922f1cf74c1196a269feeea6af2049\"]"));
        
        // Locate the Update button in the same row
        WebElement updateBtn = driver.findElement(By.id("cart_update"));

        // Get unit price from the same row
        String unitPriceText = driver.findElement(By.xpath("//*[@id=\"cart\"]/div/div[1]/table/tbody/tr[2]/td[4]")).getText();
        double unitPrice = Double.parseDouble(unitPriceText.replaceAll("[^0-9.]", ""));

        // Change quantity to 2
        qty.clear();
        qty.sendKeys("2");

        // Click update to refresh price
        updateBtn.click();
        
        

        // Wait for updated total price
        WebElement updatedPriceElem = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[@id=\"cart\"]/div/div[1]/table/tbody/tr[2]/td[6]")
                )
        );

        double updatedPrice = Double.parseDouble(updatedPriceElem.getText().replaceAll("[^0-9.]", ""));
        double expectedPrice = unitPrice * 2;

        // Verify price updated correctly
        Assert.assertEquals(updatedPrice, expectedPrice, "Price did not update correctly for quantity change");

        System.out.println("Quantity updated and price verified successfully in Cart page");
        
    }
    
    @Test(priority = 5)
    public void verifyRemoveItemFromCart() 
    {
        // Click remove/delete button of the first item
        driver.findElement(By.xpath("//*[@id=\"cart\"]/div/div[1]/table/tbody/tr[2]/td[7]/a")).click();

        // Wait a bit for cart to refresh
     

        // Verify the cart is now empty
        boolean isCartEmpty = driver.findElements(By.cssSelector(".cart-info tbody tr")).isEmpty();
        Assert.assertTrue(isCartEmpty, "Cart is not empty, item was not removed");

        System.out.println("Product removed successfully from cart");
    }
    
}