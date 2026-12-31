package Page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class LoginPage extends BasePage {
    private final String baseUrl;
    private final Locator signInRegisterLink;
    private final Locator emailInput;
    private final Locator passwordInput;
    private final Locator submitButton;
    private final Locator signOutButton;

    public LoginPage(Page page, String baseUrl) {
        super(page);
        this.baseUrl = baseUrl;
        this.signInRegisterLink = page.getByText("Sign In to Workspace");
        this.emailInput = page.getByPlaceholder("Email").first();
        this.passwordInput = page.getByPlaceholder("Password").first();
        this.submitButton = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Sign In").setExact(true)
        ).first();
        this.signOutButton = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Sign Out")
        );
    }

    public void openWebsite() {
        navigateTo(baseUrl);
    }

    public void clickSignInRegister() {
        signInRegisterLink.click();
    }

    public void login(String email, String password) {
        emailInput.fill(email);
        passwordInput.fill(password);
        submitButton.click();
    }

    public void loginToApplication(String email, String password) {
        openWebsite();
        clickSignInRegister();
        login(email, password);
    }

    public void waitForSuccessfulLogin() {
        signOutButton.waitFor();
    }

    public Locator getSignOutButton() {
        return signOutButton;
    }
}
