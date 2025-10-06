package testNgAnnotations;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class testng {
WebDriver driver;
@BeforeSuite
   void BeforeSuite()
   {
       System.out.println("BeforeSuite");
   }
@BeforeClass
    void BeforeClass()
    {
        System.out.println("BeforeClass");
    }
@AfterSuite
    void AfterSuite()
    {
        System.out.println("AfterSuite");
    }
@AfterTest
    void AfterTest()
    {
        System.out.println("Aftertest");
    }
@BeforeTest
    void BeforeTest()
    {
        System.out.println("Beforetest");
    }
@BeforeMethod
    void BeforeMethode()
    {
        System.out.println("beforeMethod");
    }
    @AfterClass
    void AfterClass()
    {
        System.out.println("AfterClass");
    }
    @AfterMethod
    void AfterMethode()
    {
        System.out.println("AfterMethod");
    }

    void test()
    {
        System.out.println("Test");
    }

}
