package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class ContactPage {

    private final Page page;

    // Contact form locators
    public Locator txt_name;
    public Locator txt_email;
    public Locator txt_subject;
    public Locator txt_message;
    public Locator btn_submit;

    // Success/Error message locators
    public Locator success_message;
    public Locator error_message;

    // Page elements
    public Locator page_title;
    public Locator contact_form;

    public ContactPage(Page page) {
        this.page = page;

        // Contact form field locators with multiple fallback strategies
        this.txt_name = page.locator("[data-test='contact-name']")
                .or(page.locator("#name"))
                .or(page.locator("input[name='name']"))
                .or(page.locator("input[placeholder*='Name']"));

        this.txt_email = page.locator("[data-test='contact-email']")
                .or(page.locator("#email"))
                .or(page.locator("input[name='email']"))
                .or(page.locator("input[type='email']"));

        this.txt_subject = page.locator("[data-test='contact-subject']")
                .or(page.locator("#subject"))
                .or(page.locator("input[name='subject']"))
                .or(page.locator("input[placeholder*='Subject']"));

        this.txt_message = page.locator("[data-test='contact-message']")
                .or(page.locator("#message"))
                .or(page.locator("textarea[name='message']"))
                .or(page.locator("textarea[placeholder*='Message']"));

        this.btn_submit = page.locator("[data-test='contact-submit']")
                .or(page.locator("button[type='submit']"))
                .or(page.locator("input[type='submit']"))
                .or(page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Submit")))
                .or(page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Send")));

        // Success/Error message locators
        this.success_message = page.locator("[data-test='contact-success']")
                .or(page.locator(".alert-success"))
                .or(page.locator(".success"))
                .or(page.locator("text=Success"))
                .or(page.locator("text=Thank you"))
                .or(page.locator("text=Message sent"))
                .or(page.locator("text=form was submitted"));

        this.error_message = page.locator("[data-test='contact-error']")
                .or(page.locator(".alert-danger"))
                .or(page.locator(".error"))
                .or(page.locator(".alert-error"));

        // Page elements
        this.page_title = page.locator("h1")
                .or(page.locator("h2"))
                .or(page.locator("[data-test='page-title']"));

        this.contact_form = page.locator("form")
                .or(page.locator("[data-test='contact-form']"));
    }

    /**
     * Fills and submits the contact form with all required information
     * @param name - Full name of the person
     * @param email - Email address
     * @param subject - Subject of the message
     * @param message - Message content
     */
    public void submitContactForm(String name, String email, String subject, String message) {
        fillName(name);
        fillEmail(email);
        fillSubject(subject);
        fillMessage(message);
        clickSubmit();
    }

    /**
     * Fills the name field
     * @param name - Name to enter
     */
    public void fillName(String name) {
        txt_name.clear();
        txt_name.fill(name);
    }

    /**
     * Fills the email field
     * @param email - Email to enter
     */
    public void fillEmail(String email) {
        txt_email.clear();
        txt_email.fill(email);
    }

    /**
     * Fills the subject field
     * @param subject - Subject to enter
     */
    public void fillSubject(String subject) {
        txt_subject.clear();
        txt_subject.fill(subject);
    }

    /**
     * Fills the message field
     * @param message - Message to enter
     */
    public void fillMessage(String message) {
        txt_message.clear();
        txt_message.fill(message);
    }

    /**
     * Clicks the submit button
     */
    public void clickSubmit() {
        btn_submit.click();
    }

    /**
     * Checks if success message is visible
     * @return true if success message is displayed
     */
    public boolean isSuccessMessageVisible() {
        try {
            return success_message.isVisible();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Checks if error message is visible
     * @return true if error message is displayed
     */
    public boolean isErrorMessageVisible() {
        try {
            return error_message.isVisible();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Gets the success message text
     * @return success message text
     */
    public String getSuccessMessageText() {
        if (isSuccessMessageVisible()) {
            return success_message.textContent();
        }
        return "";
    }

    /**
     * Gets the error message text
     * @return error message text
     */
    public String getErrorMessageText() {
        if (isErrorMessageVisible()) {
            return error_message.textContent();
        }
        return "";
    }

    /**
     * Checks if all form fields are visible
     * @return true if all required fields are visible
     */
    public boolean areAllFormFieldsVisible() {
        return txt_name.isVisible() &&
                txt_email.isVisible() &&
                txt_subject.isVisible() &&
                txt_message.isVisible() &&
                btn_submit.isVisible();
    }

    /**
     * Checks if the contact form is present on the page
     * @return true if contact form is visible
     */
    public boolean isContactFormVisible() {
        return contact_form.isVisible();
    }

    /**
     * Gets the page title text
     * @return page title text
     */
    public String getPageTitle() {
        return page_title.textContent();
    }

    /**
     * Waits for the form to be loaded
     */
    public void waitForFormToLoad() {
        contact_form.waitFor();
        txt_name.waitFor();
        txt_email.waitFor();
        txt_subject.waitFor();
        txt_message.waitFor();
        btn_submit.waitFor();
    }

    /**
     * Clears all form fields
     */
    public void clearAllFields() {
        txt_name.clear();
        txt_email.clear();
        txt_subject.clear();
        txt_message.clear();
    }

    /**
     * Gets field validation messages (if any)
     * @param fieldName - name of the field to check
     * @return validation message text or empty string
     */
    public String getFieldValidationMessage(String fieldName) {
        Locator validationMessage = null;

        switch (fieldName.toLowerCase()) {
            case "name":
                validationMessage = page.locator("text=Name is required")
                        .or(page.locator("#name ~ .error"))
                        .or(page.locator("[data-test='name-error']"));
                break;
            case "email":
                validationMessage = page.locator("text=Email is required")
                        .or(page.locator("text=Invalid email"))
                        .or(page.locator("#email ~ .error"))
                        .or(page.locator("[data-test='email-error']"));
                break;
            case "subject":
                validationMessage = page.locator("text=Subject is required")
                        .or(page.locator("#subject ~ .error"))
                        .or(page.locator("[data-test='subject-error']"));
                break;
            case "message":
                validationMessage = page.locator("text=Message is required")
                        .or(page.locator("#message ~ .error"))
                        .or(page.locator("[data-test='message-error']"));
                break;
        }

        if (validationMessage != null && validationMessage.isVisible()) {
            return validationMessage.textContent();
        }
        return "";
    }

    /**
     * Checks field attributes for validation
     * @param fieldName - field to check
     * @param attribute - attribute to check (e.g., "required")
     * @return attribute value or null
     */
    public String getFieldAttribute(String fieldName, String attribute) {
        Locator field = null;

        switch (fieldName.toLowerCase()) {
            case "name":
                field = txt_name;
                break;
            case "email":
                field = txt_email;
                break;
            case "subject":
                field = txt_subject;
                break;
            case "message":
                field = txt_message;
                break;
        }

        if (field != null) {
            return field.getAttribute(attribute);
        }
        return null;
    }

    /**
     * Waits for success message to appear
     * @param timeoutMs - timeout in milliseconds
     */
    public void waitForSuccessMessage(int timeoutMs) {
        success_message.waitFor(new Locator.WaitForOptions().setTimeout(timeoutMs));
    }

    /**
     * Waits for error message to appear
     * @param timeoutMs - timeout in milliseconds
     */
    public void waitForErrorMessage(int timeoutMs) {
        error_message.waitFor(new Locator.WaitForOptions().setTimeout(timeoutMs));
    }
}