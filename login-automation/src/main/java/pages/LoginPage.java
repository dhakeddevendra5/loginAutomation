package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(id = "formEmail")
    private WebElement userIdInput;

    @FindBy(id = "formPassword")
    private WebElement passwordInput;

    @FindBy(css = "button.login-button")
    private WebElement loginButton;

    @FindBy(css = "img.passowrd-visible") // Note: typo in class per real HTML
    private WebElement passwordToggleIcon;

    // The CORRECTED error message locator
    @FindBy(css = "div.invalid-credential-div p.normal-text")
    private WebElement errorMessage;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
        wait.until(ExpectedConditions.visibilityOf(userIdInput));
    }

    public void enterUserId(String userId) {
        wait.until(ExpectedConditions.visibilityOf(userIdInput));
        userIdInput.clear();
        userIdInput.sendKeys(userId);
    }

    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOf(passwordInput));
        passwordInput.clear();
        passwordInput.sendKeys(password);
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        loginButton.click();
    }

    public boolean isLoginButtonEnabled() {
        wait.until(ExpectedConditions.visibilityOf(loginButton));
        return loginButton.isEnabled();
    }

    public void togglePasswordVisibility() {
        try {
            ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", passwordToggleIcon);
            wait.until(ExpectedConditions.elementToBeClickable(passwordToggleIcon));
            passwordToggleIcon.click();
        } catch (ElementClickInterceptedException ex) {
            ((JavascriptExecutor)driver).executeScript("arguments[0].click();", passwordToggleIcon);
        }
    }

    public String getPasswordInputType() {
        wait.until(ExpectedConditions.visibilityOf(passwordInput));
        return passwordInput.getAttribute("type");
    }

    public String getErrorMessage() {
        try {
            wait.withTimeout(Duration.ofSeconds(5));
            wait.until(ExpectedConditions.visibilityOf(errorMessage));
            return errorMessage.getText();
        } catch (NoSuchElementException | TimeoutException e) {
            return "";
        } finally {
            wait.withTimeout(Duration.ofSeconds(10));
        }
    }

    public boolean isUserIdPresent() {
        try {
            return userIdInput.isDisplayed();
        } catch (NoSuchElementException | StaleElementReferenceException ex) {
            return false;
        }
    }

    public boolean isPasswordPresent() {
        try {
            return passwordInput.isDisplayed();
        } catch (NoSuchElementException | StaleElementReferenceException ex) {
            return false;
        }
    }

    public boolean isPasswordTogglePresent() {
        try {
            return passwordToggleIcon.isDisplayed();
        } catch (NoSuchElementException | StaleElementReferenceException ex) {
            return false;
        }
    }
}
