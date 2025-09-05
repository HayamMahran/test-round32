package testPackage;

import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestWithFirefox {

    private FirefoxDriver driver;
    /**
     * Test Case 1: Search for "TestNG"
     * 1. Open Mozilla Firefox
     * 2. Navigate to "<a href="https://duckduckgo.com/?t=h_&q=TestNG&ia=web"">TestNG</a>"
     * 3. Assert that the fourth search result is [TestNG Tutorial]"
     * 4. Close Mozilla Firefox
     */

    @Test
    public void SearchForTestNG(){

         driver.get("https://duckduckgo.com/?t=h_&q=TestNG&ia=web");
         By ActualResult= By.xpath("(//span[@class='EKtkFWMYpwzMKOYr0GYm LQVY1Jpkk8nyJ6HBWKAk'])[4]");
         String actualResult = driver.findElement(ActualResult).getText();
         String expectedResult = "TestNG Tutorial";
         Assert.assertEquals(actualResult,expectedResult,"The fourth result is not TestNG Tutorial");

    }

    @BeforeMethod
    public void setUp(){
        driver = new FirefoxDriver();
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
