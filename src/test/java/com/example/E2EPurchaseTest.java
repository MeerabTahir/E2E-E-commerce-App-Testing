package com.example;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.playwright.*;
import org.junit.jupiter.api.*;
import pages.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Iterator;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class E2EPurchaseTest {
    private Playwright playwright;
    private Browser browser;

    @BeforeAll
    void setup() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
    }

    @AfterAll
    void tearDown() {
        browser.close();
        playwright.close();
    }

    static Iterable<JsonNode> loadTestData() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(new File("src/test/resources/testdata.json"));
        return root::elements;
    }

    @ParameterizedTest
    @MethodSource("loadTestData")
    void testPurchaseFlow(JsonNode data) {
        BrowserContext context = browser.newContext(new Browser.NewContextOptions()
                .setRecordVideoDir(Paths.get("test-output/videos")));
        Page page = context.newPage();

        HomePage home = new HomePage(page);
        ProductPage product = new ProductPage(page);
        CartPage cart = new CartPage(page);
        CheckoutPage checkout = new CheckoutPage(page);
        ConfirmationPage confirmation = new ConfirmationPage(page);

        String baseUrl = data.get("baseUrl").asText();
        String productName = data.get("productName").asText();
        String email = data.get("user").get("email").asText()
                .replace("${timestamp}", String.valueOf(System.currentTimeMillis()));
        String password = data.get("user").get("password").asText();

        // Open site & register
        home.open(baseUrl);
        home.goToRegister();
        page.check("#gender-male");
        page.fill("#FirstName", data.get("user").get("firstName").asText());
        page.fill("#LastName", data.get("user").get("lastName").asText());
        page.fill("#Email", email);
        page.fill("#Password", password);
        page.fill("#ConfirmPassword", password);
        page.click("#register-button");

        page.click("a:has-text('Log out')");
        home.login(email, password);

        // Product
        home.goToComputersNotebooks();
        product.openProduct(productName);
        String pdpName = product.getProductTitle();
        String pdpPrice = product.getProductPrice();
        product.addToCart();

        assertEquals(1, cart.getCartQuantityBadge());
        cart.openCart();
        assertTrue(cart.getCartProductName().contains(pdpName));
        assertEquals(pdpPrice, cart.getCartProductPrice());

        double subtotal = cart.getSubtotal();
        double priceNumeric = Double.parseDouble(pdpPrice.replaceAll("[^0-9.]", ""));
        assertEquals(priceNumeric, subtotal, 0.01);

        // Checkout
        cart.proceedToCheckout();
        JsonNode billing = data.get("billing");
        checkout.fillBillingAddress(
                billing.get("firstName").asText(),
                billing.get("lastName").asText(),
                email,
                billing.get("country").asText(),
                billing.get("city").asText(),
                billing.get("address").asText(),
                billing.get("zip").asText(),
                billing.get("phone").asText()
        );
        checkout.selectShippingMethod();
        checkout.selectPaymentMethod();
        JsonNode card = data.get("card");
        checkout.enterPaymentInfo(
                card.get("holder").asText(),
                card.get("number").asText(),
                card.get("expMonth").asText(),
                card.get("expYear").asText(),
                card.get("cvv").asText()
        );
        checkout.confirmOrder();

        // Confirmations
        assertTrue(confirmation.getThankYouText().contains("Thank you"));
        assertTrue(confirmation.getOrderNumber().matches("\\d+"));
        assertTrue(confirmation.getBillingAddressDisplayed().contains(billing.get("city").asText()));

        context.close();
    }
}
