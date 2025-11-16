package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.aeonbits.owner.ConfigFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.Collections;

public class DriverManager {
    public static WebDriver driver;

    private static final DriverConfig cfg = ConfigFactory.create(DriverConfig.class);

    public static synchronized WebDriver initOrGetDriver() {
        if (driver == null) {
            WebDriverManager.chromedriver().setup();

            ChromeOptions options = new ChromeOptions();

            String profilePath = System.getProperty("user.dir") + "/chrome-profile";
            options.addArguments("--user-data-dir=" + profilePath);


            options.setExperimentalOption("excludeSwitches", Collections.singletonList("enable-automation"));
            options.addArguments("--disable-blink-features=AutomationControlled");

            driver = new ChromeDriver(options);
            driver.manage().window().maximize();
            driver.get(cfg.url());
        }
        return driver;
    }
}