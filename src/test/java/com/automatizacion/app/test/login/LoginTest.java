package com.automatizacion.app.test.login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

public class LoginTest {

    public WebDriver driver;

    public int edad;
    private String nombre;


    @BeforeMethod
    public void configuracionDriver() {

        ChromeOptions options = new ChromeOptions();

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);

        prefs.put("profile.default_content_setting_values.notifications", 2);

        options.setExperimentalOption("prefs", prefs);

        options.addArguments("--disable-save-password-bubble");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-infobars");
        options.addArguments("--start-maximized");

        driver = new ChromeDriver(options);
        driver.get("https://www.saucedemo.com/");
        Logger.getAnonymousLogger().info("Se configuró el driver");
    }

    @Test
    public void loginExitoso() throws InterruptedException {
        WebElement element;
        element = driver.findElement(By.name("user-name"));
        element.sendKeys("standard_user");

        element = driver.findElement(By.id("password"));
        element.sendKeys("secret_sauce");

        element = driver.findElement(By.id("login-button"));
        element.click();

        Thread.sleep(3000);

        List<WebElement> names = driver.findElements(By.cssSelector(".inventory_item_name"));
        List<WebElement> buttons = driver.findElements(By.cssSelector(".btn.btn_primary.btn_small.btn_inventory"));

        String itemName = "Sauce Labs Shooes";

        for(int i = 0; i < names.size(); i++) {
            if(names.get(i).getText().equals(itemName)) {
                buttons.get(i).click();
            }
        }

        Thread.sleep(3000);
        Logger.getAnonymousLogger().info("Login exitoso");
    }

    @AfterMethod
    public void cerrarNavegador() {
        if (driver != null)
            driver.quit();
        Logger.getAnonymousLogger().info("Se cerró el navegador");
    }
}
