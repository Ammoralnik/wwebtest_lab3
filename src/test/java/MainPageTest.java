import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import pages.RozetkaFactory;
import utils.DriverManager;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainPageTest {

    private static WebDriver driver;
    private RozetkaFactory rozetkaFactory;

    @BeforeAll
    public static void setupAll() {
        driver = DriverManager.initOrGetDriver();
    }

    @BeforeEach
    public void setup() {
        rozetkaFactory = new RozetkaFactory(driver);
    }

    @AfterEach
    public void tearDownEach() {
        try {
            driver.findElement(By.cssSelector("[data-testid='modal-close-btn']")).click();
        } catch (NoSuchElementException e) {
            System.out.println("Modal close button not found, assuming it's already closed.");
        }
    }

    @Test
    @DisplayName("Проверка ошибки при вводе неверного формата email")
    public void testInvalidEmailFormat() {
        rozetkaFactory.login("invalid-email", "somePassword");

        String expectedError = "Невірний формат email";
        String actualError = rozetkaFactory.getEmailValidationError();

        assertEquals(expectedError, actualError, "Текст ошибки формата email не совпадает с ожидаемым");
    }

    @Test
    @DisplayName("Проверка ошибки при вводе данных незарегистрированного пользователя")
    public void testNonExistentUser() {
        String randomEmail = "myCustomUser123" + System.currentTimeMillis() + "@gmail.com";
        rozetkaFactory.login(randomEmail, "someRandomPassword");

        String expectedError = "Такий користувач не зареєстрований";
        String actualError = rozetkaFactory.getGeneralAuthError();

        assertEquals(expectedError, actualError, "Текст ошибки о незарегистрированном пользователе не совпадает");
    }

    @Test
    @DisplayName("Проверка ошибки при вводе неверного пароля для существующего пользователя")
    public void testIncorrectPassword() {
        String existingEmail = "xrenander@gmail.com";

        rozetkaFactory.login(existingEmail, "osaofjisodjfiosadjf");

        String expectedError = "Ви ввели неправильний пароль";
        String actualError = rozetkaFactory.getGeneralAuthError();

        assertEquals(expectedError, actualError, "Текст ошибки о неверном пароле не совпадает");
    }

    @AfterAll
    public static void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}