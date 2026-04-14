package edu.pe.cibertec.screenplay.questions.login;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Value;

import edu.pe.cibertec.screenplay.ui.LoginPage;

public class NombreUsuarioLogin {
    public static Question<String> esVisible(){
        return actor -> Value.of(LoginPage.INPUT_USERNAME).answeredBy(actor);
    }
}
