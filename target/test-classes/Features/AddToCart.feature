Feature:Add to cart 
Background: 
Given user is on the login page
When user enters the "bs@test.com" and "Test123@"
And clicks on the login button
Then the my account page is displayed

Scenario:Add to cart a product
When user searches for the product "ZARA COAT 3"
And user clicks on add to cart if "ZARA COAT 3" is present
Then verify success message "Product Added To Cart" is displayed
