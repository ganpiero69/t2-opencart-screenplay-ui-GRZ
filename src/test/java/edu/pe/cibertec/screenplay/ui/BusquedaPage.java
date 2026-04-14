package edu.pe.cibertec.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class BusquedaPage {
    public static final String URL = "https://naveenautomationlabs.com/opencart/";

    public static final Target INPUT_SEARCH = Target.the("input search").located(By.name("search"));

    public static final Target RESULTS_PRODUCT_NAMES = Target.the("resultado de busqueda de los productos").locatedBy(".caption h4 a");

    public static final Target MESSAGE_BUSQUEDA = Target.the("mensaje de búsqueda sin coincidencias").located(By.xpath("//*[@id='content']/p[2]"));
}

