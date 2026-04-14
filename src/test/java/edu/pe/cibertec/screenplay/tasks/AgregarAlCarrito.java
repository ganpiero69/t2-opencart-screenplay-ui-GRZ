package edu.pe.cibertec.screenplay.tasks;

import edu.pe.cibertec.screenplay.ui.CarritoPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AgregarAlCarrito implements Task {

    private final String nombreProducto;

    public AgregarAlCarrito(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public static AgregarAlCarrito elProducto(String nombreProducto) {
        return Tasks.instrumented(AgregarAlCarrito.class, nombreProducto);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Scroll.to(CarritoPage.BUTTON_ADD_TO_CART.of(nombreProducto)),
                Click.on(CarritoPage.BUTTON_ADD_TO_CART.of(nombreProducto)),
                WaitUntil.the(CarritoPage.BUTTON_CART_HEADER, isVisible())
        );
    }
}