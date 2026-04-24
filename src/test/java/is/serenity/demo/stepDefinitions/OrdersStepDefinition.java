package is.serenity.demo.stepDefinitions;


import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import is.serenity.demo.questions.OrderValidation;
import is.serenity.demo.tasks.*;
import net.serenitybdd.screenplay.GivenWhenThen;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class OrdersStepDefinition {


    @When("the user navigates to the {string} section in the {string} module")
    public void theUserNavigatesToTheSectionInTheModule(String section, String module) {
        theActorInTheSpotlight().attemptsTo(
                OpenOrdersSection.goTo(module, section)
        );
    }

    @When("creates a new order with the following main information:")
    public void createsANewOrderWithTheFollowingMainInformation(DataTable orderInfo) {
        theActorInTheSpotlight().attemptsTo(
                RegisterNewOrder.from(orderInfo)
        );
    }

    @When("adds the following product to the order details:")
    public void addsTheFollowingProductToTheOrderDetails(DataTable productInfo) {
        theActorInTheSpotlight().attemptsTo(
                IncludeItemInOrderTask.using(productInfo)
        );
    }

    @When("saves the order record")
    public void savesTheOrderRecord() {
        theActorInTheSpotlight().attemptsTo(
                ConfirmOrderCreation.andStoreId()
        );
    }

    @Then("the system shall display that the order was successfully created")
    public void theSystemShallDisplayThatTheOrderWasSuccessfullyCreated() {
        theActorInTheSpotlight().should(
                GivenWhenThen.seeThat(OrderValidation.isSuccessful())
        );
    }
}
