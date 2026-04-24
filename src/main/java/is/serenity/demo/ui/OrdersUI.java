package is.serenity.demo.ui;

import net.serenitybdd.screenplay.targets.Target;


public class OrdersUI {

    public static final Target CREATE_ORDER_BUTTON = Target.the("botón de nueva orden")
            .locatedBy("//div[@class='tool-button add-button icon-tool-button']");

    public static final Target RECENT_ORDER_ID = Target.the("registro más reciente de la tabla de pedidos")
            .locatedBy("//div[@data-row='0']//a[@data-item-type='Demo.Northwind.Order']");
    public static final Target FIRST_ROW_CUSTOMER = Target.the("cliente del registro más reciente")
            .locatedBy("//div[@data-row='0']//div[contains(@class,'l2')]//a");
    public static final Target FIRST_ROW_DATE = Target.the("fecha del registro más reciente")
            .locatedBy("//div[@data-row='0']//div[contains(@class,'l3')]//a");
    public static final Target FIRST_ROW_EMPLOYEE = Target.the("empleado del registro más reciente")
            .locatedBy("//div[contains(@class,'sg-main')]//div[@data-row='0']//div[.//i]");
}
