package factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import utils.ConfigReader;

import java.util.Map;

public class DriverFactory {

    public static WebDriver initDriver() {

        String browser = ConfigReader.getProperty("browser");

        if (browser == null) {
            throw new RuntimeException("Browser is not defined in config file");
        }

        System.out.println("Browser = " + browser);

        WebDriver driver;

        if (browser.equalsIgnoreCase("chrome")) {

            ChromeOptions options = new ChromeOptions();

            // Disable notifications + password manager + autofill
            options.addArguments("--incognito");
            options.addArguments("--disable-notifications");
            options.addArguments("--disable-save-password-bubble");
            options.addArguments("--disable-autofill-keyboard-accessory-view");

            options.setExperimentalOption("prefs", Map.of(
                    "credentials_enable_service", false,
                    "profile.password_manager_enabled", false,
                    "profile.default_content_setting_values.notifications", 2
            ));

            driver = new ChromeDriver(options);

        } else {
            throw new RuntimeException("Browser not supported: " + browser);
        }

        driver.manage().window().maximize();

        return driver;
    }
}