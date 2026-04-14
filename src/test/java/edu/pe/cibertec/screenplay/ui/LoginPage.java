package edu.pe.cibertec.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginPage {

    public static final String URL = "https://naveenautomationlabs.com/opencart/index.php?route=account/login";

    public static final Target INPUT_EMAIL = Target.the("input email").located(By.id("input-email"));

    public static final Target INPUT_PASSWORD= Target.the("input password").located(By.id("input-password"));

    public static final Target BUTTON_LOGIN = Target.the("button login").located(By.cssSelector("input[type='submit']"));

    public static final Target LINK_EDIT_ACCOUNT = Target.the("link edit account").located(By.cssSelector("a[href*='route=account/edit']"));

    public static final Target INPUT_USERNAME = Target.the("input username").located(By.id("input-firstname"));

    public static final Target MESSAGE_ERROR = Target.the("message error of credentials").located(By.cssSelector(".alert-danger"));
}
