package pages;

import com.microsoft.playwright.Page;

public class CheckoutPage extends BasePage {
    public CheckoutPage(Page page) { super(page); }

    public void fillBillingAddress(String firstName, String lastName, String email,
                                   String country, String city, String address, String zip, String phone) {
        page.fill("#BillingNewAddress_FirstName", firstName);
        page.fill("#BillingNewAddress_LastName", lastName);
        page.fill("#BillingNewAddress_Email", email);
        page.selectOption("#BillingNewAddress_CountryId", "1"); // default country
        page.fill("#BillingNewAddress_City", city);
        page.fill("#BillingNewAddress_Address1", address);
        page.fill("#BillingNewAddress_ZipPostalCode", zip);
        page.fill("#BillingNewAddress_PhoneNumber", phone);

        page.click("button[name='save']");
    }

    public void selectShippingMethod() {
        page.click("button[name='save']");
    }

    public void selectPaymentMethod() {
        page.click("button[name='save']");
    }

    public void enterPaymentInfo(String cardHolder, String cardNumber, String expMonth, String expYear, String cvv) {
        if (page.isVisible("#CardholderName")) {
            page.fill("#CardholderName", cardHolder);
            page.fill("#CardNumber", cardNumber);
            page.selectOption("#ExpireMonth", expMonth);
            page.selectOption("#ExpireYear", expYear);
            page.fill("#CardCode", cvv);
        }
        page.click("button[name='save']");
    }

    public void confirmOrder() {
        page.click("button:has-text('Confirm')");
    }
}
