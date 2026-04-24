package is.serenity.demo.tasks;

import is.serenity.demo.interactions.TapOnElement;
import is.serenity.demo.ui.HomePageUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class OpenOrdersSection implements Task {

    private final String menu;
    private final String option;

    public OpenOrdersSection(String menu, String option) {
        this.menu = menu;
        this.option = option;
    }

    public static OpenOrdersSection goTo(String menu, String option) {
        return Tasks.instrumented(OpenOrdersSection.class, menu, option);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                WaitUntil.the(HomePageUI.NORTHWIND_MODULE_LINK, WebElementStateMatchers.isClickable())
                        .forNoMoreThan(8).seconds(),
                TapOnElement.on(HomePageUI.NORTHWIND_MODULE_LINK),

                WaitUntil.the(HomePageUI.ORDERS_MENU_OPTION, WebElementStateMatchers.isClickable())
                        .forNoMoreThan(8).seconds(),
                TapOnElement.on(HomePageUI.ORDERS_MENU_OPTION)
        );
    }
}
