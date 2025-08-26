package testPackage;

import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestsWithFirefox {

    @Test
    public void SearchForTestNG(){
        WebDriver driver = new FirefoxDriver();
        driver.get("https://duckduckgo.com/");
        WebElement searchBar = driver.findElement(By.id("searchbox_input"));
        searchBar.sendKeys("TestNG");
        searchBar.sendKeys(Keys.ENTER);
        WebElement searchResult = driver.findElement(By.name("TestNG Tutorial"));
        JavascriptExecutor js = (JavascriptExecutor) driver;

// Execute the JavaScript to scroll up
        js.executeScript("window.scrollBy(0, 250)");
        Assert.assertEquals(searchResult,"TestNG Tutorial");
        driver.quit();

    }
}
