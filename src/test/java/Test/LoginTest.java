package Test;

import Page.LoginPage;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginTest extends BaseTest {

    @Test(description = "Verify login functionality with valid credentials")
    public void testSuccessfulLogin() {
        LoginPage loginPage = new LoginPage(page, baseUrl);
        loginPage.loginToApplication("manager@pulsecrm.test", "Pulse123!");

        assertThat(page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign Out"))).isVisible();
        assertThat(page.getByText("manager@pulsecrm.test")).isVisible();
    }
}
