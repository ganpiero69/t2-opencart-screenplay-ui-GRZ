package edu.pe.cibertec.stepdefinitions;

import edu.pe.cibertec.screenplay.questions.MensajeRegistro;
import edu.pe.cibertec.screenplay.tasks.RegistrarseComo;
import edu.pe.cibertec.screenplay.ui.RegistroPage;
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
import org.openqa.selenium.WebDriver;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.*;

public class RegistroStepDefinitions {

    @Managed
    private WebDriver browser;

    private Actor luiz;

    @Before
    public void setUp() {
        luiz = Actor.named("luiz").whoCan(BrowseTheWeb.with(browser));
    }

    @Given("the user navigates to the register page")
    public void the_user_navigates_to_the_register_page(){
        luiz.attemptsTo(Open.url(RegistroPage.URL));
    }

    @When("the user fills the form with first name {string}, last name {string}, email {string}, phone {string} and password {string}")
    public void the_user_fills_the_form_with_first_name_last_name_email_phone_and_password(String nombre, String apellido, String email, String telefono, String password) {
        String emailDi = email + System.currentTimeMillis(); //ingresa mas informacion para no repetir email pero considerando la base del .feature
        luiz.attemptsTo(
                RegistrarseComo.conDatos(nombre, apellido, emailDi, telefono, password)
        );
    }

    @And("accepts the privacy policy")
    public void accepts_the_privacy_policy() {
        luiz.attemptsTo(
                Click.on(RegistroPage.CHECKBOX_PRIVACY)
        );
    }

    @And("clicks on continue")
    public void click_on_Continue() {
        luiz.attemptsTo(
            Click.on(RegistroPage.BUTTON_CONTINUE)
        );
    }

    @Then("the user should see the message in register {string}")
    public void the_user_should_see_the_message_in_register(String mensajeEsperado){
        //System.out.println("URL ACTUAL: " + browser.getCurrentUrl());
        //System.out.println("TEXTO PAGINA: " + browser.getTitle());
        luiz.should(
                seeThat(MensajeRegistro.esVisible(), containsString(mensajeEsperado))
        );
    }

}


