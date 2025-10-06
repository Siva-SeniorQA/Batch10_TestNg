package testNgAnnotations;

import org.testng.annotations.Test;

public class Attributes {

    @Test(priority =1)
    void Register()
    {
        System.out.println("register Successfully");
    }
    @Test(priority = 1)
    void Login()
    {
        System.out.println("Login Successfully");
    }

    @Test(priority = 1)
    void Homepage()
    {
        System.out.println("Homepage Successfully");
    }
    @Test(priority = 1)
    void Category()
    {
        System.out.println("Category Successfully");
    }

    @Test(priority = 1)
    void Cart()
    {
        System.out.println("Cart Successfully");
    }
    @Test(priority = 1)
    void Checkout()
    {
        System.out.println("Checkout Successfully");
    }
    @Test(priority = 1)
    void Order()
    {
        System.out.println("order Successfully");
    }

    @Test(timeOut = 2)
    void Logout()
    {
        System.out.println("Logout Successfully");
    }

}
