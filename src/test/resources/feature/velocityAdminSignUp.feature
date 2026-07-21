Scenario: Sign up users
Given User is on signup page
When user enters registration details and clicks sign up button
|First Name|Last Name|Email|
|Sandeep| Savale |sandeep@test.com|
|Pradeep| Savale |pradeep@test.com|
Then user registration should successful done