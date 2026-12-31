package Page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class LeadsPage extends BasePage {
    private final Locator leadsDirectoryTab;
    private final Locator searchInput;
    private final Locator leadRows;

    public LeadsPage(Page page) {
        super(page);
        this.leadsDirectoryTab = page.getByTestId("tab-leads");
        this.searchInput = page.getByTestId("lead-search-input");
        this.leadRows = page.locator("tbody tr");
    }

    public void openLeadsDirectory() {
        leadsDirectoryTab.click();
        leadRows.first().waitFor();
    }

    public void searchLead(String query) {
        searchInput.fill(query);
    }

    public Locator getLeadRows() {
        return leadRows;
    }

    public Locator getLeadByName(String name) {
        return leadRows.getByText(name);
    }
}
