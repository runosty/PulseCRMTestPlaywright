package Test;

import Page.LeadsPage;
import Page.LoginPage;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LeadsTest extends BaseTest {

    @Test(description = "Verify searching a lead in lowercase ('alex')")
    public void testSearchLeadLowercase() {
        LoginPage loginPage = new LoginPage(page, baseUrl);
        loginPage.loginToApplication("manager@pulsecrm.test", "Pulse123!");
        loginPage.waitForSuccessfulLogin();

        LeadsPage leadsPage = new LeadsPage(page);
        leadsPage.openLeadsDirectory();
        leadsPage.searchLead("alex");

        assertThat(leadsPage.getLeadRows()).hasCount(1);
        assertThat(leadsPage.getLeadByName("Alex Mercer")).isVisible();
        assertThat(leadsPage.getLeadByName("Sofia Lind")).isHidden();
    }
}
