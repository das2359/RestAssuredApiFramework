
Feature: Location API functionalities

#we can also use @Regression keyword here to tag then as part of regression suite
#we can use multiple tags - give a space in between two tags
@AddGetPlace
Scenario Outline: Adding a new location

Given sending the payload to add location with "<name>" "<address>" "<language>"
When user using "AddPlaceResource" call with "POST" http method
Then user should get 200 as response code
And "status" in response body should be "OK"
And "scope" in response body should be "APP"
And verifying "<name>" from response using "GetPlaceResource"

Examples:
 |    name    |   address  |  language  |
 | dads house | Mukundapur | English-IN |
#| moms house |  Saltlake  | Bengali-IN |

@DeletePlace
Scenario: Deleting existing location

Given delete payload
When user using "DeletePlaceResource" call with "POST" http method
Then user should get 200 as response code
And "status" in response body should be "OK"
