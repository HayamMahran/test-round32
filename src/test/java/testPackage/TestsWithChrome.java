package testPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;


public class TestsWithChrome {

    WebDriver driver;

//    @Test
//    public void VerifyPageTitle(){
//        driver = new ChromeDriver();
//
//        driver.get("https://duckduckgo.com/");
//        String pageTitle = driver.getTitle();
//        String expectedTitle = "Google";
//        //SoftAssert softAssert = new SoftAssert();
//        Assert.assertEquals(pageTitle,expectedTitle,"The title not matched");
//       // driver.quit();
//        //softAssert.assertAll();
//
//    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

   @Test
    public void FindingLogo(){
         driver = new ChromeDriver();
       driver.get("https://duckduckgo.com/");
       WebElement logo = driver.findElement(By.xpath("//*[@id=\"__next\"]/div/main/article/div[1]/div[1]/div[2]/div/header/div/section[1]/a/img")
       );

//        SoftAssert softAssert = new SoftAssert();
       Assert.assertTrue(logo.isDisplayed(),"logo displayed successfully");
//        softAssert.assertAll();
    }

//    @Test
//    public void SearchForSelenium(){
//        WebDriver driver = new ChromeDriver();
//        driver.get("https://duckduckgo.com/");
//        WebElement searchBar = driver.findElement(By.id("searchbox_input"));
//        searchBar.sendKeys("Selenium WebDriver");
//        searchBar.sendKeys(Keys.ENTER);
//        String expectedFirstResult = "https://www.selenium.dev/documentation/webdriver/";
//        WebElement actualFirstResult = driver.findElement(By.xpath("//a[@href='https://www.selenium.dev/documentation/webdriver/']"));
//        String link = actualFirstResult.getAttribute("href");
//        driver.get("https://duckduckgo.com/?t=h_&q=Selenium+WebDriver&ia=web");
//        SoftAssert softAssert = new SoftAssert();
//        softAssert.assertEquals(link,expectedFirstResult,"The first result is correct");
//        driver.quit();
//        softAssert.assertAll();
//    }
}
