package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class HomePage {
    private final Page page;

    // Navigation bar locators
    public Locator logo;
    public Locator home_btn;
    public Locator category_btn;
    public Locator contact_btn;
    public Locator signIn_btn;
    public Locator language_select;

    // Category dropdown locators
    public Locator handTools_category;
    public Locator powerTools_category;
    public Locator other_category;
    public Locator specialTools_category;
    public Locator rentals_category;

    // Constructor
    public HomePage(Page page) {
        this.page = page;

        // Navigation bar elements
        this.logo = page.locator("[data-test='nav-logo']").or(page.locator("img[alt*='logo']")).or(page.locator(".navbar-brand"));
        this.home_btn = page.locator("[data-test='nav-home']").or(page.locator("text=Home"));
        this.category_btn = page.locator("[data-test='nav-categories']").or(page.locator("text=Categories")).or(page.locator("button:has-text('Categories')"));
        this.contact_btn = page.locator("[data-test='nav-contact']").or(page.locator("text=Contact"));
        this.signIn_btn = page.locator("[data-test='nav-sign-in']").or(page.locator("text=Sign in")).or(page.locator("a:has-text('Sign in')"));
        this.language_select = page.locator("[data-test='nav-language']").or(page.locator("text=EN"));

        // Category dropdown items (these will be visible after clicking Categories)
        this.handTools_category = page.locator("[data-test='nav-hand-tools']").or(page.locator("text=Hand Tools"));
        this.powerTools_category = page.locator("[data-test='nav-power-tools']").or(page.locator("text=Power Tools"));
        this.other_category = page.locator("[data-test='nav-other']").or(page.locator("text=Other"));
        this.specialTools_category = page.locator("[data-test='nav-special-tools']").or(page.locator("text=Special Tools"));
        this.rentals_category = page.locator("[data-test='nav-rentals']").or(page.locator("text=Rentals"));
    }

    /**
     * Opens the category dropdown menu
     */
    public void openCategoryDropdown() {
        // Click on Categories button to open dropdown
        category_btn.click();

        // Wait for dropdown to be visible
        page.waitForTimeout(500);
    }

    /**
     * Navigates to a specific category by name
     * @param categoryName - The category to navigate to (e.g., "Hand Tools", "Power Tools", etc.)
     */
    public void navigateToCategory(String categoryName) {
        // Open the category dropdown first
        openCategoryDropdown();

        // Click on the specific category based on the name
        switch (categoryName.toLowerCase()) {
            case "hand tools":
                handTools_category.click();
                break;
            case "power tools":
                powerTools_category.click();
                break;
            case "other":
                other_category.click();
                break;
            case "special tools":
                specialTools_category.click();
                break;
            case "rentals":
                rentals_category.click();
                break;
            default:
                throw new IllegalArgumentException("Category '" + categoryName + "' not found. Available categories: Hand Tools, Power Tools, Other, Special Tools, Rentals");
        }

        // Wait for page to load
        page.waitForTimeout(2000);
    }

    /**
     * Navigates to Hand Tools category
     */
    public void navigateToHandTools() {
        navigateToCategory("Hand Tools");
    }

    /**
     * Navigates to Power Tools category
     */
    public void navigateToPowerTools() {
        navigateToCategory("Power Tools");
    }

    /**
     * Navigates to Other category
     */
    public void navigateToOther() {
        navigateToCategory("Other");
    }

    /**
     * Navigates to Special Tools category
     */
    public void navigateToSpecialTools() {
        navigateToCategory("Special Tools");
    }

    /**
     * Navigates to Rentals category
     */
    public void navigateToRentals() {
        navigateToCategory("Rentals");
    }

    /**
     * Hovers over the Categories button to show dropdown (alternative approach)
     */
    public void hoverOverCategories() {
        category_btn.hover();
        page.waitForTimeout(500);
    }

    /**
     * Checks if category dropdown is open/visible
     * @return true if dropdown is visible, false otherwise
     */
    public boolean isCategoryDropdownVisible() {
        return handTools_category.isVisible() || powerTools_category.isVisible();
    }

    /**
     * Gets the current page URL
     * @return current page URL
     */
    public String getCurrentUrl() {
        return page.url();
    }

    /**
     * Verifies if we're on a specific category page
     * @param categoryName - Expected category name
     * @return true if on the correct category page
     */
    public boolean isOnCategoryPage(String categoryName) {
        return page.url().toLowerCase().contains(categoryName.toLowerCase().replace(" ", "-")) ||
                page.locator("h1, h2").filter(new Locator.FilterOptions().setHasText(categoryName)).isVisible();
    }

    /**
     * Clicks on the Home button
     */
    public void clickHome() {
        home_btn.click();
    }

    /**
     * Clicks on the Contact button
     */
    public void clickContact() {
        contact_btn.click();
    }

    /**
     * Clicks on the Sign In button
     */
    public void clickSignIn() {
        signIn_btn.click();
    }

    /**
     * Checks if an element is visible
     * @param locator - The element to check
     * @return true if visible, false otherwise
     */
    public boolean isElementVisible(Locator locator) {
        return locator.isVisible();
    }

    /**
     * Waits for the page to load completely
     */
    public void waitForPageLoad() {
        page.waitForLoadState();
    }

    /**
     * Gets the page title
     * @return page title
     */
    public String getPageTitle() {
        return page.title();
    }
}