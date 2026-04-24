package is.serenity.demo.ui;

import net.serenitybdd.screenplay.targets.Target;

public class OrderDetailUI {

    public static final Target PRODUCT_DROPDOWN = Target.the("product dropdown")
            .locatedBy("//div[@id='s2id_Serenity_Demo_Northwind_OrderDetailDialog38_ProductID']");

    public static final Target PRODUCT_SEARCH_INPUT = Target.the("product search input")
            .locatedBy("//div[@id='select2-drop']//input[contains(@class,'select2-input')]");

    public static final Target PRODUCT_OPTION = Target.the("product option")
            .locatedBy("//div[@id='select2-drop']//div[contains(@class,'select2-result-label') and contains(.,'Chai')]");

    public static final Target PRICE_INPUT = Target.the("unit price input")
            .locatedBy("//input[@name='UnitPrice']");

    public static final Target QUANTITY_INPUT = Target.the("quantity input")
            .locatedBy("//input[@name='Quantity']");

    public static final Target SAVE_DETAIL_BTN = Target.the("save order detail")
            .locatedBy("//div[contains(@id,'OrderDetailDialog') and contains(@id,'Toolbar')]//div[@data-action='save-and-close']");
}

