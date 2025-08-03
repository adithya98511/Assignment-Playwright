

import com.microsoft.playwright.*;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.SignUpPage;

public class TestCase01 {

    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    private Page page;
    private SignUpPage signUpPage;

    @BeforeMethod
    public void setUp() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        context = browser.newContext();
        page = context.newPage();
        signUpPage = new SignUpPage(page);
    }

    @AfterMethod
    public void tearDown() {
        if (context != null) context.close();
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }

    @Test(description = "TC_01: Sign up with a unique user and log in")
    public void testSignUpWithUniqueUserAndLogin() {
        // Test Data
        String firstName = "John";
        String lastName = "Doe";
        String dob = "1990-01-15";
        String address = "123 Main Street";
        String postcode = "12345";
        String city = "New York";
        String state = "NY";
        String country = "USA";
        String uniqueEmail = "john.doe." + System.currentTimeMillis() + "@example.com";
        String password = "SecurePass123!";

        // Step 1: Navigate to Signup page
        page.navigate("https://practicesoftwaretesting.com/auth/register");

        // Verify we're on the signup page
        Assert.assertTrue(page.url().contains("register"), "User should be on signup page");

        // Step 2: Fill valid details (unique username/email)
        signUpPage.registerWithValidData(
                firstName,
                lastName,
                dob,
                address,
                postcode,
                city,
                state,
                country,
                uniqueEmail,
                password
        );



        // Verify successful registration (user is redirected)
        // This could be checking for a success message or redirect to login page
        Assert.assertTrue(
                page.url().contains("login"),
                "User should be redirected to login page or see success message after registration"
        );

        // Step 4: Navigate to Login page (if not already redirected)
        if (!page.url().contains("login")) {
            page.navigate("https://practicesoftwaretesting.com/auth/login"); // Replace with actual login URL
        }

        // Step 5: Enter credentials
        page.locator("#email").fill(uniqueEmail); // Assuming email is used as username
        page.locator("#password").fill(password);

        // Step 6: Click Login
        page.locator("button[type='submit']").click();

        // Expected Result: User is signed up, redirected to login, and logged in successfully
        // Verify successful login (could be dashboard, profile page, or welcome message)
        Assert.assertTrue(
                page.url().contains("dashboard") ||
                        page.url().contains("home") ||
                        page.locator("text=Welcome").isVisible() ||
                        page.locator("text=Logout").isVisible(),
                "User should be logged in successfully and see dashboard/home page or welcome message"
        );

        // Additional verification: Check if user-specific content is displayed
        Assert.assertTrue(
                page.locator("text=" + firstName).isVisible() ||
                        page.locator("text=" + uniqueEmail).isVisible(),
                "User's name or email should be visible after successful login"
        );

        System.out.println("TC_01: Sign up with unique user and login - PASSED");
        System.out.println("User successfully registered with email: " + uniqueEmail);
        System.out.println("User successfully logged in");
    }


}
