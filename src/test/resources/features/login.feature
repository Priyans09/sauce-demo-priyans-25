@sanity
Feature: Add the highest priced item to the cart on SauceDemo

  As a SauceDemo user
  I want to log in and add the most expensive item to my cart
  So that I can verify the correct product is added successfully

  Scenario: User adds the highest priced item to the cart
    # Step 1: Navigate to the SauceDemo website
    Given I navigate to the SauceDemo website

    # Step 2: Log in with valid credentials
    When I log in with username "standard_user" and password "secret_sauce"

    # Step 3: Identify and select the highest priced product (without using Sort By)
    And I select the highest priced product on the page

    # Step 4: Add the selected item to the shopping cart
    Then I add the selected product to the cart