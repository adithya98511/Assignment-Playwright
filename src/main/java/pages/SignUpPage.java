package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class SignUpPage {

    private final Page page;

    Locator txt_firstName;
    Locator txt_lastName;
    Locator txt_dob;
    Locator txt_address;
    Locator txt_postcode;
    Locator txt_city;
    Locator txt_state;
    Locator txt_country;
    Locator txt_email;
    Locator txt_password;
    Locator btn_register;

    public SignUpPage(Page page) {
        this.page = page;

        this.txt_firstName = page.locator("#firstName");
        this.txt_lastName = page.locator("#lastName");
        this.txt_dob = page.locator("#dob");
        this.txt_address = page.locator("#address");
        this.txt_postcode = page.locator("#postcode");
        this.txt_city = page.locator("#city");
        this.txt_state = page.locator("#state");
        this.txt_country = page.locator("#country");
        this.txt_email = page.locator("#email");
        this.txt_password = page.locator("#password");
        this.btn_register = page.locator("button[type='submit']");
    }

    public void registerWithValidData(String firstName, String lastName, String dob,
                                      String address, String postcode, String city,
                                      String state, String country, String email,
                                      String password) {
        txt_firstName.fill(firstName);
        txt_lastName.fill(lastName);
        txt_dob.fill(dob);
        txt_address.fill(address);
        txt_postcode.fill(postcode);
        txt_city.fill(city);
        txt_state.fill(state);
        txt_country.fill(country);
        txt_email.fill(email);
        txt_password.fill(password);

        page.waitForTimeout(2000); // Optional pause before submit
        btn_register.click();
    }
}
