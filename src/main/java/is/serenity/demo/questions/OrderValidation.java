package is.serenity.demo.questions;

import is.serenity.demo.ui.OrdersUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

import java.util.Map;


public class OrderValidation implements Question<Boolean> {

    public static OrderValidation isSuccessful() {
        return new OrderValidation();
    }

    @Override
    public Boolean answeredBy(Actor actor) {

        Map<String, String> data = actor.recall("orderData");

        String expectedCustomer = data.get("Customer");
        String expectedEmployee = data.get("Employee");
        String expectedOrderId = actor.recall("orderId");

        String actualCustomer = Text.of(OrdersUI.FIRST_ROW_CUSTOMER).answeredBy(actor);
        String actualEmployee = Text.of(OrdersUI.FIRST_ROW_EMPLOYEE).answeredBy(actor);

        boolean orderExists = OrdersUI.RECENT_ORDER_ID.of(expectedOrderId)
                .resolveFor(actor)
                .isPresent();

        return actualCustomer.contains(expectedCustomer)
                && actualEmployee.contains(expectedEmployee)
                && orderExists;
    }
}

    