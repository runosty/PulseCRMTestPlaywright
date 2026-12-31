package Test;

import Page.BudgetPage;
import Page.LoginPage;
import org.testng.annotations.Test;

public class BudgetTest extends BaseTest {

    @Test(description = "Negative test: creating a deal with negative budget (-500)")
    public void testBudgetAllocation() {
        LoginPage loginPage = new LoginPage(page, baseUrl);
        loginPage.loginToApplication("manager@pulsecrm.test", "Pulse123!");
        loginPage.waitForSuccessfulLogin();

        BudgetPage budgetPage = new BudgetPage(page);

        budgetPage.fillDealTitle("Negative Budget Test");
        budgetPage.fillCompanyHolder("Test Company");
        budgetPage.fillValueMoney("-500");
        budgetPage.clickSubmitDeal();
    }

}
