package com.shopping.steps;

import com.shopping.pages.InventoryPage;
import com.shopping.pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class MyStepdefs {


//    LoginPage loginPage;
//
//    @Steps
//    InventoryPage inventoryPage;

    @Given("I navigate to the SauceDemo website")
    public void iNavigateToTheSauceDemoWebsite() {

    }

    @When("I log in with username {string} and password {string}")
    public void iLogInWithUsernameAndPassword(String username, String password) {
        new LoginPage ().enterUserName ( username );
        new LoginPage ().enterPassword ( password );
        new LoginPage ().clickLoginButton ();
    }

    @And("I select the highest priced product on the page")
    public void iSelectTheHighestPricedProductOnThePage() {
        new InventoryPage ().addHighestPriceItemToCart ();
    }

    @Then("I add the selected product to the cart")
    public void iAddTheSelectedProductToTheCart() {
        new InventoryPage ().openCart();


    }
}
