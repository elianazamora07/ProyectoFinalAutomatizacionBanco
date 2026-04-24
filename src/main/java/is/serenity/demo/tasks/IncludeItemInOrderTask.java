package is.serenity.demo.tasks;

import io.cucumber.datatable.DataTable;
import is.serenity.demo.interactions.TapOnElement;
import is.serenity.demo.interactions.TypeIntoField;
import is.serenity.demo.ui.NewOrderUI;
import is.serenity.demo.ui.OrderDetailUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class IncludeItemInOrderTask implements Task {

    private final DataTable itemData;

    public IncludeItemInOrderTask(DataTable itemData) {
        this.itemData = itemData;
    }

    public static IncludeItemInOrderTask using(DataTable itemData) {
        return Tasks.instrumented(IncludeItemInOrderTask.class, itemData);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        var info = itemData.asMap(String.class, String.class);

        String productName = info.get("Product");
        String quantity = info.get("Quantity");
        String price = info.get("Price");

        actor.attemptsTo(
                TapOnElement.on(NewOrderUI.ADD_DETAIL_BUTTON),
                TapOnElement.on(OrderDetailUI.PRODUCT_DROPDOWN),

                TypeIntoField.withValue(productName, OrderDetailUI.PRODUCT_SEARCH_INPUT),
                WaitUntil.the(OrderDetailUI.PRODUCT_OPTION, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(8).seconds(),
                TapOnElement.on(OrderDetailUI.PRODUCT_OPTION),

                TypeIntoField.withValue(quantity, OrderDetailUI.QUANTITY_INPUT),
                TypeIntoField.withValue(price, OrderDetailUI.PRICE_INPUT),

                TapOnElement.on(OrderDetailUI.SAVE_DETAIL_BTN)
        );
    }
}