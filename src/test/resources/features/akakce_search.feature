Feature: Akakce Product Search and Filtering

  Scenario: User searches for Laptop, applies filters, and navigates to seller
    Given the application is launched
    And the user continues without registering
    When "Laptop" is typed into the search box
    And the Filter button is clicked
    And the 4K option is selected
    And the Show Products button is clicked
    And the Highest Price sorting is selected
    And the 10th product is clicked
    And the Go to Product button is clicked
    Then the Go to Seller button is displayed
