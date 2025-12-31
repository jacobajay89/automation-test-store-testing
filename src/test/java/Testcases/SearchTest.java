package Testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchTest extends Baseclass {

    // ✅ NORMAL SUCCESS SEARCH
    @Test(priority = 1)
    public void verifySearchWithValidProduct() {

        driver.get("https://automationteststore.com/");

        driver.findElement(By.id("filter_keyword")).sendKeys("shampoo");
        driver.findElement(By.xpath("//*[@id=\"search_form\"]/div/div/i")).click();

        boolean productDisplayed = driver.getPageSource()
                .toLowerCase().contains("shampoo");

        Assert.assertTrue(productDisplayed,
                "Search results not displayed for valid product");

        System.out.println("Valid product search verified successfully");
    }

   
    @Test(priority = 2)
    public void verifySearchForEyesProduct() {

        driver.findElement(By.id("filter_keyword")).sendKeys("eyes");
        driver.findElement(By.xpath("//*[@id=\"search_form\"]/div/div/i")).click();

        String pageText = driver.getPageSource().toLowerCase();

  
        Assert.assertFalse(
                pageText.contains("there is no product that matches the search criteria"),
                "DEFECT: Search for 'eyes' shows 'No product matches the search criteria' even though eye-related products exist"
        );

        System.out.println("Search for 'eyes' verified");
    }
    


    
    // ✅ INVALID SEARCH (PASS)
    @Test(priority = 4)
    public void verifyInvalidSearch() {

        driver.get("https://automationteststore.com/");

        driver.findElement(By.id("filter_keyword")).sendKeys("xyzabc123");
        driver.findElement(By.xpath("//*[@id=\"search_form\"]/div/div/i")).click();

        boolean noResultMsg = driver.getPageSource()
                .toLowerCase().contains("no results");

        Assert.assertTrue(noResultMsg,
                "No results message not displayed for invalid search");

        System.out.println("Invalid search verified");
    }

}

