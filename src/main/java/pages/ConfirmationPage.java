package pages;

import com.microsoft.playwright.Page;

public class ConfirmationPage extends BasePage {
    public ConfirmationPage(Page page) { super(page); }

    public String getThankYouText() {
        return page.locator("div.title").textContent().trim();
    }

    public String getOrderNumber() {
        String txt = page.locator("div.order-number").textContent().trim();
        return txt.replaceAll("[^0-9]", "");
    }

    public String getBillingAddressDisplayed() {
        return page.locator("div.order-data .billing-info").textContent().trim();
    }
}
