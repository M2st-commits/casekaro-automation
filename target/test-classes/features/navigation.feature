# src/test/resources/features/navigation.feature
Feature: Website Navigation and Product Search

  As a user
  I want to navigate the Casekaro website and search for products
  So that I can find what I need

  Scenario: Verify navigation to Mobile Covers page and search for a brand and model
    Given I am on the "https://casekaro.com/" homepage
    When I click on "Mobile Covers" link
    Then I should be on the "mobile-back-cover-case" page
    And I search for "apple" in the product list
    Then I should see a brand named "Apple" displayed
    When I click on the "Apple" brand
    Then I should be on the "iphone" products page
    When I search for product model "iPhone 16 Pro"
    And I select the product "iPhone 16 Pro"
    Then I should be on the "iphone-16-pro" product details page
    When I apply the availability filter "In stock"
    And I fetch product data for 2 pages
    And I sort the products by discounted price
    Then I print the product details
    Then at least one product should be displayed