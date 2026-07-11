package com.automatizacion.app.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class InventoryPage extends BasePage {

    private final By addToCartSauceLabsBackpack = By.id("add-to-cart-sauce-labs-backpack");
    private final By addToCartSauceLabsBikeLight = By.id("add-to-cart-sauce-labs-bike-light");
    private final By shoppingCartLink = By.className("shopping_cart_link");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public void addProductsToCart() {
        click(addToCartSauceLabsBackpack);
        click(addToCartSauceLabsBikeLight);
    }

    public void searchAddProductToCart(String itemName) {
        List<WebElement> names = driver.findElements(By.cssSelector(".inventory_item_name"));
        List<WebElement> buttons = driver.findElements(By.cssSelector(".btn.btn_primary.btn_small.btn_inventory"));

        for(int i = 0; i < names.size(); i++) {
            if(names.get(i).getText().equals(itemName)) {
                buttons.get(i).click();
            }
        }
    }

    public void goToCart() {
        click(shoppingCartLink);
    }
}