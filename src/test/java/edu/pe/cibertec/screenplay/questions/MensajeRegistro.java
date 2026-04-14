package edu.pe.cibertec.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

import edu.pe.cibertec.screenplay.ui.RegistroPage;

public class MensajeRegistro{

    public static Question<String> esVisible(){
        return actor -> Text.of(RegistroPage.MESSAGE_SUCCESS).answeredBy(actor);
    }

}