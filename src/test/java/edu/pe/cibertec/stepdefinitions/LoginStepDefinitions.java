package edu.pe.cibertec.stepdefinitions;

import edu.pe.cibertec.screenplay.questions.login.MensajeErrorLogin;
import edu.pe.cibertec.screenplay.questions.login.NombreUsuarioLogin;
import edu.pe.cibertec.screenplay.tasks.IniciarSesionComo;
import edu.pe.cibertec.screenplay.ui.LoginPage;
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

public class LoginStepDefinitions {

    @Managed
    private WebDriver browser;

    private Actor luiz;

    @Before
    public void setUp(){
        luiz = Actor.named("luiz").whoCan(BrowseTheWeb.with(browser));
    }

    @Given("the user navigates to the login page")
    public void the_user_navigates_to_the_login_page(){
        browser.manage().deleteAllCookies();
        luiz.attemptsTo(
                Open.url(LoginPage.URL)
        );
    }

    @When("the user enters email {string} and password {string}")
    public void the_user_enters_email_and_password(String email, String password){
        luiz.attemptsTo(
                IniciarSesionComo.conCredenciales(email, password)
        );
    }

    @And("clicks on the login button")
    public void clicks_on_the_login_button(){
        luiz.attemptsTo(
                Click.on(LoginPage.BUTTON_LOGIN)
        );
    }

    @Then("the user should see the name {string} in the page header")
    public void the_user_should_see_the_name_in_the_page_header(String name){
        luiz.attemptsTo(
                Click.on(LoginPage.LINK_EDIT_ACCOUNT)
        );

        luiz.should(
                seeThat(NombreUsuarioLogin.esVisible(), equalTo(name))
        );
    }

    @Then("the user should see the error message {string}")
    public void the_user_should_see_the_error_message(String message){
       luiz.should(
               seeThat(MensajeErrorLogin.esVisible(), equalTo(message))
       );
    }

}