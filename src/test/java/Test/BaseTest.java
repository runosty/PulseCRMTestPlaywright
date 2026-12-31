package Test;

import Config.ConfigReader;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    protected Playwright playwright;
    protected Browser browser;
    protected Page page;

    protected String baseUrl = ConfigReader.getBaseUrl();

    @BeforeMethod
    public void setUp() {

        // Initialize Playwright
        playwright = Playwright.create();

        // Get browser from config.properties
        String browserName = ConfigReader.getProperty("browser");

        BrowserType browserType;

        switch (browserName.toLowerCase()) {

            case "chrome":
            case "chromium":
                browserType = playwright.chromium();
                break;

            case "firefox":
                browserType = playwright.firefox();
                break;

            default:
                throw new IllegalArgumentException(
                        "Unsupported browser: " + browserName
                );
        }

        // Launch browser
        browser = browserType.launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false)
        );

        // Create new page
        page = browser.newPage();
    }

    @AfterMethod
    public void tearDown() {

        // Close browser
        if (browser != null) {
            browser.close();
        }

        // Close Playwright
        if (playwright != null) {
            playwright.close();
        }
    }
}
