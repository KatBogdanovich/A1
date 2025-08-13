package exemple;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {
    private WebDriver driver = DriverSingleton.getDriverInstance();
    private WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    private By cookiesAcceptButtonLocator = By.xpath("//*[@class='cookies-buttons-wrap']//*[@data-action-button='acceptAll']");
    private By emailInputLocator = By.id("i-subscribe-input");
    private By emailConfirmButton = By.xpath("//*[@id='i-subscribe-input']/following-sibling::button");
    private By subscriptionResultMessage = By.xpath("//*[@class='iziToast-capsule']//*[@class='iziToast-message slideIn']/div");

    public void open() {
        driver.get("https://www.a1.by");
        driver.manage().window().maximize();
    }

    public void clickAcceptCookies() {
        driver.findElement(cookiesAcceptButtonLocator).click();
    }

    public void scrollToEmailInput() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement button = driver.findElement(emailInputLocator);
        wait.until(ExpectedConditions.elementToBeClickable(button));
        js.executeScript("arguments[0].scrollIntoView(true);", button);
    }

    public void typeToEmailInput(String string) {
        driver.findElement(emailInputLocator).sendKeys(string);
    }

    public void clickEmailConfirmButton() {
        driver.findElement(emailConfirmButton).click();
    }

    public String getSubscriptionStatusText() {
        return wait.until(ExpectedConditions.presenceOfElementLocated(subscriptionResultMessage)).getText();
    }
}