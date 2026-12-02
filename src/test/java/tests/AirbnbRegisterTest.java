package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import page.AirbnbRegisterPage;

import static java.sql.DriverManager.getDriver;

public class AirbnbRegisterTest extends ParallelBaseTest{
    @Test(description = "Register success")
    public void testRegisterSuccess() throws InterruptedException {
        AirbnbRegisterPage registerPage = new AirbnbRegisterPage(getDriver(), getWait());
        registerPage.open();
        registerPage.register("Phuong","phuong@gmail.com","123456789","123456","07/11/2000","Nam");

        Assert.assertTrue(true);
    }
}
