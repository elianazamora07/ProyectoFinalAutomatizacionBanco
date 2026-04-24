package is.serenity.demo.tasks;

import io.cucumber.datatable.DataTable;
import is.serenity.demo.ui.NewOrderUI;
import is.serenity.demo.ui.OrdersUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Clear;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;

public class RegisterNewOrder implements Task {

    private final DataTable orderDataTable;

    public RegisterNewOrder(DataTable orderDataTable) {
        this.orderDataTable = orderDataTable;
    }

    public static RegisterNewOrder from(DataTable orderDataTable) {
        return Tasks.instrumented(RegisterNewOrder.class, orderDataTable);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        var orderData = new HashMap<>(orderDataTable.asMap(String.class, String.class));

        String today = LocalDate.now()
                .format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        orderData.put("Date", today);

        actor.remember("orderData", orderData);


        actor.attemptsTo(
                Click.on(OrdersUI.CREATE_ORDER_BUTTON),
                Click.on(NewOrderUI.CUSTOMER_DROPDOWN),
                Enter.theValue(orderData.get("Customer")).into(NewOrderUI.CUSTOMER_SEARCH),
                WaitUntil.the(NewOrderUI.CUSTOMER_OPTION, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
                Click.on(NewOrderUI.CUSTOMER_OPTION),

                Click.on(NewOrderUI.ORDER_DATE_INPUT),
                Clear.field(NewOrderUI.ORDER_DATE_INPUT),
                Click.on(NewOrderUI.DATE_PICKER_ICON),
                Click.on(NewOrderUI.TODAY_DATE),


                Click.on(NewOrderUI.EMPLOYEE_DROPDOWN),
                Enter.theValue(orderData.get("Employee")).into(NewOrderUI.EMPLOYEE_SEARCH),
                WaitUntil.the(NewOrderUI.EMPLOYEE_OPTION, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
                Click.on(NewOrderUI.EMPLOYEE_OPTION)
        );
    }
}
