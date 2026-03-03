Feature: PlaceOrder

Background: User Login
Given: User is on login page
When  User enters "standard_user" and "secret_sauce"
Then User should be on Home page

Scenario: Add Item to cart
Given User should be on Home page
When User add item to cart
Then Item must be added

Scenario: Delete an Item
Given User should be on Home page
When User delete an items
Then Should delete item from cart

Scenario: Checkout Order
Given User should be on Home page
When User do checkout
Then Should navigate to Checkout page


