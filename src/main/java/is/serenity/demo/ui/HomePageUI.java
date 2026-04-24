package is.serenity.demo.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class HomePageUI {
    public static final Target MAIN_DASHBOARD_PANEL =
            Target.the("main dashboard container")
                    .locatedBy("//div[contains(@id,'DashboardContent')]");


    public static final Target NORTHWIND_MODULE_LINK = Target.the("northwind module link")
            .located(By.xpath("//a[contains(@class,'s-sidebar-link')][.//span[normalize-space()='Northwind']]"));

    public static final Target ORDERS_MENU_OPTION = Target.the("orders menu option")
            .located(By.xpath("//a[contains(@href,'/Northwind/Order')]"));
}
