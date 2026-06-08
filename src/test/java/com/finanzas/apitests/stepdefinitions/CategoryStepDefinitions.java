package com.finanzas.apitests.stepdefinitions;

import com.finanzas.apitests.builders.CategoryBuilder;
import com.finanzas.apitests.models.CategoryRequest;
import com.finanzas.apitests.questions.ResponseField;
import com.finanzas.apitests.questions.ResponseList;
import com.finanzas.apitests.support.SessionKeys;
import com.finanzas.apitests.tasks.CreateCategory;
import com.finanzas.apitests.tasks.DeleteCategory;
import com.finanzas.apitests.tasks.GetCategoryById;
import com.finanzas.apitests.tasks.ListCategories;
import com.finanzas.apitests.tasks.UpdateCategory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.emptyOrNullString;

/**
 * Step definitions for the Category management feature.
 */
public class CategoryStepDefinitions {

    @When("she creates a category named {string}")
    public void sheCreatesACategoryNamed(String name) {
        theActorInTheSpotlight().attemptsTo(
                CreateCategory.withDetails(CategoryBuilder.aCategory().withNameBasedOn(name).build()));
    }

    @Given("she has created a category named {string}")
    public void sheHasCreatedACategoryNamed(String name) {
        theActorInTheSpotlight().attemptsTo(
                CreateCategory.withDetails(CategoryBuilder.aCategory().withNameBasedOn(name).build()));
    }

    @When("she requests that category by its id")
    public void sheRequestsThatCategoryByItsId() {
        theActorInTheSpotlight().attemptsTo(GetCategoryById.theRememberedOne());
    }

    @When("she lists her categories")
    public void sheListsHerCategories() {
        theActorInTheSpotlight().attemptsTo(ListCategories.all());
    }

    @When("she updates that category to {string}")
    public void sheUpdatesThatCategoryTo(String newName) {
        theActorInTheSpotlight().attemptsTo(UpdateCategory.toNameBasedOn(newName));
    }

    @When("she deletes that category")
    public void sheDeletesThatCategory() {
        theActorInTheSpotlight().attemptsTo(DeleteCategory.theRememberedOne());
    }

    @When("she requests a category with id {string}")
    public void sheRequestsACategoryWithId(String id) {
        theActorInTheSpotlight().attemptsTo(GetCategoryById.withId(id));
    }

    @When("she tries to create a category with a blank name")
    public void sheTriesToCreateACategoryWithABlankName() {
        theActorInTheSpotlight().attemptsTo(CreateCategory.withDetails(new CategoryRequest("")));
    }

    @And("the response contains the created category data")
    public void theResponseContainsTheCreatedCategoryData() {
        String expectedName = theActorInTheSpotlight().recall(SessionKeys.CREATED_CATEGORY_NAME);
        theActorInTheSpotlight().should(
                seeThat("the category id", ResponseField.at("id"), not(emptyOrNullString())),
                seeThat("the category name", ResponseField.at("nombre"), equalTo(expectedName)));
    }

    @And("the returned category matches the created one")
    public void theReturnedCategoryMatchesTheCreatedOne() {
        String expectedId = theActorInTheSpotlight().recall(SessionKeys.CREATED_CATEGORY_ID);
        String expectedName = theActorInTheSpotlight().recall(SessionKeys.CREATED_CATEGORY_NAME);
        theActorInTheSpotlight().should(
                seeThat("the category id", ResponseField.at("id"), equalTo(expectedId)),
                seeThat("the category name", ResponseField.at("nombre"), equalTo(expectedName)));
    }

    @And("the category list contains the created category")
    public void theCategoryListContainsTheCreatedCategory() {
        String expectedName = theActorInTheSpotlight().recall(SessionKeys.CREATED_CATEGORY_NAME);
        theActorInTheSpotlight().should(
                seeThat("the category names", ResponseList.at("nombre"), hasItem(expectedName)));
    }

    @And("the response reflects the updated name")
    public void theResponseReflectsTheUpdatedName() {
        String expectedName = theActorInTheSpotlight().recall(SessionKeys.CREATED_CATEGORY_NAME);
        theActorInTheSpotlight().should(
                seeThat("the category name", ResponseField.at("nombre"), equalTo(expectedName)));
    }
}
