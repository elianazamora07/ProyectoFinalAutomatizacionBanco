package is.serenity.demo.ui;

import net.serenitybdd.screenplay.targets.Target;

public class NewOrderUI {

    public static final Target CUSTOMER_DROPDOWN = Target.the("customer dropdown")
            .locatedBy("//span[@id='select2-chosen-8']");

    public static final Target CUSTOMER_SEARCH = Target.the("customer search input")
            .locatedBy("//input[@id='s2id_autogen8_search']");

    public static final Target CUSTOMER_OPTION = Target.the("customer option")
            .locatedBy("//div[contains(@id,'select2-result-label') and contains(.,'Alfreds Futterkiste')]");

    public static final Target EMPLOYEE_DROPDOWN = Target.the("employee dropdown")
            .locatedBy("//span[@id='select2-chosen-9']");         // aqui quede

    public static final Target EMPLOYEE_SEARCH = Target.the("employee search input")
            .locatedBy("//input[@id='s2id_autogen9_search']");

    public static final Target EMPLOYEE_OPTION = Target.the("employee option")
            .locatedBy("//div[contains(@id,'select2-result-label') and contains(.,'Laura Callahan')]");

    public static final Target ORDER_DATE_INPUT = Target.the("order date input")
            .locatedBy("//input[@id='Serenity_Demo_Northwind_OrderDialog19_OrderDate']");

    public static final Target DATE_PICKER_ICON = Target.the("date picker button")
            .locatedBy("//div[contains(@class,'OrderDate')]//button[contains(@class,'ui-datepicker-trigger')]");

    public static final Target TODAY_DATE = Target.the("botón hoy del datepicker")
            .locatedBy("//div[contains(@class,'flatpickr-calendar') and contains(@class,'open')] \n" +
                    "//span[contains(@class,'flatpickr-day') and contains(@class,'today')]");

    public static final Target ADD_DETAIL_BUTTON = Target.the("botón de nuevo detalle de pedido")
            .locatedBy("//div[contains(@id,'OrderDialog') and contains(@id,'DetailList')]//div[@data-action='add']");
    public static final Target SAVE_ORDER_BTN = Target.the("botón de guardar detalle de pedido")
            .locatedBy("//div[contains(@id,'OrderDialog') and contains(@id,'Toolbar')]//div[@data-action='save-and-close']");

    public static final Target FIRST_ORDER_ID = Target.the("recent order id")
            .locatedBy("//div[contains(@class,'slick-row')][1]//div[contains(@class,'slick-cell')][1]");
}
