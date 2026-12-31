package Page;

import com.microsoft.playwright.Page;

public class BasePage {
    protected Page page;

    public BasePage(Page page) {
        this.page = page;
    }

    public void navigateTo(String url) {
        page.navigate(url);
    }

    public void click(String locator) {
        page.locator(locator).click();
    }

    public void fill(String locator, String text) {
        page.locator(locator).fill(text);
    }

    public String getText(String locator) {
        return page.locator(locator).innerText();
    }
}
