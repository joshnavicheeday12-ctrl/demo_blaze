Feature: DemoBlaze Automation

  Scenario: Complete DemoBlaze flow
    Given user is logged into DemoBlaze
    When user searches and sort the products
    And user adds the product to cart
    And user completes checkout
    And user contacts the owner
    And user logout