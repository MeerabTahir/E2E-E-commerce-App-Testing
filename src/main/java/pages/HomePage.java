package pages;

import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.WaitForSelectorState;

public class HomePage {
    private final Page page;

    public HomePage(Page page) {
        this.page = page;
    }

    public void open(String url) {
        page.navigate(url);
    }

    public void goToRegister() {
        page.locator("a[href='/register']").click();
    }

   
    public void login(String email, String password) {
        page.locator("a[href='/login']").click();
        page.fill("#Email", email);
        page.fill("#Password", password);
        page.locator(".button-1.login-button").click();
    }

   
    public void goToComputersNotebooks() {
        openCategory("Computers");
        openSubCategory("Notebooks");
    }

    // Helper: open a category
public void openCategory(String categoryName) {
    Locator category = page.locator("ul.top-menu.notmobile li a:has-text('" + categoryName + "')").first();
    category.click(new Locator.ClickOptions().setTimeout(60000)); // wait up to 60s
}



    // Helper: open a subcategory (inside the computers menu)
    public void openSubCategory(String subCategoryName) {
        Locator subCategory = page.locator("ul.top-menu.notmobile li a")
            .filter(new Locator.FilterOptions().setHasText(subCategoryName))
            .first();
        subCategory.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        subCategory.click();
    }

}
