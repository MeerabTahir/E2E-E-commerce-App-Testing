package pages;

import com.microsoft.playwright.Page;

public class ProductPage extends BasePage {
    public ProductPage(Page page) { super(page); }

    public void openProduct(String productName) {
        page.locator("h2.product-title a:has-text('" + productName + "')").click();
    }

    public String getProductTitle() {
        return page.locator("div.product-name h1").textContent().trim();
    }

    public String getProductPrice() {
        return page.locator("div.product-price span.price").first().textContent().trim();
    }

    public void addToCart() {
        page.locator("button[id^='add-to-cart-button']").click();
    }
}
