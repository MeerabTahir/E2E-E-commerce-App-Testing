package pages;

import com.microsoft.playwright.Page;

public class CartPage extends BasePage {
    public CartPage(Page page) { super(page); }

    public void openCart() {
        page.locator("a:has-text('Shopping cart')").click();
    }

    public int getCartQuantityBadge() {
        String badge = page.locator("span.cart-qty").textContent().trim(); // e.g., "(1)"
        return Integer.parseInt(badge.replaceAll("[^0-9]", ""));
    }

    public String getCartProductName() {
        return page.locator("table.cart .product a").first().textContent().trim();
    }

    public String getCartProductPrice() {
        return page.locator("table.cart .unit-price").first().textContent().trim();
    }

    public double getSubtotal() {
        String text = page.locator("table.cart .product-subtotal").first().textContent().trim();
        return parsePrice(text);
    }

    private double parsePrice(String p) {
        String cleaned = p.replaceAll("[^0-9.,]", "").replace(",", "");
        return Double.parseDouble(cleaned);
    }

    public void proceedToCheckout() {
        page.check("input#termsofservice");
        page.click("button#checkout");
    }
}
