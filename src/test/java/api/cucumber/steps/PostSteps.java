package api.cucumber.steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class PostSteps {
    @Given("User should be logged in and should be present on his wall")
    public void userShouldBeLoggedInAndShouldBePresentOnHisWall() {
  System.out.println("User should be logged in and should be present on his wall of china");
    }

    @When("I type the message in the text box")
    public void iTypeTheMessageInTheTextBox() {
    }

    @And("Click on post button")
    public void clickOnPostButton() {
    }

    @Then("the message should get posted")
    public void theMessageShouldGetPosted() {
    }
}
