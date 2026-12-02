package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AirbnbLoginPage extends basePage{
    private static final By LOGIN_BTN = By.xpath("//button[text()='Đăng nhập'][1]");
    private static final By AVATAR_IMG = By.xpath("//img[@class='h-10']");
    private static final By USERNAME_INPUT  = By.id("email");
    private static final By PASSWORD_INPUT = By.id("password");
    private static final By LOGIN_BTN_FORM = By.xpath("//button[@type='submit' and text()='Đăng nhập']");
    private static final By SUCCESS_TOAST = By.xpath("//div[@class='ant-message-notice-content']");

    public AirbnbLoginPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void open (){
        driver.get("https://demo5.cybersoft.edu.vn/");
        // vì truy cập page demo5 nên cần thời gian de locator xuat hien
        wait.until(ExpectedConditions.visibilityOfElementLocated(AVATAR_IMG));

    }

    public void login(String username, String password){
        //vi ham open da tim AVATAR_IMG neen chac chan co locator tren giao dien
        WebElement avatarImg = driver.findElement(AVATAR_IMG);
        avatarImg.click();

        WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(LOGIN_BTN));
        loginBtn.click();

        WebElement usernameInput = wait.until(ExpectedConditions.visibilityOfElementLocated(USERNAME_INPUT));
        usernameInput.sendKeys(username);

        WebElement passwordInput = driver.findElement(PASSWORD_INPUT);
        passwordInput.sendKeys(password);

        WebElement loginBtnF = driver.findElement(LOGIN_BTN_FORM);
        loginBtnF.click();
    }

    public boolean isLoginSuccess(){
        WebElement successToast = wait.until(ExpectedConditions.visibilityOfElementLocated(SUCCESS_TOAST));
        return successToast.isDisplayed();
    }

}
