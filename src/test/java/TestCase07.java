
import com.microsoft.playwright.*;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import pages.ContactPage;

public class TestCase07 {

    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    private Page page;
    private ContactPage contactPage;

    @BeforeMethod
    public void setUp() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        context = browser.newContext();
        page = context.newPage();
        contactPage = new ContactPage(page);
    }

    @AfterMethod
    public void tearDown() {
        if (context != null) context.close();
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }

    @Test(description = "TC_07: Contact Us form submission with valid data")
    public void testContactFormSubmissionWithValidData() {
        // Test Data
        String name = "John Doe";
        String email = "john.doe@example.com";
        String subject = "Product Inquiry";
        String message = "I would like to know more about your hand tools collection. " +
                "Could you please provide me with a catalog and pricing information?";

        // Step 1: Go to 'Contact' page
        page.navigate("https://practicesoftwaretesting.com/contact"); // Replace with actual contact URL

        // Verify we're on the contact page
        Assert.assertTrue(page.url().contains("contact"), "Should be on contact page");

        // Wait for form to load
        contactPage.waitForFormToLoad();

        // Verify contact form is visible
        Assert.assertTrue(contactPage.isContactFormVisible(), "Contact form should be visible");

        // Verify all form fields are present
        Assert.assertTrue(contactPage.areAllFormFieldsVisible(), "All form fields should be visible");

        // Step 2: Fill name, email, subject, and message
        contactPage.fillName(name);
        contactPage.fillEmail(email);
        contactPage.fillSubject(subject);
        contactPage.fillMessage(message);

        // Optional: Verify fields are filled correctly
        Assert.assertEquals(contactPage.txt_name.inputValue(), name, "Name field should contain entered name");
        Assert.assertEquals(contactPage.txt_email.inputValue(), email, "Email field should contain entered email");
        Assert.assertEquals(contactPage.txt_subject.inputValue(), subject, "Subject field should contain entered subject");
        Assert.assertEquals(contactPage.txt_message.inputValue(), message, "Message field should contain entered message");

        // Step 3: Submit the form
        contactPage.clickSubmit();

        // Wait for response
        page.waitForTimeout(3000);

        // Expected Result: Success message appears indicating form was submitted
        Assert.assertTrue(contactPage.isSuccessMessageVisible(), "Success message should be visible after form submission");

        // Verify success message content
        String successMessage = contactPage.getSuccessMessageText();
        Assert.assertTrue(
                successMessage.toLowerCase().contains("success") ||
                        successMessage.toLowerCase().contains("thank you") ||
                        successMessage.toLowerCase().contains("submitted") ||
                        successMessage.toLowerCase().contains("sent"),
                "Success message should indicate successful form submission. Actual message: " + successMessage
        );

        System.out.println("TC_07: Contact Us form submission - PASSED");
        System.out.println("Success message: " + successMessage);
        System.out.println("Form submitted successfully with:");
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Subject: " + subject);
    }


}