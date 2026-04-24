package is.serenity.demo.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginUI {
    public static final Target USERNAME_FIELD =
            Target.the("input username")
                    .located(By.cssSelector("input[id$='Username']"));

    public static final Target PASSWORD_FIELD =
            Target.the("input password")
                    .located(By.cssSelector("input[type='password']"));

    public static final Target SIGNIN_BUTTON =
            Target.the("login button")
                    .located(By.cssSelector("button[id$='LoginButton']"));

    public static final Target LOGIN_ERROR_MESSAGE =
            Target.the("login error toast")
                    .located(By.cssSelector("#toast-container"));
}
