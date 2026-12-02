package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import page.AirbnbLoginPage;

public class AirbnbLoginTest extends ParallelBaseTest{
    @Test(description = "Login success")
    public void testLoginSuccess() throws InterruptedException {
        AirbnbLoginPage loginPage = new AirbnbLoginPage(getDriver(), getWait());
        loginPage.open();
        loginPage.login("admin@gmail.com", "123456");

        Thread.sleep(3000);
        Assert.assertTrue(loginPage.isLoginSuccess());
    }
}
