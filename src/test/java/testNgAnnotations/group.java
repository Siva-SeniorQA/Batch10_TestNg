package testNgAnnotations;

import org.testng.annotations.Test;

public class group {

    @Test(priority =1,groups = {"smoke"})
    void Register()
    {
        System.out.println("register Successfully");
    }
    @Test(priority = 1,groups = {"Regression"})
    void Login()
    {
        System.out.println("Login Successfully");
    }

    @Test(priority = 1,groups = {"smoke"})
    void Homepage()
    {
        System.out.println("Homepage Successfully");
    }
    @Test(priority = 1,groups = {"Regression"})
    void Category()
    {
        System.out.println("Category Successfully");
    }

    @Test(priority = 1,groups = {"Sanity"})
    void Cart()
    {
        System.out.println("Cart Successfully");
    }
    @Test(priority = 1,groups = {"siva"})
    void Checkout()
    {
        System.out.println("Checkout Successfully");
    }
    @Test(priority = 1,groups = {"siva"})
    void Order()
    {
        System.out.println("order Successfully");
    }

    @Test(timeOut = 2,groups = {"smoke","Regression"})
    void Logout()
    {
        System.out.println("Logout Successfully");
    }
}
