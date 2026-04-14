package edu.pe.cibertec.screenplay.tasks;

import edu.pe.cibertec.screenplay.ui.BusquedaPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;
import org.openqa.selenium.Keys;

public class BuscarProducto implements Task {

    private final String producto;

    public BuscarProducto(String producto) {
        this.producto = producto;
    }

    public static Performable con(String producto){
        return Task.where("{0} busco productos '"+ producto + "'", new BuscarProducto(producto));
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(producto + Keys.ENTER).into(BusquedaPage.INPUT_SEARCH)
        );
    }
}
