package elements;

import org.openqa.selenium.By;

public class MainPageElements {

    public static final By LOGIN_ICON_BUTTON = By.cssSelector("button[data-testid='header-auth-btn']");

    public static final By OTHER_AUTH_METHODS_BUTTON = By.xpath("//button[contains(@class, 'social-buttons__button-open')]");
    public static final By LOGIN_VIA_EMAIL_BUTTON = By.xpath("//button[@title='Email']");
    public static final By EMAIL_INPUT_FIELD = By.id("email");
    public static final By PASSWORD_INPUT_FIELD = By.id("password");
    public static final By SUBMIT_LOGIN_BUTTON = By.xpath("//button[@type='submit']");
    public static final By GENERAL_AUTH_ERROR_MESSAGE = By.xpath("//div[contains(@class, 'form__hint_type_warning')]");
    public static final By EMAIL_VALIDATION_ERROR_MESSAGE = By.xpath("//p[contains(@class, 'validation-message')]");
}