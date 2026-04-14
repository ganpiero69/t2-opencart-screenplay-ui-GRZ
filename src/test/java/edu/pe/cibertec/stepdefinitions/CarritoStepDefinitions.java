package edu.pe.cibertec.stepdefinitions;

import edu.pe.cibertec.screenplay.questions.ContadorDelCarrito;
import edu.pe.cibertec.screenplay.tasks.AgregarAlCarrito;
import edu.pe.cibertec.screenplay.tasks.BuscarProducto;
import edu.pe.cibertec.screenplay.ui.CarritoPage;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.questions.Text;
import org.openqa.selenium.WebDriver;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.*;

public class CarritoStepDefinitions {

    @Managed
    private WebDriver browser;
    private Actor luiz;

    @Before
    public void setUp() {
        luiz = Actor.named("Luiz").whoCan(BrowseTheWeb.with(browser));
    }

    @When("the user adds the product {string} to the cart")
    public void addProductToCart(String product) {
        luiz.attemptsTo(
                BuscarProducto.con(product),
                AgregarAlCarrito.elProducto(product)
        );
    }

    @Then("the cart should show {string}")
    public void verifyCartCount(String expectedCount) {
        luiz.should(seeThat(ContadorDelCarrito.valorTotal(), containsString(expectedCount)));
    }

    @And("navigates to the cart")
    public void navigateToCart() {
        luiz.attemptsTo(
                Click.on(CarritoPage.BUTTON_CART_HEADER),
                Click.on(CarritoPage.LINK_VIEW_CART)
        );
    }

    @Then("the user should see the product {string} in the cart list")
    public void verifyProductInList(String product) {
        luiz.should(
                seeThat(actor -> Text.ofEach(CarritoPage.NAME_PRODUCTS_IN_CART).answeredBy(actor),
                        hasItem(equalTo(product)))
        );
    }
}