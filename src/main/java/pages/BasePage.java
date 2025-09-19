package pages;

import com.microsoft.playwright.Page;

public class BasePage {
    protected final Page page;

    public BasePage(Page page) {
        this.page = page;
    }

    public String getText(String selector) {
        return page.locator(selector).textContent().trim();
    }

    public void click(String selector) {
        page.locator(selector).click();
    }
}
