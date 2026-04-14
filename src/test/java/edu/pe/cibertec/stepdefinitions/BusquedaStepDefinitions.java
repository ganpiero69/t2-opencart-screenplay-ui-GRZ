package edu.pe.cibertec.stepdefinitions;

import edu.pe.cibertec.screenplay.questions.busqueda.MensajeBusqueda;
import edu.pe.cibertec.screenplay.questions.busqueda.ResultadosDeBusqueda;
import edu.pe.cibertec.screenplay.tasks.BuscarProducto;
import edu.pe.cibertec.screenplay.ui.BusquedaPage;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Open;
import org.openqa.selenium.WebDriver;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.*;

public class BusquedaStepDefinitions {

    @Managed
    private WebDriver browser;

    private Actor luiz;

    @Before
    public void setUp(){
        luiz = Actor.named("luiz").whoCan(BrowseTheWeb.with(browser));
    }

    @Given("the user is on the OpenCart home page")
    public void the_user_is_on_the_OpenCart_home_page(){
        luiz.attemptsTo(
                Open.url(BusquedaPage.URL)
        );
    }

    @When("the user searches for the product {string}")
    public void the_user_searches_for_the_product(String name){
        luiz.attemptsTo(
                BuscarProducto.con(name)
        );
    }

    @Then("the user should see at least one result with the name {string}")
    public void the_user_should_see_at_least_one_result_with_the_name(String productName){
        luiz.should(
                seeThat(ResultadosDeBusqueda.nombres(), hasItem(containsString(productName)))
        );
    }

    @Then("the user should see the message {string}")
    public void the_user_should_see_the_message(String message){
        luiz.should(
                seeThat(MensajeBusqueda.deNoCoincidencia(), equalTo(message))
        );

    }

}
