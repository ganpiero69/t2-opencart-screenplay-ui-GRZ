package edu.pe.cibertec.screenplay.questions.login;

import edu.pe.cibertec.screenplay.ui.LoginPage;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class MensajeErrorLogin {
    public static Question<String> esVisible(){
        return actor -> Text.of(LoginPage.MESSAGE_ERROR).answeredBy(actor);
    }
}
