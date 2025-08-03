package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class ProductPage {

    private final Page page;

    // Product detail elements
    public Locator product_image;
    public Locator product_title;
    public Locator product_price;
    public Locator product_description;
    public Locator add_to_cart_button;

    // Additional product information
    public Locator product_sku;
    public Locator product_brand;
    public Locator product_category;
    public Locator product_availability;
    public Locator product_rating;
    public Locator product_reviews;

    // Quantity controls
    public Locator quantity_input;
    public Locator quantity_increase;
    public Locator quantity_decrease;

    // Product images/gallery
    public Locator main_product_image;
    public Locator product_thumbnail_images;
    public Locator image_zoom;

    // Navigation elements
    public Locator breadcrumb;
    public Locator back_to_products;

    // Success messages
    public Locator cart_success_message;
    public Locator cart_notification;

    public ProductPage(Page page) {
        this.page = page;

        // Main product information with multiple fallback locators
        this.product_image = page.locator("[data-test='product-image']")
                .or(page.locator(".product-image img"))
                .or(page.locator("#product-image"))
                .or(page.locator("img[alt*='product']"))
                .or(page.locator(".main-image img"));

        this.product_title = page.locator("[data-test='product-title']")
                .or(page.locator("h1"))
                .or(page.locator(".product-title"))
                .or(page.locator("#product-title"))
                .or(page.locator(".product-name"));

        this.product_price = page.locator("[data-test='product-price']")
                .or(page.locator(".price"))
                .or(page.locator(".product-price"))
                .or(page.locator("#price"))
                .or(page.locator("text=/\\$[0-9]+\\.?[0-9]*/"));

        this.product_description = page.locator("[data-test='product-description']")
                .or(page.locator(".product-description"))
                .or(page.locator("#description"))
                .or(page.locator(".description"))
                .or(page.locator("p:has-text('description')"))
                .or(page.locator(".product-details"));

        this.add_to_cart_button = page.locator("[data-test='add-to-cart']")
                .or(page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Add to Cart")))
                .or(page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Add to Basket")))
                .or(page.locator("button:has-text('Add to Cart')"))
                .or(page.locator("#add-to-cart"))
                .or(page.locator(".add-to-cart"));

        // Additional product information
        this.product_sku = page.locator("[data-test='product-sku']")
                .or(page.locator("text=/SKU:?\\s*[A-Z0-9]+/"))
                .or(page.locator(".sku"));

        this.product_brand = page.locator("[data-test='product-brand']")
                .or(page.locator(".brand"))
                .or(page.locator("text=/Brand:?\\s*\\w+/"));

        this.product_category = page.locator("[data-test='product-category']")
                .or(page.locator(".category"))
                .or(page.locator("text=/Category:?\\s*\\w+/"));

        this.product_availability = page.locator("[data-test='product-availability']")
                .or(page.locator(".availability"))
                .or(page.locator("text=/In Stock|Out of Stock|Available/"));

        // Quantity controls
        this.quantity_input = page.locator("[data-test='quantity']")
                .or(page.locator("input[name='quantity']"))
                .or(page.locator("#quantity"))
                .or(page.locator("input[type='number']"));

        this.quantity_increase = page.locator("[data-test='quantity-increase']")
                .or(page.locator(".quantity-plus"))
                .or(page.locator("button:has-text('+')"));

        this.quantity_decrease = page.locator("[data-test='quantity-decrease']")
                .or(page.locator(".quantity-minus"))
                .or(page.locator("button:has-text('-')"));

        // Product images
        this.main_product_image = page.locator("[data-test='main-product-image']")
                .or(page.locator(".main-image img"))
                .or(page.locator("#main-image"));

        this.product_thumbnail_images = page.locator("[data-test='thumbnail-images']")
                .or(page.locator(".thumbnail img"))
                .or(page.locator(".product-thumbnails img"));

        // Navigation
        this.breadcrumb = page.locator("[data-test='breadcrumb']")
                .or(page.locator(".breadcrumb"))
                .or(page.locator("nav ol"));

        // Success messages
        this.cart_success_message = page.locator("[data-test='cart-success']")
                .or(page.locator(".alert-success"))
                .or(page.locator("text=Added to cart"))
                .or(page.locator("text=Item added"));

        this.cart_notification = page.locator("[data-test='cart-notification']")
                .or(page.locator(".notification"))
                .or(page.locator(".toast"));
    }

    /**
     * Verifies all main product detail elements are visible
     * @return true if image, price, description, and add to cart button are visible
     */
    public boolean areMainProductDetailsVisible() {
        return isProductImageVisible() &&
                isProductPriceVisible() &&
                isProductDescriptionVisible() &&
                isAddToCartButtonVisible();
    }

    /**
     * Checks if product image is visible
     * @return true if product image is visible
     */
    public boolean isProductImageVisible() {
        return product_image.isVisible();
    }

    /**
     * Checks if product price is visible
     * @return true if product price is visible
     */
    public boolean isProductPriceVisible() {
        return product_price.isVisible();
    }

    /**
     * Checks if product description is visible
     * @return true if product description is visible
     */
    public boolean isProductDescriptionVisible() {
        return product_description.isVisible();
    }

    /**
     * Checks if add to cart button is visible
     * @return true if add to cart button is visible
     */
    public boolean isAddToCartButtonVisible() {
        return add_to_cart_button.isVisible();
    }

    /**
     * Gets the product title text
     * @return product title
     */
    public String getProductTitle() {
        if (product_title.isVisible()) {
            return product_title.textContent().trim();
        }
        return "";
    }

    /**
     * Gets the product price text
     * @return product price
     */
    public String getProductPrice() {
        if (product_price.isVisible()) {
            return product_price.textContent().trim();
        }
        return "";
    }

    /**
     * Gets the product description text
     * @return product description
     */
    public String getProductDescription() {
        if (product_description.isVisible()) {
            return product_description.textContent().trim();
        }
        return "";
    }

    /**
     * Gets the product image source URL
     * @return image src attribute
     */
    public String getProductImageSrc() {
        if (product_image.isVisible()) {
            return product_image.getAttribute("src");
        }
        return "";
    }

    /**
     * Clicks the add to cart button
     */
    public void clickAddToCart() {
        add_to_cart_button.click();
    }

    /**
     * Sets the quantity value
     * @param quantity - desired quantity
     */
    public void setQuantity(int quantity) {
        if (quantity_input.isVisible()) {
            quantity_input.clear();
            quantity_input.fill(String.valueOf(quantity));
        }
    }

    /**
     * Gets the current quantity value
     * @return current quantity as integer
     */
    public int getCurrentQuantity() {
        if (quantity_input.isVisible()) {
            String value = quantity_input.inputValue();
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                return 1; // default quantity
            }
        }
        return 1;
    }

    /**
     * Increases quantity by clicking the plus button
     */
    public void increaseQuantity() {
        if (quantity_increase.isVisible()) {
            quantity_increase.click();
        }
    }

    /**
     * Decreases quantity by clicking the minus button
     */
    public void decreaseQuantity() {
        if (quantity_decrease.isVisible()) {
            quantity_decrease.click();
        }
    }

    /**
     * Adds product to cart with specified quantity
     * @param quantity - desired quantity
     */
    public void addToCartWithQuantity(int quantity) {
        setQuantity(quantity);
        clickAddToCart();
    }

    /**
     * Checks if cart success message is visible
     * @return true if success message appears
     */
    public boolean isCartSuccessMessageVisible() {
        try {
            return cart_success_message.isVisible();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Gets the cart success message text
     * @return success message text
     */
    public String getCartSuccessMessage() {
        if (isCartSuccessMessageVisible()) {
            return cart_success_message.textContent().trim();
        }
        return "";
    }

    /**
     * Waits for cart success message to appear
     * @param timeoutMs - timeout in milliseconds
     */
    public void waitForCartSuccessMessage(int timeoutMs) {
        cart_success_message.waitFor(new Locator.WaitForOptions().setTimeout(timeoutMs));
    }

    /**
     * Clicks on a thumbnail image
     * @param index - index of thumbnail image (0-based)
     */
    public void clickThumbnailImage(int index) {
        if (product_thumbnail_images.count() > index) {
            product_thumbnail_images.nth(index).click();
        }
    }

    /**
     * Verifies if product has multiple images
     * @return true if multiple product images are available
     */
    public boolean hasMultipleImages() {
        return product_thumbnail_images.count() > 1;
    }

    /**
     * Gets the product SKU if available
     * @return product SKU or empty string
     */
    public String getProductSKU() {
        if (product_sku.isVisible()) {
            return product_sku.textContent().trim();
        }
        return "";
    }

    /**
     * Gets the product brand if available
     * @return product brand or empty string
     */
    public String getProductBrand() {
        if (product_brand.isVisible()) {
            return product_brand.textContent().trim();
        }
        return "";
    }

    /**
     * Checks if the product is available/in stock
     * @return true if product is available
     */
    public boolean isProductAvailable() {
        if (product_availability.isVisible()) {
            String availability = product_availability.textContent().toLowerCase();
            return availability.contains("in stock") || availability.contains("available");
        }
        // If no availability info, assume available if add to cart button is visible
        return add_to_cart_button.isVisible() && add_to_cart_button.isEnabled();
    }

    /**
     * Waits for the product detail page to load completely
     */
    public void waitForPageToLoad() {
        // Wait for main elements to be visible
        product_title.waitFor();
        product_price.waitFor();
        add_to_cart_button.waitFor();

        // Wait for images to load
        if (product_image.isVisible()) {
            page.waitForLoadState();
        }
    }

    /**
     * Verifies the page URL contains product identifier
     * @param productId - expected product ID in URL
     * @return true if URL contains the product ID
     */
    public boolean isOnProductDetailPage(String productId) {
        String currentUrl = page.url();
        return currentUrl.contains("/product") &&
                (productId == null || currentUrl.contains(productId));
    }

    /**
     * Goes back to products listing (if back button exists)
     */
    public void goBackToProducts() {
        if (back_to_products.isVisible()) {
            back_to_products.click();
        } else {
            // Fallback: use browser back
            page.goBack();
        }
    }
}