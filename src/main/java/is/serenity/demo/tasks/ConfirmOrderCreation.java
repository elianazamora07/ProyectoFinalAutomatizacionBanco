package is.serenity.demo.tasks;

import is.serenity.demo.interactions.TapOnElement;
import is.serenity.demo.ui.NewOrderUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class ConfirmOrderCreation implements Task {

    public static ConfirmOrderCreation andStoreId() {
        return Tasks.instrumented(ConfirmOrderCreation.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                TapOnElement.on(NewOrderUI.SAVE_ORDER_BTN),

                WaitUntil.the(NewOrderUI.FIRST_ORDER_ID, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(8).seconds()
        );

        String generatedId = Text.of(NewOrderUI.FIRST_ORDER_ID).answeredBy(actor).trim();
        actor.remember("orderId", generatedId);
    }
}
