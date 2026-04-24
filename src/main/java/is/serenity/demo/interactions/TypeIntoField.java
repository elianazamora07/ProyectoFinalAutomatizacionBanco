package is.serenity.demo.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.targets.Target;

public class TypeIntoField implements Interaction {

    private final String text;
    private final Target inputField;

    public TypeIntoField(String text, Target inputField) {
        this.text = text;
        this.inputField = inputField;
    }

    public static TypeIntoField withValue(String text, Target inputField) {
        return Tasks.instrumented(TypeIntoField.class, text, inputField);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        inputField.resolveFor(actor).clear();
        inputField.resolveFor(actor).sendKeys(text);
    }
}