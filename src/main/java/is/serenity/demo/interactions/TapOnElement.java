package is.serenity.demo.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.targets.Target;

public class TapOnElement implements Interaction {

    private final Target element;

    public TapOnElement(Target element) {
        this.element = element;
    }

    public static TapOnElement on(Target element) {
        return Tasks.instrumented(TapOnElement.class, element);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        element.resolveFor(actor).click();
    }
}