package pack1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
public class Lab6 {
    
    WebDriver driver;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://tutorialsninja.com/demo/index.php");
    }

    @Test
    public void testScenario() throws InterruptedException {
        
        // 1. Login with credentials
        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        Thread.sleep(2000);
        driver.findElement(By.linkText("Login")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("input-email")).sendKeys("nagadarshini25@gmail.com");
        driver.findElement(By.id("input-password")).sendKeys("Test1234");
        driver.findElement(By.xpath("//input[@value='Login']")).click();
        Thread.sleep(2000);
        Assert.assertTrue(driver.getTitle().contains("My Account"));
        
        // 2. Go to 'Components' tab
        driver.findElement(By.xpath("//a[text()='Components']")).click();
        Thread.sleep(2000);
        
        // 3. Select 'Monitors'
        driver.findElement(By.xpath("//a[contains(text(),'Monitors')]")).click();
        Thread.sleep(2000);
        
        // 4. Select 25 from 'Show' dropdown
        WebElement showDropdown = driver.findElement(By.id("input-limit"));
        showDropdown.sendKeys("25");
        Thread.sleep(2000);
        
        // 5. Click on first monitor (Apple Cinema 30")
        driver.findElement(By.linkText("Apple Cinema 30\"")).click();
        Thread.sleep(2000);
        
        // 6. Click on 'Specification' tab
        driver.findElement(By.xpath("//a[text()='Specification']")).click();
        Thread.sleep(2000);
        
        // 7. Verify details present on the page
        Assert.assertTrue(driver.getPageSource().contains("Specification"));
        
        // 8. Click on 'Add to Wish list' button
        driver.findElement(By.xpath("//button[@data-original-title='Add to Wish List']")).click();
        Thread.sleep(2000);
        
       
     // 9. Verify message
        String wishlistMsg = driver.findElement(By.cssSelector("div.alert-success")).getText();
        Assert.assertTrue(wishlistMsg.contains("Success: You have added Apple Cinema 30"));

        
     // 10. Enter 'Mobile' in Search text box
        driver.findElement(By.name("search")).clear();
        driver.findElement(By.name("search")).sendKeys("Mobile");

        // 11. Click on top-right Search button
        driver.findElement(By.cssSelector("button.btn.btn-default.btn-lg")).click();

        // 12. Click on 'Search in product descriptions' checkbox
        driver.findElement(By.id("description")).click();

        // 🔁 Very important: Click on the blue 'Search' button on the search page
        driver.findElement(By.id("button-search")).click();
        Assert.assertTrue(driver.getPageSource().contains("HTC Touch HD"), "HTC Touch HD not found after search!");


        // 13. Click on link 'HTC Touch HD' for the mobile 'HTC Touch HD'
        // 13. Click on link 'HTC Touch HD' for the mobile 'HTC Touch HD'
        List<WebElement> products = driver.findElements(By.linkText("HTC Touch HD"));

        if (products.size() == 0) {
            // Retry logic – the page might still be loading the results
            for (int i = 0; i < 5; i++) {
                products = driver.findElements(By.linkText("HTC Touch HD"));
                if (products.size() > 0) {
                    break;
                }
            }
        }

        // Now click if found
        Assert.assertTrue(products.size() > 0, "'HTC Touch HD' product link not found after search.");
        products.get(0).click();


     // 14. Clear '1' from 'Qty' and enter '3'
        WebElement qtyBox = driver.findElement(By.id("input-quantity"));
        qtyBox.clear();
        qtyBox.sendKeys("3");

        
        // 15. Click on 'Add to Cart' button
        driver.findElement(By.id("button-cart")).click();

        // 16. Verify success message
        WebElement alert = driver.findElement(By.cssSelector("div.alert.alert-success"));
        String successMsg = alert.getText();
        System.out.println("Success Message: " + successMsg);
        Assert.assertTrue(successMsg.contains("Success: You have added HTC Touch HD to your shopping cart!"));
       
        // Add this after step 16
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 17. Click on 'shopping cart!' link inside the success message
        WebElement cartLink = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//div[contains(@class,'alert-success')]//a[contains(text(),'shopping cart')]")));
        cartLink.click();

        // 18. Wait for cart page to load and verify HTC Touch HD is in the cart
        wait.until(ExpectedConditions.urlContains("checkout/cart"));
        Assert.assertTrue(driver.getPageSource().contains("HTC Touch HD"));

        // 19. Click on 'Checkout' button
        WebElement checkoutButton = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Checkout")));
        checkoutButton.click();

        // 20. Wait for Checkout page title to confirm it's loaded
        wait.until(ExpectedConditions.titleContains("Checkout"));

        // 21. Click on 'My Account' dropdown
        WebElement myAccountDropdown = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='My Account']")));
        myAccountDropdown.click();

        // 22. Click on 'Logout'
        WebElement logoutLink = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Logout")));
        logoutLink.click();

        // 23. Verify 'Account Logout' heading
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.tagName("h1"), "Account Logout"));
        Assert.assertTrue(driver.getPageSource().contains("Account Logout"));

        // 24. Click on 'Continue'
        WebElement continueButton = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Continue")));
        continueButton.click();
}
}