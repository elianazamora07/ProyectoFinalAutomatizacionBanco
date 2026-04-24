package is.serenity.demo.questions;

import is.serenity.demo.ui.LoginUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class ErrorMessage implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        return LoginUI.LOGIN_ERROR_MESSAGE.resolveFor(actor).isCurrentlyVisible();
    }

    public static ErrorMessage onScreen() {
        return new ErrorMessage();
    }
}