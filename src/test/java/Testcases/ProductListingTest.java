package Testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductListingTest extends Baseclass {
	@Test(priority = 1)
  public void verifyProductListingPage()
  {
	
			//login
		    driver.get("https://automationteststore.com/index.php?rt=account/login");
		    driver.findElement(By.name("loginname")).sendKeys("Ajay12345");
		    driver.findElement(By.name("password")).sendKeys("test@12345");
		    driver.findElement(By.xpath("//*[@id='loginFrm']/fieldset/button")).click();
		    wait.until(ExpectedConditions.urlContains("account/account"));
		
	  
	//open mens category and check navigation
	  wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@href,'path=58')]"))).click();
	  boolean product = driver.findElement(By.xpath("//*[@id=\"maincontainer\"]/div/div/div/div/ul/li[1]/a/img")).isDisplayed();
	  Assert.assertTrue(product,"Products not listed correctly");
	  System.out.println("Product listing page loaded successfully");
  }
	  @Test(priority = 2)
	  
	  public void verifyProductDetailsPage() {
	  
	  // Get first product title and click
	  
	 WebElement firstproduct = driver.findElement(By.xpath("//*[@id=\"maincontainer\"]/div/div/div/div/div[2]/div[1]/div[2]/a/img"));
	 JavascriptExecutor js = (JavascriptExecutor) driver;
	 js.executeScript("arguments[0].scrollIntoView(true);", firstproduct);
	 
	 WebElement producttitle  = driver.findElement(By.xpath("//*[@id=\"maincontainer\"]/div/div/div/div/div[2]/div[1]/div[1]/div/a"));
	 String titletest = producttitle.getText();
	 firstproduct.click();
	 
	 //Get details page title
	 
	 String detailtitle = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[@class='productname']/span"))).getText();
	 
	 System.out.println(detailtitle);
	 System.out.println(titletest);
	 
	 //Verify the titles match
	 
	 Assert.assertEquals(detailtitle.toLowerCase(), titletest.toLowerCase(), "Product titles do not match!");
	 
	 System.out.println("Product listing and details page navigation verified successfully");
	  }
	  
	  @Test(priority = 3 )
	  public void verifyQuantityPriceChange() throws InterruptedException
	  {
	 //Change quandity and check price
	 
	 String unitpricetext = driver.findElement(By.cssSelector(".productfilneprice")).getText();
	 double unitprice = Double.parseDouble(unitpricetext.replaceAll("[^0-9.]", ""));
	 
	 
	 
	 //  Change quantity to 2 
	
	 WebElement qty = driver.findElement(By.id("product_quantity"));
	 qty.clear();
	 qty.sendKeys("2");
	 Thread.sleep(1000);
	 String updatedpricetext = driver.findElement(By.cssSelector("#product > fieldset > div.form-group.mt20.mb10.total-price-holder > label > span")).getText();
	 double updatedprice = Double.parseDouble(updatedpricetext.replaceAll("[^0-9.]", ""));
	 //verify updated price
	 double expectedprice = unitprice * 2;
	 Assert.assertEquals(expectedprice, updatedprice,"Price is not updated correctly on quandity change");
	  }
	 
	 //Add to cart check
	  @Test(priority = 4)
	  public void verifyAddToCart() {
	 driver.findElement(By.xpath("//*[@id=\"product\"]/fieldset/div[5]/ul/li/a")).click();
	 Assert.assertTrue(driver.getCurrentUrl().contains("cart"), "Page is not navigating to cart");
	 driver.navigate().back();
	 }
	  //Add to wishlist
	  
	  @Test(priority = 5)
	  public void verifyAddToWishList() {

	      WebElement wishlistBtn = driver.findElement(
	              By.xpath("//a[contains(@class,'wishlist_add')]")
	      );

	      JavascriptExecutor js = (JavascriptExecutor) driver;

	      js.executeScript("arguments[0].scrollIntoView(true);", wishlistBtn);
	      js.executeScript("arguments[0].click();", wishlistBtn);

	      System.out.println("Clicked wishlist button");

	      Assert.assertTrue(
	              driver.getPageSource().toLowerCase().contains("wishlist"),
	              "Wishlist action failed"
	      );
	  }
}
