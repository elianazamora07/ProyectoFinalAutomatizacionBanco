package is.serenity.demo.questions;

import is.serenity.demo.ui.HomePageUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class DashboardDisplayed implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        return HomePageUI.MAIN_DASHBOARD_PANEL.resolveFor(actor).isCurrentlyVisible();
    }

    public static DashboardDisplayed now() {
        return new DashboardDisplayed();
    }
}