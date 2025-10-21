Feature: Add to cart functionality    
Scenario: User Add to cart functionality
Given User on home page
When  User clicks 'Products' button 
And User Hover over first product 
And User click 'Add to cart' button
And nd click view cart 
Then User able to view both products in the cart 
And User able to view prices,quantity and total price