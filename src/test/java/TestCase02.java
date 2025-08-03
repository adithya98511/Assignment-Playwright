
import com.microsoft.playwright.*;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import pages.HomePage;
import pages.LoginPage;

public class TestCase02 {

    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    private Page page;
    private LoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        context = browser.newContext();
        page = context.newPage();
        loginPage = new LoginPage(page);
    }

    @AfterMethod
    public void tearDown() {
        if (context != null) context.close();
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }

    @Test(description = "TC_Login_01: Login with valid credentials")
    public void testLoginWithValidCredentials() {
        // Test Data
        String validEmail = "john.doe@example.com";
        String validPassword = "SecurePass123!";

        // Step 1: Navigate to Login page
        page.navigate("https://practicesoftwaretesting.com/auth/login");

        // Verify we're on the login page
        Assert.assertTrue(page.url().contains("login"), "Should be on login page");
        Assert.assertTrue(loginPage.txt_email.isVisible(), "Email field should be visible");
        Assert.assertTrue(loginPage.txt_password.isVisible(), "Password field should be visible");
        Assert.assertTrue(loginPage.btn_login.isVisible(), "Login button should be visible");

        // Step 2: Enter valid credentials and login
        loginPage.loginWithValidCredentials(validEmail, validPassword);

        // Step 3: Wait for navigation after login
        page.waitForTimeout(3000);

        // Step 4: Verify successful login
        Assert.assertTrue(
                page.url().contains("dashboard") ||
                        page.url().contains("home") ||
                        page.url().contains("profile") ||
                        page.locator("text=Welcome").isVisible() ||
                        page.locator("text=Logout").isVisible(),
                "User should be redirected to dashboard/home after successful login"
        );

        // Additional verification - check for user-specific content
        Assert.assertFalse(page.url().contains("login"), "Should not be on login page after successful login");

        System.out.println("TC_Login_01: Login with valid credentials - PASSED");
        System.out.println("Successfully logged in with email: " + validEmail);
    }

    @Test(description = "TC_02: Navigate to 'Hand Tools' category after login")
    public void testCategoryNavigationAfterLogin() {
        // Test Data
        String validEmail = "john.doe@example.com"; // Use a valid account created beforehand
        String validPassword = "SecurePass123!";

        // Step 1: Navigate to Login page
        page.navigate("https://practicesoftwaretesting.com/auth/login");

        // Step 2: Login
        loginPage.loginWithValidCredentials(validEmail, validPassword);

        // Step 3: Wait for login to complete
        page.waitForSelector("text=Logout");

        // Step 4: Initialize HomePage
        HomePage homePage = new HomePage(page);
        homePage.waitForPageLoad();

        // Step 5: Open categories and navigate to "Hand Tools"
        homePage.navigateToHandTools();

        // Step 6: Verify navigation to correct category
        Assert.assertTrue(
                homePage.isOnCategoryPage("Hand Tools"),
                "User should be on the Hand Tools category page"
        );

        System.out.println("TC_02: Navigated to Hand Tools category after login - PASSED");
    }


}