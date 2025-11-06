Feature: Recipe Management
  As a user
  I want to manage recipes
  So that I can save and organize cooking instructions

  Scenario: Create a new recipe
    Given I am an authenticated user
    When I create a recipe with name "Pasta Carbonara"
    Then the recipe should be saved successfully
    And I should be able to retrieve it by ID

  Scenario: Search recipes by ingredient availability
    Given I am an authenticated user
    And I have ingredients "pasta", "eggs", "bacon" in my fridge
    When I search for recipes based on available ingredients
    Then I should see recipes that I can make with those ingredients

  Scenario: Update an existing recipe
    Given I am an authenticated user
    And I have created a recipe "Pasta Carbonara"
    When I update the recipe with new instructions
    Then the recipe should be updated successfully

  Scenario: Delete a recipe
    Given I am an authenticated user
    And I have created a recipe "Pasta Carbonara"
    When I delete the recipe
    Then the recipe should be removed from the system
