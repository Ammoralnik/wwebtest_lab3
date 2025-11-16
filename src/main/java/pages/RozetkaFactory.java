package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys; // <-- ВАЖНО: Импортируем класс Keys
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.concurrent.ThreadLocalRandom;

import static elements.MainPageElements.*;

public class RozetkaFactory {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public RozetkaFactory(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    private void randomHumanDelay(int minMillis, int maxMillis) {
        try {
            long delay = ThreadLocalRandom.current().nextLong(minMillis, maxMillis);
            Thread.sleep(delay);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void login(String email, String password) {
        wait.until(ExpectedConditions.elementToBeClickable(LOGIN_ICON_BUTTON)).click();
        randomHumanDelay(300, 800);

        wait.until(ExpectedConditions.elementToBeClickable(OTHER_AUTH_METHODS_BUTTON)).click();
        randomHumanDelay(300, 800);

        wait.until(ExpectedConditions.elementToBeClickable(LOGIN_VIA_EMAIL_BUTTON)).click();
        randomHumanDelay(400, 900);

        // Ввести email
        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(EMAIL_INPUT_FIELD));
        emailField.clear();
        emailField.sendKeys(email);
        randomHumanDelay(200, 500);

        // Ввести пароль
        WebElement passwordField = driver.findElement(PASSWORD_INPUT_FIELD);
        passwordField.clear();
        passwordField.sendKeys(password);

        // Задержка
        randomHumanDelay(2300, 3200);

        // Вместо клика по кнопке, отправляем команду "Enter" в поле пароля.
        passwordField.sendKeys(Keys.ENTER);
    }

    // Методы getGeneralAuthError и getEmailValidationError остаются без изменений
    public String getGeneralAuthError() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(GENERAL_AUTH_ERROR_MESSAGE)).getText();
    }

    public String getEmailValidationError() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(EMAIL_VALIDATION_ERROR_MESSAGE)).getText();
    }
}