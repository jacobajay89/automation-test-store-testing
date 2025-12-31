package Testcases;

import org.testng.Assert;
import org.testng.annotations.Test;
import Testcases.Loginpage;
public class Logintest extends Baseclass {

    @Test(priority = 1)
    public void validlogin() {

        driver.get("https://automationteststore.com/index.php?rt=account/login");

        Loginpage loginpage = new Loginpage(driver, wait);

        loginpage.enterUsername("Ajay12345");
        loginpage.enterPassword("test@12345");
        loginpage.clickLogin();

        loginpage.waitForUrlContains("account/account");

        Assert.assertTrue(
                driver.getCurrentUrl().contains("account/account"),
                "Valid Login Failed");

        loginpage.logOff();
    }

    @Test(priority = 2)
    public void invalidlogin() {

        driver.get("https://automationteststore.com/index.php?rt=account/login");

        Loginpage loginpage = new Loginpage(driver, wait);

        loginpage.enterUsername("wronguser");
        loginpage.enterPassword("wrongpass");
        loginpage.clickLogin();

        String error = loginpage.getErrorMessage();
        Assert.assertTrue(
                error.contains("Error"),
                "Error message not displayed for invalid login"
        );
    }

    @Test(priority = 3)
    public void blanklogin() {

        driver.get("https://automationteststore.com/index.php?rt=account/login");

        Loginpage loginpage = new Loginpage(driver, wait);

        loginpage.clickLogin();

        String error = loginpage.getErrorMessage();
        Assert.assertTrue(
                error.contains("Error"),
                "Error message not displayed for blank login");
                
       
        
    }
}