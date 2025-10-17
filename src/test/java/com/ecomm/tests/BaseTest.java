package com.ecomm.tests;

import com.ecomm.utils.ConfigReader;
import com.ecomm.utils.ScreenshotUtil;
import io.qameta.allure.Attachment;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInfo;
import org.openqa.selenium.WebDriver;

public class BaseTest {
    protected WebDriver driver;
    protected Logger log = LogManager.getLogger(BaseTest.class);

    @BeforeEach
    public void setUp(TestInfo testInfo) {
        String browser = System.getProperty("browser", ConfigReader.get("browser"));
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", ConfigReader.get("headless")));
        DriverFactory.initDriver(browser, headless);
        driver = DriverFactory.getDriver();
        driver.get(ConfigReader.get("baseUrl"));
        log.info("Launched browser and navigated to: " + ConfigReader.get("baseUrl"));
    }

    @AfterEach
    public void tearDown(TestInfo testInfo) {
        // Screenshot saving is handled in individual test catch blocks or via JUnit extensions
        DriverFactory.quitDriver();
    }

    @Attachment(value = "Failure Screenshot", type = "image/png")
    public byte[] saveScreenshot(byte[] data) {
        return data;
    }
}
