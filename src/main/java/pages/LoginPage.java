package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class LoginPage {

    private final Page page;

    // Made locators public so they can be accessed from test classes
    public Locator txt_email;
    public Locator txt_password;
    public Locator btn_login;

    public LoginPage(Page page) {
        this.page = page;

        this.txt_email = page.locator("#email");
        this.txt_password = page.locator("#password");
        this.btn_login = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login"));
    }

    public void loginWithValidCredentials(String email, String password) {
        txt_email.fill(email);
        txt_password.fill(password);
        page.waitForTimeout(1000); // Optional wait
        btn_login.click();
    }

    // Additional utility methods for better encapsulation (optional)
    public boolean isEmailFieldVisible() {
        return txt_email.isVisible();
    }

    public boolean isPasswordFieldVisible() {
        return txt_password.isVisible();
    }

    public boolean isLoginButtonVisible() {
        return btn_login.isVisible();
    }

    public String getEmailFieldType() {
        return txt_email.getAttribute("type");
    }

    public String getPasswordFieldType() {
        return txt_password.getAttribute("type");
    }

    public String getEmailPlaceholder() {
        return txt_email.getAttribute("placeholder");
    }

    public String getPasswordPlaceholder() {
        return txt_password.getAttribute("placeholder");
    }

    public void fillEmail(String email) {
        txt_email.fill(email);
    }

    public void fillPassword(String password) {
        txt_password.fill(password);
    }

    public void clickLoginButton() {
        btn_login.click();
    }
}