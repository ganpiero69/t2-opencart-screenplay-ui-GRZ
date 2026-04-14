package edu.pe.cibertec.screenplay.questions.busqueda;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import edu.pe.cibertec.screenplay.ui.BusquedaPage;
import java.util.Collection;

public class ResultadosDeBusqueda {
    public static Question<Collection<String>> nombres() {
        return actor -> Text.ofEach(BusquedaPage.RESULTS_PRODUCT_NAMES).answeredBy(actor);
    }
}
