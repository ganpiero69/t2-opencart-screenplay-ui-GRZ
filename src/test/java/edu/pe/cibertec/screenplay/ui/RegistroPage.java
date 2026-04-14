package edu.pe.cibertec.screenplay.ui;

import org.openqa.selenium.By;
import net.serenitybdd.screenplay.targets.Target;

public class RegistroPage {

    public static final String URL = "https://naveenautomationlabs.com/opencart/index.php?route=account/register";

    public static final Target INPUT_FIRSTNAME = Target.the("input first name").located(By.id("input-firstname"));

    public static final Target INPUT_LASTNAME = Target.the("input last name").located(By.id("input-lastname"));

    public static final Target INPUT_EMAIL = Target.the("input email").located(By.id("input-email"));

    public static final Target INPUT_TELEPHONE = Target.the("input telephone").located(By.id("input-telephone"));

    public static final Target INPUT_PASSWORD = Target.the("input password").located(By.id("input-password"));

    public static final Target INPUT_CONFIRM_PASSWORD = Target.the("input confirm").located(By.id("input-confirm"));

    public static final Target CHECKBOX_PRIVACY = Target.the("privacy policy").located(By.name("agree"));

    public static final Target BUTTON_CONTINUE = Target.the("continue button").located(By.cssSelector("input[type='submit']"));

    public static final Target MESSAGE_SUCCESS = Target.the("success message").located(By.cssSelector("#content h1"));
}
