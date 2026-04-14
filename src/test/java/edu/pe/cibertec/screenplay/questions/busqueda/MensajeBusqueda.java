package edu.pe.cibertec.screenplay.questions.busqueda;

import edu.pe.cibertec.screenplay.ui.BusquedaPage;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class MensajeBusqueda {
    public static Question<String> deNoCoincidencia(){
        return actor -> Text.of(BusquedaPage.MESSAGE_BUSQUEDA).answeredBy(actor);
    }
}
