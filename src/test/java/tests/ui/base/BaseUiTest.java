package tests.ui.base;

import utils.DriverFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public abstract class BaseUiTest {

    protected WebDriver driver;
    protected static Properties properties = new Properties();

    @BeforeEach
    void setUp() throws IOException {
        loadProperties();
        driver = DriverFactory.getDriver();
        driver.manage().window().maximize();
    }

    @AfterEach
    void tearDown() {
        DriverFactory.quitDriver();
    }

    private void loadProperties() throws IOException {
        if (properties.isEmpty()) {
            try (InputStream input =
                         getClass().getClassLoader().getResourceAsStream("test.properties")) {
                properties.load(input);
            }
        }
    }
}
