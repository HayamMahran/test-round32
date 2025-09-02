package testPackage;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class TestWithChrome {
    private ChromeDriver driver;

    /**
     * Test Case 1: Verify Page Title
     * 1. Open Google Chrome
     * 2. Navigate to "<a href="https://duckduckgo.com/">duckduckgo.com</a>"
     * 3. Assert that the page title is "Google"
     * 4. Close Google Chrome
     */


    @Test
    public void VerifyPageTitle(){
        driver.get("https://duckduckgo.com/");
        String pageTitle = driver.getTitle();
        String expectedTitle = "Google";
        Assert.assertEquals(pageTitle,expectedTitle,"The title not matched");
    }

    /**
     * Test Case 2: Verify Logo is displayed
     * 1. Open Google Chrome
     * 2. Navigate to "<a href="https://duckduckgo.com/">duckduckgo.com</a>"
     * 3. Assert that the Google logo is displayed on the page
     * 4. Close Google Chrome
     */


    @Test
    public void VerifyLogo(){
        driver.get("https://duckduckgo.com/");
        By logo= By.xpath("//div[contains(@class,'Desktop')]//img");

        boolean logoDisplayed = driver.findElement(logo).isDisplayed();
        Assert.assertTrue(logoDisplayed,"logo displayed successfully");
    }

    /**
     * Test Case 3: Search for "Selenium WebDriver"
     * 1. Open Google Chrome
     * 2. Navigate to "<a href="https://duckduckgo.com/?t=h_&q=Selenium+WebDriver&ia=web">Selenium WebDriver</a>"
     * 3. Assert that the first search result contains the link "<a href="https://www.selenium.dev/documentation/webdriver/">Selenium WebDriver</a>"
     * 4. Close Google Chrome
     */

    @Test
    public void SearchForSelenium() {
        driver.get("https://duckduckgo.com/?t=h_&q=Selenium+WebDriver&ia=web");
        String expectedFirstResult = "https://www.selenium.dev/documentation/webdriver/";
        By firstResultLocator = By.xpath("(//a[@data-testid='result-extras-url-link'])[1]");
        WebElement actualFirstResult = driver.findElement(firstResultLocator);
        String link = actualFirstResult.getAttribute("href");
        Assert.assertEquals(link, expectedFirstResult, "The first result is matched with expected result");
    }

    @BeforeMethod
    public void setUp(){
        driver = new ChromeDriver();
    }
    @AfterMethod
    public void tearDown(){
            driver.quit();
    }
}
