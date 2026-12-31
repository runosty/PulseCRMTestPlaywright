package Page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class BudgetPage extends BasePage {
    private final Locator dealTitle;
    private final Locator companyHolder;
    private final Locator valueMoney;
    private final Locator submitDeal;

    public BudgetPage(Page page) {
        super(page);
        this.dealTitle = page.getByPlaceholder("Enterprise Plan");
        this.companyHolder = page.getByPlaceholder("Beta LLC");
        this.valueMoney = page.getByTestId("deal-value-input");
        this.submitDeal = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Add Deal").setExact(true)
        ).first();
    }

    public void fillDealTitle(String title) {
        dealTitle.fill(title);
    }

    public void fillCompanyHolder(String company) {
        companyHolder.fill(company);
    }

    public void fillValueMoney(String value) {
        valueMoney.fill(value);
    }

    public void clickSubmitDeal() {
        submitDeal.click();
    }

    public void createDeal(String title, String company, String value) {
        fillDealTitle(title);
        fillCompanyHolder(company);
        fillValueMoney(value);
        clickSubmitDeal();
    }

    public Locator getValueMoney() {
        return valueMoney;
    }
}
