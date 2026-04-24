package is.serenity.demo.tasks;


import io.cucumber.datatable.DataTable;
import is.serenity.demo.interactions.TapOnElement;
import is.serenity.demo.interactions.TypeIntoField;
import is.serenity.demo.ui.LoginUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class LoginTask implements Task {

    private final DataTable loginData;

    public LoginTask(DataTable loginData) {
        this.loginData = loginData;
    }

    public static LoginTask using(DataTable loginData) {
        return instrumented(LoginTask.class, loginData);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        var credentials = loginData.asMaps(String.class, String.class).get(0);

        String user = credentials.get("user");
        String password = credentials.get("password");

        actor.attemptsTo(
                TypeIntoField.withValue(user, LoginUI.USERNAME_FIELD),
                TypeIntoField.withValue(password, LoginUI.PASSWORD_FIELD),
                TapOnElement.on(LoginUI.SIGNIN_BUTTON)
        );
    }
}
