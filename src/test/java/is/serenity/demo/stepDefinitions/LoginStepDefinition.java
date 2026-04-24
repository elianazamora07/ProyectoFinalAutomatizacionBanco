package is.serenity.demo.stepDefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import is.serenity.demo.questions.DashboardDisplayed;
import is.serenity.demo.tasks.LoginTask;
import is.serenity.demo.tasks.OpenBrowserTask;
import net.serenitybdd.screenplay.GivenWhenThen;

import static com.google.common.base.Predicates.equalTo;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

import is.serenity.demo.questions.ErrorMessage;


public class LoginStepDefinition {

    @Given("the user opens the browser")
    public void theUserOpensTheBrowser() {

        theActorInTheSpotlight().wasAbleTo(
                OpenBrowserTask.openBrowser()
        );
    }

    @When("the user sends the credentials")
    public void theUserSendsTheCredentials(DataTable dataTable) {

        theActorInTheSpotlight().attemptsTo(
                LoginTask.using(dataTable)
        );
    }

    @Then("the user can see the message {string}")
    public void theUserCanSeeTheMessage(String expectedMessage) {

        if (expectedMessage.equalsIgnoreCase("Dashboard visible")) {
            theActorInTheSpotlight().should(
                    GivenWhenThen.seeThat(DashboardDisplayed.now(), equalTo(true))
            );
        } else if (expectedMessage.equalsIgnoreCase("Alert")) {
            theActorInTheSpotlight().should(
                    GivenWhenThen.seeThat(ErrorMessage.onScreen(), equalTo(true))
            );
        }
    }
}
