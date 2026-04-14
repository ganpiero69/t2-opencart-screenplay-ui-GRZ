package edu.pe.cibertec.screenplay.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;

import edu.pe.cibertec.screenplay.ui.RegistroPage;

public class RegistrarseComo implements Task {

    private final String nombre;
    private final String apellido;
    private final String email;
    private final String telefono;
    private final String password;

    public RegistrarseComo(String nombre, String apellido, String email, String telefono, String password) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.telefono = telefono;
        this.password = password;
    }

    public static Performable conDatos(String nombre, String apellido, String email, String telefono, String password) {
        return Task.where("{0} registra usuario con nombre completo '" + nombre + " " + apellido + "'", new RegistrarseComo(nombre, apellido, email, telefono, password));
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(nombre).into(RegistroPage.INPUT_FIRSTNAME),
                Enter.theValue(apellido).into(RegistroPage.INPUT_LASTNAME),
                Enter.theValue(email).into(RegistroPage.INPUT_EMAIL),
                Enter.theValue(telefono).into(RegistroPage.INPUT_TELEPHONE),
                Enter.theValue(password).into(RegistroPage.INPUT_PASSWORD),
                Enter.theValue(password).into(RegistroPage.INPUT_CONFIRM_PASSWORD)
        );
    }
}
