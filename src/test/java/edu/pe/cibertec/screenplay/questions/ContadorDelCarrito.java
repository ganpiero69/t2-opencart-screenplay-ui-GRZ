package edu.pe.cibertec.screenplay.questions;

import edu.pe.cibertec.screenplay.ui.CarritoPage;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class ContadorDelCarrito {
    public static Question<String> valorTotal() {
        return actor -> Text.of(CarritoPage.BUTTON_CART_HEADER).answeredBy(actor);
    }
}