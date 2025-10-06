package testNgAnnotations;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class AssertExample {

    WebDriver driver;
    @Test
    void example() {
        driver = new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();
        String exp_header = "login";
        String actual_header = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/h5")).getText();
//        if (exp_header.equals(atual_header)) {
//            System.out.println("Test passed");
//        } else {
//            System.out.println("Test Failed");
//
   // }


           Assert.assertNotEquals(actual_header,exp_header);
          // Assert.assertEquals();

            System.out.println("Welcome");
            System.out.println("Welcome");
            System.out.println("Welcome");
            System.out.println("Welcome");
            System.out.println("Welcome");
            System.out.println("Welcome");
        }

    }

