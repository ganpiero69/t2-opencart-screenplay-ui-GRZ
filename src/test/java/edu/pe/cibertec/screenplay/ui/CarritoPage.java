package edu.pe.cibertec.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CarritoPage {
    public static final String URL = "https://naveenautomationlabs.com/opencart/";

    public static final Target BUTTON_ADD_TO_CART = Target.the("Add product to cart button").locatedBy("//*[@id='content']/div[3]/div/div/div[2]/div[2]/button[1]");

    public static final Target BUTTON_CART_HEADER = Target.the("button of the cart in the header").located(By.id("cart-total"));

    public static final Target LINK_VIEW_CART = Target.the("link view cart").located(By.xpath("//strong[contains(.,'View Cart')]"));

    public static final Target NAME_PRODUCTS_IN_CART = Target.the("list of products in the cart").locatedBy(".table-responsive .text-left a");
}