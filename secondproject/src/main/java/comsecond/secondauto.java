package comsecond;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class secondauto {

    public static void main(String[] args) {

       
      
        WebDriver driver = new ChromeDriver();

            // Navigate to SauceDemo login page
            driver.get("https://www.saucedemo.com/");
            driver.manage().window().maximize();
            driver.manage().deleteAllCookies();

            // Verify page title before login
            String actualTitle = driver.getTitle();
            System.out.println("Actual Page Title: " + actualTitle);

            // Login credentials (valid user)
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.name("login-button")).click();
            
         // Print page title and current URL after login
            String actualTitleAfterLogin = driver.getTitle();
            String currentURL = driver.getCurrentUrl();

            System.out.println("Page Title After Login: " + actualTitleAfterLogin);
            System.out.println("Current URL After Login: " + currentURL);
            try {
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
                wait.until(ExpectedConditions.alertIsPresent());
                driver.findElement(By.xpath("//button[text()='OK']")).click();

                Alert alert = driver.switchTo().alert();
                System.out.println("Alert message: " + alert.getText());
                alert.accept(); // Click OK

            } catch (Exception e) {
                System.out.println("No alert present");
            }
            //handling checkboes 
            List<WebElement> checkboxes = driver.findElements(By.xpath("//input[@type='checkbox']"));

            if (checkboxes.size() > 0) {
                for (WebElement cb : checkboxes) {
                    if (!cb.isSelected()) {
                        cb.click();
                    }
                }
                System.out.println("Checkboxes handled successfully");
            } else {
                System.out.println("No checkboxes found");
            }
//closing window
            driver.quit();
            
            
          
        
    }
}