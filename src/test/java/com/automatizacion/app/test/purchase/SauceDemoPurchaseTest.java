package com.automatizacion.app.test.purchase;

import com.automatizacion.app.test.bases.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.automatizacion.app.pages.*;

public class SauceDemoPurchaseTest extends BaseTest {

    @Test
    public void testSuccessfulPurchaseFlow() {
        // Inicialización de los Page Objects
        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = new InventoryPage(driver);
        CartPage cartPage = new CartPage(driver);
        CheckoutStepOnePage stepOnePage = new CheckoutStepOnePage(driver);
        CheckoutStepTwoPage stepTwoPage = new CheckoutStepTwoPage(driver);

        // Ejecución del flujo interactivo
        loginPage.login("standard_user", "secret_sauce");

        inventoryPage.addProductsToCart();
        inventoryPage.goToCart();

        cartPage.proceedToCheckout();

        stepOnePage.fillInformation("John", "Doe", "12345");

        stepTwoPage.finishOrder();

        // Aserción aplicando polimorfismo de métodos
        String expectedSuccessMsg = "Thank you for your order!";
        Assert.assertTrue(stepTwoPage.isPurchaseComplete(expectedSuccessMsg),
                "El mensaje de confirmación de compra no es el esperado.");
    }
}