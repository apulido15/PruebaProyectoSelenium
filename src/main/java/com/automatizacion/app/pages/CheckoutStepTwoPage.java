package com.automatizacion.app.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutStepTwoPage extends BasePage {

    private final By finishButton = By.id("finish");
    private final By completeHeader = By.className("complete-header");

    public CheckoutStepTwoPage(WebDriver driver) {
        super(driver);
    }

    public void finishOrder() {
        click(finishButton);
    }

    // Polimorfismo (Sobrecarga de Métodos): Dos formas de validar el éxito de la compra
    public boolean isPurchaseComplete() {
        return getText(completeHeader).equalsIgnoreCase("Thank you for your order!");
    }

    public boolean isPurchaseComplete(String expectedMessage) {
        return getText(completeHeader).equalsIgnoreCase(expectedMessage);
    }
}