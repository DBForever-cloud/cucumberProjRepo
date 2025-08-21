Feature: Login Functionality


@sanity
Scenario: Login with valid credentials
Given user is on the login page
When user enters the "bs@test.com" and "Test123@"
And clicks on the login button
Then the my account page is displayed
And the user logs out

@regression
Scenario Outline: Login With Credentials

Given user is on the login page
When user enters the "<username>" and "<password>"
And clicks on the login button
Then the my account page is displayed
And the user logs out

Examples:
  | username     | password  |
  | bs@test.com  | Test123   |
  | h@test.com   | Test123   |
  | nish@test.com| Nish123@  |
  | t@test.com   | Te123     |